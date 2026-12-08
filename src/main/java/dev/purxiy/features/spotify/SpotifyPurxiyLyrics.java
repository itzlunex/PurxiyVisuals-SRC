package dev.purxiy.features.spotify;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.MixinHTTPBodyLimit;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class SpotifyPurxiyLyrics {
   private static final int q;
   private static final long A;
   private static final long l;
   private static final Duration t;
   private static final long x;
   private static final long[] U;
   private static final long Q;
   private static final long m;
   private static final long J;
   private static final int K;
   private static final Pattern d;
   private static final Pattern p;
   private static final Pattern Y;
   static final double P = 4.0;
   private static final Pattern W;
   private final SpotifyPurxiyLyrics.w y;
   private final long[] B;
   private final String f;
   @Nullable
   private final Path V;
   @Nullable
   private final Consumer<String> e;
   private final ExecutorService I;
   private final AtomicLong i;
   private final Map<String, Long> u;
   private final Map<String, Long> M;
   private final Map<String, SpotifyPurxiyLyrics.Inner_l> X;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] g;
   private static final long[] h;
   private static final Long[] j;

   public SpotifyPurxiyLyrics(String var1, @Nullable Path var2, @Nullable Consumer<String> var3) {
      this(var1, var2, var3, P(((89698792472541L) ^ 29598947039473L)));

      long var4 = 89698792472541L;
      long var6 = var4 ^ 29598947039473L;

   }

   SpotifyPurxiyLyrics(String var1, @Nullable Path var2, @Nullable Consumer<String> var3, SpotifyPurxiyLyrics.w var4) {
      this(var1, var2, var3, var4, U);
   }

   SpotifyPurxiyLyrics(String var1, @Nullable Path var2, @Nullable Consumer<String> var3, SpotifyPurxiyLyrics.w var4, long[] var5) {
      super();
      this.I = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy Lyrics");
      this.i = new AtomicLong();
      this.u = new LinkedHashMap<>();
      this.M = new LinkedHashMap<>();
      this.X = new LinkedHashMap<String, SpotifyPurxiyLyrics.Inner_l>(64, 0.75F, true) {
         @Override
         protected boolean removeEldestEntry(Entry<String, SpotifyPurxiyLyrics.Inner_l> var1) {
            return this.size() > 48;
         }
      };
      this.f = var1;
      this.V = var2;
      this.e = var3;
      this.y = var4;
      this.B = (long[])var5.clone();
   }

   private static SpotifyPurxiyLyrics.w P(long var0) {
      long var2 = var0 ^ 108935016383069L;
      return new SpotifyPurxiyLyrics.Inner_f(var2);
   }

   @Nullable
   public synchronized SpotifyHelper_GQ cached(SpotifyPurxiyLyrics.Inner_x var1) {
      SpotifyPurxiyLyrics.Inner_l var2 = this.X.get(var1.key());
      if (var2 != null && var2.expiresAt() > System.currentTimeMillis()) {
         return var2.upgrade() ? null : var2.lyrics();
      } else {
         this.X.remove(var1.key());
         return null;
      }
   }

   public synchronized boolean wordsPending(SpotifyPurxiyLyrics.Inner_x var1) {
      SpotifyPurxiyLyrics.Inner_l var2 = this.X.get(var1.key());
      return var2 != null && var2.upgrade();
   }

   public CompletableFuture<SpotifyHelper_GQ> lookup(SpotifyPurxiyLyrics.Inner_x var1) {
      long var2 = 118918067619276L;
      long var4 = var2 ^ 60979493608926L;
      long var6 = this.i.incrementAndGet();
      SpotifyHelper_GQ var8 = this.cached(var1);
      if (var8 != null) {
         return CompletableFuture.completedFuture(var8);
      } else {
         CompletableFuture var9 = new CompletableFuture();
         CompletableFuture.runAsync(() -> {
            long var7 = var4 ^ 97399881898016L;
            long var10001 = var4 ^ 26052529353470L;
            int var9x = (int)((var4 ^ 26052529353470L) >>> 32);
            int var10 = (int)((var4 ^ 26052529353470L) << 32 >>> 56);
            int var11 = (int)(var10001 << 40 >>> 40);

            try {
               SpotifyPurxiyLyrics.Inner_l var12 = this.c(var7, var1, var6);
               synchronized (this) {
                  this.z(var9x, (byte)var10, var11, var6);
                  this.X.put(var1.key(), var12);
               }

               var9.complete(var12.lyrics());
            } catch (SpotifyPurxiyLyrics.Inner_h var16) {
               var9.cancel(false);
            } catch (Throwable var17) {
               var9.completeExceptionally(var17);
            }
         }, this.I);
         return var9;
      }
   }

   private void z(int var1, byte var2, int var3, long var4) {
      if (var4 != this.i.get()) {
         throw new SpotifyPurxiyLyrics.Inner_h();
      }
   }

   private SpotifyPurxiyLyrics.Inner_l c(long var1, SpotifyPurxiyLyrics.Inner_x var3, long var4) throws SpotifyPurxiyLyrics.s {
      boolean var28 = false;
      long var6;
      long var8;
      long var12;
      int var14;
      int var15;
      int var16;
      int var17;
      long var18;
      boolean var20;
      SpotifyPurxiyLyrics.Inner_l var21;
      SpotifyPurxiyLyrics.Inner_l var10000;
      var6 = var1 ^ 70553258984317L;
      var8 = var1 ^ 136986468372455L;
      long var10 = var1 ^ 123966871357613L;
      var12 = var1 ^ 11822834371075L;
      long var10001 = var1 ^ 87018161662686L;
      var14 = (int)((var1 ^ 87018161662686L) >>> 32);
      var15 = (int)((var1 ^ 87018161662686L) << 32 >>> 56);
      var16 = (int)(var10001 << 40 >>> 40);
      var17 = (int)((var1 ^ 135198273843245L) >>> 32);
      var18 = (var1 ^ 135198273843245L) << 32 >>> 32;
      this.z(var14, (byte)var15, var16, var4);
      var20 = false;
      var21 = this.V(var3, var10);
      var10000 = var21;
      label73:
      if (!var20) {
         if (var21 != null) {
            var10000 = var21;
            if (var20) {
               break label73;
            }

            if (!var21.upgrade()) {
               return var21;
            }
         }

         var10000 = var21;
      }

      if (var10000 != null) {
         SpotifyHelper_GQ var25 = this.m(var3, var6, var21.lyrics(), var4);
         this.z(var14, (byte)var15, var16, var4);
         if (var25 != null) {
            SpotifyPurxiyLyrics.Inner_l var26 = new SpotifyPurxiyLyrics.Inner_l(var25.synced() ? var25 : var21.lyrics(), var21.expiresAt());
            this.t(var3, var26, var8);
            return var26;
         } else {
            return var21;
         }
      } else {
         SpotifyPurxiyLyrics.Inner_m var22 = this.s(var3, var4, var12);
         this.z(var14, (byte)var15, var16, var4);
         SpotifyPurxiyLyrics.Inner_m var27 = var22;
         boolean var29 = var20;
         if (var1 > 0L) {
            if (!var20) {
               if (!var22.complete()) {
                  throw new SpotifyPurxiyLyrics.s(a(1921092990 - (char)-21716, -1921092990 - -((char)-29015), (int)var1), var22.lyrics());
               }

               var27 = var22;
            }

            var29 = var20;
         }

         label63: {
            label76: {
               if (var1 >= 0L) {
                  if (!var29) {
                     if (!var27.lyrics().synced()) {
                        break label76;
                     }

                     var27 = var22;
                  }

                  var29 = var20;
               }

               if (!var29) {
                  if (var27.lyrics().wordTimed()) {
                     break label76;
                  }

                  var27 = var22;
               }

               var28 = var27.wordsAsked();
               if (var20) {
                  break label63;
               }

               if (!var28) {
                  var28 = true;
                  break label63;
               }
            }

            var28 = false;
         }

         boolean var23 = var28;
         SpotifyPurxiyLyrics.Inner_l var24 = new SpotifyPurxiyLyrics.Inner_l(var22.lyrics(), t(var22.lyrics(), System.currentTimeMillis(), var17, var18), var23);
         this.t(var3, var24, var8);
         return var24;
      }
   }

   @Nullable
   private SpotifyHelper_GQ m(SpotifyPurxiyLyrics.Inner_x var1, long var2, SpotifyHelper_GQ var4, long var5) {
      SpotifyHelper_GQ var23 = null;
      long var10001 = var2 ^ 138640074219022L;
      int var7 = (int)((var2 ^ 138640074219022L) >>> 56);
      int var8 = (int)((var2 ^ 138640074219022L) << 8 >>> 32);
      int var9 = (int)(var10001 << 40 >>> 40);
      long var10 = var2 ^ 132726761083863L;
      long var12 = var2 ^ 137518609167789L;
      boolean var15 = true;
      boolean var14 = false;
      Iterator var16 = dev.purxiy.features.spotify.SpotifyLRCLIBExact.sources(var1).iterator();

      label85:
      while (true) {
         boolean var10000 = var16.hasNext();

         while (var10000) {
            SpotifyLRCLIBExact.Inner_x var17 = (SpotifyLRCLIBExact.Inner_x)var16.next();
            var10000 = var14;
            if (var2 >= 1L) {
               if (var14) {
                  return null;
               }

               var10000 = var17.words();
            }

            label89: {
               if (var2 > 1L) {
                  if (var10000) {
                     break label89;
                  }

                  var10000 = var14;
               }

               if (var2 < 0L) {
                  continue;
               }

               if (!var10000) {
                  continue label85;
               }
            }

            try {
               label93: {
                  JsonElement var18 = this.A(this.J(var17.url(), var5, var10), var5, var12);
                  SpotifyHelper_GQ var19 = var17.parse().apply(var18);
                  var23 = var19;
                  label69:
                  if (!var14) {
                     if (var19.synced()) {
                        var23 = var19;
                        if (var14) {
                           break label69;
                        }

                        if (var19.wordTimed()) {
                           return var19;
                        }
                     }

                     var23 = M(var17, var18, var4, (byte)var7, var8, var9);
                  }

                  SpotifyHelper_GQ var20 = var23;
                  SpotifyHelper_GQ var24 = var20;
                  if (!var14) {
                     if (var20 == null) {
                        break label93;
                     }

                     var24 = var20;
                  }

                  return var24;
               }
            } catch (SpotifyPurxiyLyrics.Inner_h var21) {
               throw var21;
            } catch (RuntimeException | SpotifyPurxiyLyrics.s var22) {
               var15 = false;
            }

            if (!var14) {
               continue label85;
            }
            break;
         }

         if (var2 > 0L && var15) {
            return SpotifyHelper_GQ.f;
         }

         return null;
      }
   }

   private SpotifyPurxiyLyrics.Inner_m s(SpotifyPurxiyLyrics.Inner_x param1, long param2, long param4) throws SpotifyPurxiyLyrics.s {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 4
      // 002: dup2
      // 003: ldc2_w 58265161914224
      // 006: lxor
      // 007: dup2
      // 008: bipush 56
      // 00a: lushr
      // 00b: l2i
      // 00c: istore 6
      // 00e: dup2
      // 00f: bipush 8
      // 011: lshl
      // 012: bipush 32
      // 014: lushr
      // 015: l2i
      // 016: istore 7
      // 018: dup2
      // 019: bipush 40
      // 01b: lshl
      // 01c: bipush 40
      // 01e: lushr
      // 01f: l2i
      // 020: istore 8
      // 022: pop2
      // 023: dup2
      // 024: ldc2_w 55373290871465
      // 027: lxor
      // 028: lstore 9
      // 02a: dup2
      // 02b: ldc2_w 98295520741569
      // 02e: lxor
      // 02f: lstore 11
      // 031: dup2
      // 032: ldc2_w 61541680299219
      // 035: lxor
      // 036: lstore 13
      // 038: dup2
      // 039: ldc2_w 82433817920312
      // 03c: lxor
      // 03d: lstore 15
      // 03f: dup2
      // 040: ldc2_w 76848931971293
      // 043: lxor
      // 044: dup2
      // 045: bipush 32
      // 047: lushr
      // 048: l2i
      // 049: istore 17
      // 04b: dup2
      // 04c: bipush 32
      // 04e: lshl
      // 04f: bipush 56
      // 051: lushr
      // 052: l2i
      // 053: istore 18
      // 055: dup2
      // 056: bipush 40
      // 058: lshl
      // 059: bipush 40
      // 05b: lushr
      // 05c: l2i
      // 05d: istore 19
      // 05f: pop2
      // 060: pop2
      // 061: bipush 0
      // 062: istore 20
      // 064: aload 1
      // 065: invokevirtual dev/purxiy/features/spotify/y$x.title ()Ljava/lang/String;
      // 068: invokevirtual java/lang/String.isBlank ()Z
      // 06b: ifne 078
      // 06e: aload 1
      // 06f: invokevirtual dev/purxiy/features/spotify/y$x.artist ()Ljava/lang/String;
      // 072: invokevirtual java/lang/String.isBlank ()Z
      // 075: ifeq 084
      // 078: new dev/purxiy/features/spotify/y$m
      // 07b: dup
      // 07c: getstatic dev/purxiy/features/spotify/gq.f Ldev/purxiy/features/spotify/gq;
      // 07f: bipush 1
      // 080: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;Z)V
      // 083: areturn
      // 084: aload 1
      // 085: invokestatic dev/purxiy/features/spotify/c.sources (Ldev/purxiy/features/spotify/y$x;)Ljava/util/List;
      // 088: astore 21
      // 08a: getstatic dev/purxiy/features/spotify/gq.f Ldev/purxiy/features/spotify/gq;
      // 08d: astore 22
      // 08f: bipush 1
      // 090: istore 23
      // 092: new java/util/ArrayList
      // 095: dup
      // 096: invokespecial java/util/ArrayList.<init> ()V
      // 099: astore 24
      // 09b: new java/util/ArrayList
      // 09e: dup
      // 09f: invokespecial java/util/ArrayList.<init> ()V
      // 0a2: astore 25
      // 0a4: aload 21
      // 0a6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ab: astore 26
      // 0ad: aload 26
      // 0af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b4: ifeq 10a
      // 0b7: aload 26
      // 0b9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0be: checkcast dev/purxiy/features/spotify/c$x
      // 0c1: astore 27
      // 0c3: bipush 0
      // 0c4: lload 4
      // 0c6: lconst_0
      // 0c7: lcmp
      // 0c8: ifle 0cf
      // 0cb: ifne 125
      // 0ce: bipush 0
      // 0cf: lload 4
      // 0d1: lconst_1
      // 0d2: lcmp
      // 0d3: iflt 105
      // 0d6: ifne 0f2
      // 0d9: aload 27
      // 0db: invokevirtual dev/purxiy/features/spotify/c$x.first ()Z
      // 0de: lload 4
      // 0e0: lconst_0
      // 0e1: lcmp
      // 0e2: ifle 107
      // 0e5: ifeq 106
      // 0e8: aload 24
      // 0ea: aload 27
      // 0ec: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f1: pop
      // 0f2: aload 25
      // 0f4: aload 0
      // 0f5: aload 27
      // 0f7: invokevirtual dev/purxiy/features/spotify/c$x.url ()Ljava/lang/String;
      // 0fa: lload 2
      // 0fb: lload 9
      // 0fd: invokevirtual dev/purxiy/features/spotify/y.J (Ljava/lang/String;JJ)Ldev/purxiy/features/spotify/y$a;
      // 100: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 105: pop
      // 106: bipush 0
      // 107: ifeq 0ad
      // 10a: lload 4
      // 10c: lconst_0
      // 10d: lcmp
      // 10e: iflt 125
      // 111: goto 125
      // 114: astore 26
      // 116: aload 25
      // 118: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/purxiy/features/spotify/y$a.cancel ()V, (Ldev/purxiy/features/spotify/y$a;)V ]
      // 11d: invokeinterface java/util/List.forEach (Ljava/util/function/Consumer;)V 2
      // 122: aload 26
      // 124: athrow
      // 125: new java/util/ArrayList
      // 128: dup
      // 129: invokespecial java/util/ArrayList.<init> ()V
      // 12c: astore 26
      // 12e: new java/util/ArrayList
      // 131: dup
      // 132: invokespecial java/util/ArrayList.<init> ()V
      // 135: astore 27
      // 137: bipush 1
      // 138: istore 28
      // 13a: bipush 0
      // 13b: istore 29
      // 13d: bipush 0
      // 13e: istore 30
      // 140: bipush 0
      // 141: istore 31
      // 143: iload 31
      // 145: aload 24
      // 147: invokeinterface java/util/List.size ()I 1
      // 14c: if_icmpge 220
      // 14f: aload 24
      // 151: iload 31
      // 153: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 158: checkcast dev/purxiy/features/spotify/c$x
      // 15b: astore 32
      // 15d: aload 0
      // 15e: aload 25
      // 160: iload 31
      // 162: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 167: checkcast dev/purxiy/features/spotify/y$a
      // 16a: lload 2
      // 16b: lload 13
      // 16d: invokevirtual dev/purxiy/features/spotify/y.A (Ldev/purxiy/features/spotify/y$a;JJ)Lcom/google/gson/JsonElement;
      // 170: astore 33
      // 172: bipush 0
      // 173: aload 32
      // 175: invokevirtual dev/purxiy/features/spotify/c$x.parse ()Ljava/util/function/Function;
      // 178: aload 33
      // 17a: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 17f: checkcast dev/purxiy/features/spotify/gq
      // 182: astore 34
      // 184: aload 27
      // 186: aload 33
      // 188: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18d: lload 4
      // 18f: lconst_0
      // 190: lcmp
      // 191: iflt 394
      // 194: pop
      // 195: ifne 38b
      // 198: aload 26
      // 19a: aload 34
      // 19c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1a1: pop
      // 1a2: iload 29
      // 1a4: aload 34
      // 1a6: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 1a9: ifeq 1b8
      // 1ac: aload 34
      // 1ae: invokevirtual dev/purxiy/features/spotify/gq.wordTimed ()Z
      // 1b1: ifeq 1b8
      // 1b4: bipush 1
      // 1b5: goto 1b9
      // 1b8: bipush 0
      // 1b9: ior
      // 1ba: istore 29
      // 1bc: iload 30
      // 1be: aload 32
      // 1c0: invokevirtual dev/purxiy/features/spotify/c$x.words ()Z
      // 1c3: ifeq 1cf
      // 1c6: aload 33
      // 1c8: ifnull 1cf
      // 1cb: bipush 1
      // 1cc: goto 1d0
      // 1cf: bipush 0
      // 1d0: ior
      // 1d1: istore 30
      // 1d3: goto 21a
      // 1d6: astore 33
      // 1d8: aload 25
      // 1da: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/purxiy/features/spotify/y$a.cancel ()V, (Ldev/purxiy/features/spotify/y$a;)V ]
      // 1df: invokeinterface java/util/List.forEach (Ljava/util/function/Consumer;)V 2
      // 1e4: aload 33
      // 1e6: athrow
      // 1e7: astore 33
      // 1e9: aload 27
      // 1eb: aconst_null
      // 1ec: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f1: pop
      // 1f2: aload 26
      // 1f4: aconst_null
      // 1f5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1fa: pop
      // 1fb: bipush 0
      // 1fc: istore 23
      // 1fe: iload 28
      // 200: aload 32
      // 202: invokevirtual dev/purxiy/features/spotify/c$x.words ()Z
      // 205: ifne 20c
      // 208: bipush 1
      // 209: goto 20d
      // 20c: bipush 0
      // 20d: iand
      // 20e: istore 28
      // 210: aload 0
      // 211: lload 11
      // 213: aload 32
      // 215: aload 33
      // 217: invokevirtual dev/purxiy/features/spotify/y.Z (JLdev/purxiy/features/spotify/c$x;Ljava/lang/Exception;)V
      // 21a: iinc 31 1
      // 21d: goto 143
      // 220: lload 4
      // 222: lconst_0
      // 223: lcmp
      // 224: iflt 38b
      // 227: aload 21
      // 229: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 22e: astore 31
      // 230: aload 31
      // 232: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 237: ifeq 31a
      // 23a: aload 31
      // 23c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 241: checkcast dev/purxiy/features/spotify/c$x
      // 244: astore 32
      // 246: iload 29
      // 248: bipush 0
      // 249: lload 4
      // 24b: lconst_1
      // 24c: lcmp
      // 24d: ifle 259
      // 250: ifne 258
      // 253: ifne 230
      // 256: iload 30
      // 258: bipush 0
      // 259: ifne 264
      // 25c: ifne 230
      // 25f: aload 32
      // 261: invokevirtual dev/purxiy/features/spotify/c$x.first ()Z
      // 264: ifne 230
      // 267: aload 32
      // 269: invokevirtual dev/purxiy/features/spotify/c$x.words ()Z
      // 26c: ifne 27a
      // 26f: bipush 0
      // 270: lload 4
      // 272: lconst_0
      // 273: lcmp
      // 274: ifle 237
      // 277: ifeq 230
      // 27a: aload 24
      // 27c: aload 32
      // 27e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 283: pop
      // 284: aload 0
      // 285: aload 0
      // 286: aload 32
      // 288: invokevirtual dev/purxiy/features/spotify/c$x.url ()Ljava/lang/String;
      // 28b: lload 2
      // 28c: lload 9
      // 28e: invokevirtual dev/purxiy/features/spotify/y.J (Ljava/lang/String;JJ)Ldev/purxiy/features/spotify/y$a;
      // 291: lload 2
      // 292: lload 13
      // 294: invokevirtual dev/purxiy/features/spotify/y.A (Ldev/purxiy/features/spotify/y$a;JJ)Lcom/google/gson/JsonElement;
      // 297: astore 33
      // 299: aload 32
      // 29b: invokevirtual dev/purxiy/features/spotify/c$x.parse ()Ljava/util/function/Function;
      // 29e: aload 33
      // 2a0: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2a5: checkcast dev/purxiy/features/spotify/gq
      // 2a8: astore 34
      // 2aa: aload 27
      // 2ac: aload 33
      // 2ae: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2b3: bipush 0
      // 2b4: lload 4
      // 2b6: lconst_0
      // 2b7: lcmp
      // 2b8: iflt 2de
      // 2bb: ifne 2dd
      // 2be: pop
      // 2bf: aload 26
      // 2c1: aload 34
      // 2c3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2c8: pop
      // 2c9: aload 34
      // 2cb: lload 4
      // 2cd: lconst_0
      // 2ce: lcmp
      // 2cf: ifle 2da
      // 2d2: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 2d5: ifeq 2e8
      // 2d8: aload 34
      // 2da: invokevirtual dev/purxiy/features/spotify/gq.wordTimed ()Z
      // 2dd: bipush 0
      // 2de: ifne 2e5
      // 2e1: ifeq 2e8
      // 2e4: bipush 1
      // 2e5: goto 2e9
      // 2e8: bipush 0
      // 2e9: istore 29
      // 2eb: goto 317
      // 2ee: astore 33
      // 2f0: aload 33
      // 2f2: athrow
      // 2f3: astore 33
      // 2f5: aload 27
      // 2f7: aconst_null
      // 2f8: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2fd: pop
      // 2fe: aload 26
      // 300: aconst_null
      // 301: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 306: pop
      // 307: bipush 0
      // 308: istore 23
      // 30a: bipush 0
      // 30b: istore 28
      // 30d: aload 0
      // 30e: lload 11
      // 310: aload 32
      // 312: aload 33
      // 314: invokevirtual dev/purxiy/features/spotify/y.Z (JLdev/purxiy/features/spotify/c$x;Ljava/lang/Exception;)V
      // 317: goto 230
      // 31a: lload 4
      // 31c: lconst_0
      // 31d: lcmp
      // 31e: ifle 618
      // 321: aload 26
      // 323: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 328: astore 31
      // 32a: aload 31
      // 32c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 331: ifeq 381
      // 334: aload 31
      // 336: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 33b: checkcast dev/purxiy/features/spotify/gq
      // 33e: astore 32
      // 340: aload 32
      // 342: bipush 0
      // 343: lload 4
      // 345: lconst_0
      // 346: lcmp
      // 347: ifle 353
      // 34a: ifne 352
      // 34d: ifnull 37d
      // 350: aload 32
      // 352: bipush 0
      // 353: ifne 365
      // 356: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 359: lload 4
      // 35b: lconst_0
      // 35c: lcmp
      // 35d: iflt 37e
      // 360: ifeq 37d
      // 363: aload 32
      // 365: invokevirtual dev/purxiy/features/spotify/gq.wordTimed ()Z
      // 368: lload 4
      // 36a: lconst_0
      // 36b: lcmp
      // 36c: ifle 37e
      // 36f: ifeq 37d
      // 372: new dev/purxiy/features/spotify/y$m
      // 375: dup
      // 376: aload 32
      // 378: bipush 1
      // 379: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;Z)V
      // 37c: areturn
      // 37d: bipush 0
      // 37e: ifeq 32a
      // 381: lload 4
      // 383: lconst_0
      // 384: lcmp
      // 385: iflt 618
      // 388: bipush 0
      // 389: istore 31
      // 38b: iload 31
      // 38d: aload 24
      // 38f: invokeinterface java/util/List.size ()I 1
      // 394: if_icmpge 458
      // 397: aload 26
      // 399: lload 4
      // 39b: lconst_1
      // 39c: lcmp
      // 39d: iflt 3a7
      // 3a0: iload 31
      // 3a2: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3a7: checkcast dev/purxiy/features/spotify/gq
      // 3aa: astore 32
      // 3ac: bipush 0
      // 3ad: lload 4
      // 3af: lconst_0
      // 3b0: lcmp
      // 3b1: ifle 455
      // 3b4: ifne 454
      // 3b7: aload 32
      // 3b9: lload 4
      // 3bb: lconst_0
      // 3bc: lcmp
      // 3bd: iflt 3cc
      // 3c0: ifnull 451
      // 3c3: aload 24
      // 3c5: iload 31
      // 3c7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3cc: checkcast dev/purxiy/features/spotify/c$x
      // 3cf: invokevirtual dev/purxiy/features/spotify/c$x.exact ()Z
      // 3d2: bipush 0
      // 3d3: lload 4
      // 3d5: lconst_0
      // 3d6: lcmp
      // 3d7: ifle 3e6
      // 3da: ifne 3e5
      // 3dd: ifeq 451
      // 3e0: aload 32
      // 3e2: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 3e5: bipush 0
      // 3e6: ifne 3f0
      // 3e9: ifne 3ef
      // 3ec: goto 451
      // 3ef: bipush 0
      // 3f0: istore 33
      // 3f2: iload 33
      // 3f4: aload 24
      // 3f6: invokeinterface java/util/List.size ()I 1
      // 3fb: if_icmpge 451
      // 3fe: aload 24
      // 400: iload 33
      // 402: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 407: checkcast dev/purxiy/features/spotify/c$x
      // 40a: aload 27
      // 40c: iload 33
      // 40e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 413: checkcast com/google/gson/JsonElement
      // 416: aload 32
      // 418: iload 6
      // 41a: i2b
      // 41b: iload 7
      // 41d: iload 8
      // 41f: invokestatic dev/purxiy/features/spotify/y.M (Ldev/purxiy/features/spotify/c$x;Lcom/google/gson/JsonElement;Ldev/purxiy/features/spotify/gq;BII)Ldev/purxiy/features/spotify/gq;
      // 422: bipush 0
      // 423: lload 4
      // 425: lconst_1
      // 426: lcmp
      // 427: ifle 5ad
      // 42a: ifne 5ac
      // 42d: astore 34
      // 42f: bipush 0
      // 430: lload 4
      // 432: lconst_1
      // 433: lcmp
      // 434: ifle 44e
      // 437: ifne 44d
      // 43a: aload 34
      // 43c: ifnull 44a
      // 43f: new dev/purxiy/features/spotify/y$m
      // 442: dup
      // 443: aload 34
      // 445: bipush 1
      // 446: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;Z)V
      // 449: areturn
      // 44a: iinc 33 1
      // 44d: bipush 0
      // 44e: ifeq 3f2
      // 451: iinc 31 1
      // 454: bipush 0
      // 455: ifeq 38b
      // 458: lload 4
      // 45a: lconst_0
      // 45b: lcmp
      // 45c: iflt 397
      // 45f: aload 26
      // 461: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 466: astore 31
      // 468: aload 31
      // 46a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 46f: ifeq 4ca
      // 472: aload 31
      // 474: lload 4
      // 476: lconst_1
      // 477: lcmp
      // 478: iflt 480
      // 47b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 480: checkcast dev/purxiy/features/spotify/gq
      // 483: astore 32
      // 485: aload 32
      // 487: bipush 0
      // 488: lload 4
      // 48a: lconst_0
      // 48b: lcmp
      // 48c: iflt 498
      // 48f: ifne 497
      // 492: ifnull 4c6
      // 495: aload 32
      // 497: bipush 0
      // 498: ifne 4aa
      // 49b: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 49e: lload 4
      // 4a0: lconst_1
      // 4a1: lcmp
      // 4a2: iflt 4c7
      // 4a5: ifeq 4c6
      // 4a8: aload 32
      // 4aa: lload 15
      // 4ac: invokestatic dev/purxiy/features/spotify/y.q (Ldev/purxiy/features/spotify/gq;J)Z
      // 4af: lload 4
      // 4b1: lconst_0
      // 4b2: lcmp
      // 4b3: ifle 4c7
      // 4b6: ifeq 4c6
      // 4b9: new dev/purxiy/features/spotify/y$m
      // 4bc: dup
      // 4bd: aload 32
      // 4bf: bipush 1
      // 4c0: iload 28
      // 4c2: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;ZZ)V
      // 4c5: areturn
      // 4c6: bipush 0
      // 4c7: ifeq 468
      // 4ca: lload 4
      // 4cc: lconst_1
      // 4cd: lcmp
      // 4ce: iflt 6f4
      // 4d1: bipush 2
      // 4d2: newarray 4
      // 4d4: dup
      // 4d5: bipush 0
      // 4d6: bipush 1
      // 4d7: bastore
      // 4d8: dup
      // 4d9: bipush 1
      // 4da: bipush 0
      // 4db: bastore
      // 4dc: astore 31
      // 4de: aload 31
      // 4e0: arraylength
      // 4e1: istore 32
      // 4e3: bipush 0
      // 4e4: istore 33
      // 4e6: iload 33
      // 4e8: iload 32
      // 4ea: if_icmpge 586
      // 4ed: aload 31
      // 4ef: iload 33
      // 4f1: baload
      // 4f2: istore 34
      // 4f4: bipush 0
      // 4f5: istore 35
      // 4f7: iload 35
      // 4f9: aload 24
      // 4fb: invokeinterface java/util/List.size ()I 1
      // 500: if_icmpge 578
      // 503: bipush 0
      // 504: lload 4
      // 506: lconst_0
      // 507: lcmp
      // 508: iflt 583
      // 50b: ifne 582
      // 50e: aload 26
      // 510: iload 35
      // 512: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 517: checkcast dev/purxiy/features/spotify/gq
      // 51a: astore 36
      // 51c: bipush 0
      // 51d: lload 4
      // 51f: lconst_0
      // 520: lcmp
      // 521: iflt 575
      // 524: ifne 574
      // 527: aload 36
      // 529: lload 4
      // 52b: lconst_0
      // 52c: lcmp
      // 52d: iflt 535
      // 530: ifnull 571
      // 533: aload 36
      // 535: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 538: bipush 0
      // 539: lload 4
      // 53b: lconst_1
      // 53c: lcmp
      // 53d: iflt 54c
      // 540: ifne 54b
      // 543: ifne 549
      // 546: goto 571
      // 549: iload 34
      // 54b: bipush 0
      // 54c: ifne 561
      // 54f: ifeq 564
      // 552: aload 24
      // 554: iload 35
      // 556: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 55b: checkcast dev/purxiy/features/spotify/c$x
      // 55e: invokevirtual dev/purxiy/features/spotify/c$x.exact ()Z
      // 561: ifeq 571
      // 564: new dev/purxiy/features/spotify/y$m
      // 567: dup
      // 568: aload 36
      // 56a: bipush 1
      // 56b: iload 28
      // 56d: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;ZZ)V
      // 570: areturn
      // 571: iinc 35 1
      // 574: bipush 0
      // 575: ifeq 4f7
      // 578: lload 4
      // 57a: lconst_1
      // 57b: lcmp
      // 57c: ifle 582
      // 57f: iinc 33 1
      // 582: bipush 0
      // 583: ifeq 4e6
      // 586: bipush 0
      // 587: istore 31
      // 589: iload 31
      // 58b: aload 24
      // 58d: invokeinterface java/util/List.size ()I 1
      // 592: if_icmpge 60f
      // 595: aload 26
      // 597: lload 4
      // 599: lconst_1
      // 59a: lcmp
      // 59b: iflt 5a5
      // 59e: iload 31
      // 5a0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 5a5: checkcast dev/purxiy/features/spotify/gq
      // 5a8: astore 32
      // 5aa: aload 32
      // 5ac: bipush 0
      // 5ad: ifne 5e8
      // 5b0: ifnull 5e6
      // 5b3: aload 24
      // 5b5: iload 31
      // 5b7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 5bc: checkcast dev/purxiy/features/spotify/c$x
      // 5bf: invokevirtual dev/purxiy/features/spotify/c$x.exact ()Z
      // 5c2: ifeq 5e6
      // 5c5: aload 32
      // 5c7: bipush 0
      // 5c8: lload 4
      // 5ca: lconst_0
      // 5cb: lcmp
      // 5cc: iflt 5e9
      // 5cf: ifne 5e8
      // 5d2: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 5d5: getstatic dev/purxiy/features/spotify/gq$k.I Ldev/purxiy/features/spotify/gq$k;
      // 5d8: if_acmpne 5e6
      // 5db: new dev/purxiy/features/spotify/y$m
      // 5de: dup
      // 5df: aload 32
      // 5e1: bipush 1
      // 5e2: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;Z)V
      // 5e5: areturn
      // 5e6: aload 32
      // 5e8: bipush 0
      // 5e9: ifne 5f1
      // 5ec: ifnull 609
      // 5ef: aload 22
      // 5f1: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 5f4: getstatic dev/purxiy/features/spotify/gq$k.H Ldev/purxiy/features/spotify/gq$k;
      // 5f7: if_acmpne 609
      // 5fa: aload 32
      // 5fc: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 5ff: getstatic dev/purxiy/features/spotify/gq$k.g Ldev/purxiy/features/spotify/gq$k;
      // 602: if_acmpne 609
      // 605: aload 32
      // 607: astore 22
      // 609: iinc 31 1
      // 60c: goto 589
      // 60f: aload 21
      // 611: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 616: astore 31
      // 618: aload 31
      // 61a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 61f: ifeq 6f4
      // 622: aload 31
      // 624: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 629: checkcast dev/purxiy/features/spotify/c$x
      // 62c: astore 32
      // 62e: bipush 0
      // 62f: lload 4
      // 631: lconst_1
      // 632: lcmp
      // 633: ifle 63a
      // 636: ifne 667
      // 639: bipush 0
      // 63a: lload 4
      // 63c: lconst_0
      // 63d: lcmp
      // 63e: iflt 64d
      // 641: ifne 72b
      // 644: aload 24
      // 646: aload 32
      // 648: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 64d: lload 4
      // 64f: lconst_0
      // 650: lcmp
      // 651: ifle 658
      // 654: ifeq 65b
      // 657: bipush 0
      // 658: ifeq 618
      // 65b: aload 0
      // 65c: iload 17
      // 65e: iload 18
      // 660: i2b
      // 661: iload 19
      // 663: lload 2
      // 664: invokevirtual dev/purxiy/features/spotify/y.z (IBIJ)V
      // 667: aload 32
      // 669: invokevirtual dev/purxiy/features/spotify/c$x.parse ()Ljava/util/function/Function;
      // 66c: aload 0
      // 66d: aload 0
      // 66e: aload 32
      // 670: invokevirtual dev/purxiy/features/spotify/c$x.url ()Ljava/lang/String;
      // 673: lload 2
      // 674: lload 9
      // 676: invokevirtual dev/purxiy/features/spotify/y.J (Ljava/lang/String;JJ)Ldev/purxiy/features/spotify/y$a;
      // 679: lload 2
      // 67a: lload 13
      // 67c: invokevirtual dev/purxiy/features/spotify/y.A (Ldev/purxiy/features/spotify/y$a;JJ)Lcom/google/gson/JsonElement;
      // 67f: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 684: checkcast dev/purxiy/features/spotify/gq
      // 687: astore 33
      // 689: aload 33
      // 68b: invokevirtual dev/purxiy/features/spotify/gq.synced ()Z
      // 68e: ifne 6af
      // 691: aload 32
      // 693: invokevirtual dev/purxiy/features/spotify/c$x.exact ()Z
      // 696: ifeq 6bc
      // 699: aload 33
      // 69b: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 69e: bipush 0
      // 69f: lload 4
      // 6a1: lconst_0
      // 6a2: lcmp
      // 6a3: iflt 6c2
      // 6a6: ifne 6c1
      // 6a9: getstatic dev/purxiy/features/spotify/gq$k.I Ldev/purxiy/features/spotify/gq$k;
      // 6ac: if_acmpne 6bc
      // 6af: new dev/purxiy/features/spotify/y$m
      // 6b2: dup
      // 6b3: aload 33
      // 6b5: bipush 1
      // 6b6: iload 28
      // 6b8: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;ZZ)V
      // 6bb: areturn
      // 6bc: aload 22
      // 6be: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 6c1: bipush 0
      // 6c2: ifne 6d0
      // 6c5: getstatic dev/purxiy/features/spotify/gq$k.H Ldev/purxiy/features/spotify/gq$k;
      // 6c8: if_acmpne 6da
      // 6cb: aload 33
      // 6cd: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 6d0: getstatic dev/purxiy/features/spotify/gq$k.g Ldev/purxiy/features/spotify/gq$k;
      // 6d3: if_acmpne 6da
      // 6d6: aload 33
      // 6d8: astore 22
      // 6da: goto 6f1
      // 6dd: astore 33
      // 6df: aload 33
      // 6e1: athrow
      // 6e2: astore 33
      // 6e4: bipush 0
      // 6e5: istore 23
      // 6e7: aload 0
      // 6e8: lload 11
      // 6ea: aload 32
      // 6ec: aload 33
      // 6ee: invokevirtual dev/purxiy/features/spotify/y.Z (JLdev/purxiy/features/spotify/c$x;Ljava/lang/Exception;)V
      // 6f1: goto 618
      // 6f4: aload 22
      // 6f6: lload 4
      // 6f8: lconst_0
      // 6f9: lcmp
      // 6fa: ifle 629
      // 6fd: invokevirtual dev/purxiy/features/spotify/gq.kind ()Ldev/purxiy/features/spotify/gq$k;
      // 700: getstatic dev/purxiy/features/spotify/gq$k.H Ldev/purxiy/features/spotify/gq$k;
      // 703: if_acmpne 72b
      // 706: iload 23
      // 708: ifne 72b
      // 70b: new dev/purxiy/features/spotify/y$s
      // 70e: dup
      // 70f: ldc_w -984204630
      // 712: sipush -4688
      // 715: i2c
      // 716: ineg
      // 717: isub
      // 718: ldc_w -984073560
      // 71b: sipush -2425
      // 71e: i2c
      // 71f: ineg
      // 720: iadd
      // 721: lload 4
      // 723: l2i
      // 724: invokestatic dev/purxiy/features/spotify/y.a (III)Ljava/lang/String;
      // 727: invokespecial dev/purxiy/features/spotify/y$s.<init> (Ljava/lang/String;)V
      // 72a: athrow
      // 72b: new dev/purxiy/features/spotify/y$m
      // 72e: dup
      // 72f: aload 22
      // 731: iload 23
      // 733: invokespecial dev/purxiy/features/spotify/y$m.<init> (Ldev/purxiy/features/spotify/gq;Z)V
      // 736: areturn
      return null;
   }

   private static boolean q(SpotifyHelper_GQ var0, long var1) {
      int var4 = 0;
      int var5 = 0;
      Iterator var6 = var0.lines().iterator();
      byte var3 = 0;

      while (true) {
         if (var6.hasNext()) {
            int var8;
            label70: {
               label79: {
                  SpotifyHelper_GQ.m var7 = (SpotifyHelper_GQ.m)var6.next();
                  var8 = var3;
                  if (var1 > 1L) {
                     if (var3 == 0) {
                        var8 = var3;
                        if (var1 > 1L) {
                           if (var3 != 0) {
                              break;
                           }

                           var8 = ((var7.isBreak()) ? 1 : 0);
                        }

                        if (var1 <= 0L) {
                           break label70;
                        }

                        if (var8 != 0) {
                           break label79;
                        }

                        var4++;
                     }

                     var8 = var5;
                  }

                  int var10001 = ((var7.hasEnd()) ? 1 : 0);
                  if (var3 == 0) {
                     var10001 = var10001 != 0 ? 1 : 0;
                  }

                  var5 = var8 + var10001;
               }

               var8 = var3;
            }

            if (var8 == 0) {
               continue;
            }
         }

         if (var1 >= 1L) {
            int var9 = var4;
            int var11 = var3;
            if (var1 > 1L) {
               if (var3 == 0) {
                  if (var4 <= 0) {
                     break;
                  }

                  byte var12 = var3;
                  if (var1 >= 0L) {
                     if (var3 != 0) {
                        return var5 != 0;
                     }

                     var12 = 2;
                  }

                  var9 = var5 * var12;
               }

               var11 = var4;
            }

            if (var9 >= var11) {
               return true;
            }
         }
         break;
      }

      return false;
   }
   @Nullable
   private static SpotifyHelper_GQ M(SpotifyLRCLIBExact.Inner_x var0, @Nullable JsonElement var1, SpotifyHelper_GQ var2, byte var3, int var4, int var5) {
      boolean var8 = false;
      if (var0.otherRecording() != null && var1 != null) {
         SpotifyHelper_GQ var10000 = var2;
         boolean var10001 = false;
         if (var3 >= 0) {
            if (true) {
               if (!var2.synced()) {
                  return null;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var10001) {
            label91: {
               SpotifyHelper_GQ var9;
               try {
                  var9 = var10000;
                  var10000 = var9;
                  var10001 = false;
                  if (var3 >= 0) {
                     if (true) {
                        if (!var9.synced()) {
                           return null;
                        }

                        var10000 = var9;
                     }

                     var10001 = false;
                  }

                  if (var10001) {
                     break label91;
                  }

                  if (!var10000.wordTimed()) {
                     return null;
                  }
               } catch (RuntimeException var14) {
                  var10001 = false;
                  return null;
               }

               try {
                  var10000 = dev.purxiy.features.spotify.SpotifyISO885915.wordsOnto(var2, var9);
               } catch (RuntimeException var12) {
                  var10001 = false;
                  return null;
               }
            }

            try {
               SpotifyHelper_GQ var10 = var10000;
               var10000 = var10;
               var10001 = false;
               if (var3 >= 0) {
                  if (true) {
                     if (var10 == null) {
                        return null;
                     }

                     var10000 = var10;
                  }

                  var10001 = false;
               }

               if (var10001) {
                  return var10000;
               } else {
                  return var10000.wordTimed() ? var10 : null;
               }
            } catch (RuntimeException var11) {
               var10001 = false;
               return null;
            }
         } else if (var10000.wordTimed()) {
            return null;
         } else {
            label73:
            try {
               var10000 = var0.otherRecording().apply(var1);
               break label73;
            } catch (RuntimeException var13) {
               var10001 = false;
               return null;
            }
         }
      } else {
         return null;
      }
      return null;
   }

   private void Z(long var1, SpotifyLRCLIBExact.Inner_x var3, Exception var4) {
      if (this.e != null && var4 instanceof RuntimeException) {
         this.e
            .accept(
               a(-254800080 + -11916, -254800080 + -20535, (int)var1)
                  + var3.name()
                  + a(-254800080 + -11929, -254800080 + -22668, (int)var1)
                  + var4.getClass().getSimpleName()
                  + a(-254800080 + -11914, 254800080 + 10097, (int)var1)
            );
      }
   }

   private SpotifyPurxiyLyrics.Inner_a J(String var1, long var2, long var4) {
      long var10001 = var4 ^ 131633501944436L;
      int var6 = (int)((var4 ^ 131633501944436L) >>> 32);
      int var7 = (int)((var4 ^ 131633501944436L) << 32 >>> 56);
      int var8 = (int)(var10001 << 40 >>> 40);
      this.z(var6, (byte)var7, var8, var2);
      URI var10 = URI.create(var1);
      String var11 = var10.getHost();
      boolean var9 = false;
      long var12 = System.currentTimeMillis();
      Map<String, Long> var10000 = this.M;
      String var16 = var11;
      long var10002 = 0L;
      if (!var9) {
         if (this.M.getOrDefault(var11, 0L) > var12) {
            return new SpotifyPurxiyLyrics.Inner_a(var1, var11, System.nanoTime(), null, null);
         }

         var10000 = this.u;
         var16 = var11;
         var10002 = 0L;
      }

      if (var10000.getOrDefault(var16, var10002) > var12) {
         return new SpotifyPurxiyLyrics.Inner_a(var1, var11, System.nanoTime(), null, new SpotifyPurxiyLyrics.s(a(1543611390 + (char)-28985, 1543611390 + 30289, (int)var4)));
      } else {
         try {
            HttpRequest var14 = HttpRequest.newBuilder(var10)
               .timeout(t)
               .header(a(1543611390 + (char)-28948, -1543611390 + -26552, (int)var4), this.f)
               .header(a(1543611390 + (char)-28933, 1543611390 + (char)-22240, (int)var4), a(1543611390 + (char)-28959, 1543611390 + (char)-19780, (int)var4))
               .GET()
               .build();
            return new SpotifyPurxiyLyrics.Inner_a(var1, var11, System.nanoTime(), this.y.send(var14), null);
         } catch (RuntimeException var15) {
            this.u.put(var11, var12 + m);
            return new SpotifyPurxiyLyrics.Inner_a(var1, var11, System.nanoTime(), null, new SpotifyPurxiyLyrics.s(var15.getClass().getSimpleName()));
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   private JsonElement A(SpotifyPurxiyLyrics.Inner_a var1, long var2, long var4) throws SpotifyPurxiyLyrics.s {
      int var59 = 0;
      int var56 = 0;
      boolean var71 = false;
      int var6 = (int)((var4 ^ 67824948338399L) >>> 32);
      int var7 = (int)((var4 ^ 67824948338399L) << 32 >>> 32);
      long var8 = var4 ^ 6203286169210L;
      long var10 = var4 ^ 0L;
      long var12 = var4 ^ 135961909079408L;
      long var14 = var4 ^ 94556710650295L;
      boolean var16 = false;
      Object var10000 = null;
      if (var4 > 0L) {
         if (var10000 == null) {
            if (var1.future() == null) {
               return null;
            }

            String var17 = var1.host();
            int var18 = 0;

            while (true) {
               CompletableFuture var19 = var1.future();
               long var20 = b(17166, 8583510435012991104L ^ var4);
               boolean var33 = false /* VF: Semaphore variable */;

               JsonElement var41;
               label602: {
                  JsonElement var26;
                  label603: {
                     label578: {
                        String var22;
                        int var66;
                        label562: {
                           label561: {
                              label579: {
                                 label559: {
                                    label558: {
                                       label580: {
                                          label556: {
                                             try {
                                                label581: {
                                                   SpotifyPurxiyLyrics.Inner_e var23;
                                                   int var24;
                                                   label594: {
                                                      var33 = true;
                                                      var23 = this.c(var6, var1, var7, var2);
                                                      var24 = var23.status();
                                                      label470:
                                                      if (var24 != a(2665, 3186696555103963864L ^ var4)) {
                                                         var59 = var24;
                                                         var66 = 0;
                                                         if (var4 < 1L) {
                                                            break label594;
                                                         }

                                                         if (true) {
                                                            if (var24 == a(14548, 269946386080757863L ^ var4)) {
                                                               break label470;
                                                            }

                                                            var59 = var24;
                                                         }

                                                         var66 = 0;
                                                         break label594;
                                                      }

                                                      var41 = null;
                                                      var33 = false;
                                                      break label578;
                                                   }

                                                   label489: {
                                                      label583: {
                                                         label584: {
                                                            if (var4 >= 1L) {
                                                               if (var66 == 0) {
                                                                  if (var59 == a(20092, 8035897516982734535L ^ var4)) {
                                                                     break label584;
                                                                  }

                                                                  var59 = var24;
                                                               }

                                                               var66 = 0;
                                                            }

                                                            if (var4 < 0L) {
                                                               break label489;
                                                            }

                                                            if (var66 != 0) {
                                                               break label583;
                                                            }

                                                            if (var59 != a(11589, 3248387242997575154L ^ var4)) {
                                                               var59 = var24;
                                                               break label583;
                                                            }
                                                         }

                                                         SpotifyPurxiyLyrics var64 = this;
                                                         if (var4 >= 1L) {
                                                            this.M.put(var17, System.currentTimeMillis() + x);
                                                            var64 = this;
                                                         }

                                                         if (var64.e != null) {
                                                            this.e
                                                               .accept(
                                                                  a(212464470 - (char)-8502, 212464470 - (char)-6834, (int)var4)
                                                                     + var17
                                                                     + a(212464470 - (char)-8541, -212464470 - -((char)-12026), (int)var4)
                                                                     + var24
                                                                     + a(212464470 - (char)-8500, -212464470 - -((char)-22505), (int)var4)
                                                               );
                                                         }

                                                         var41 = null;
                                                         var33 = false;
                                                         break label602;
                                                      }

                                                      var66 = 0;
                                                   }

                                                   label510: {
                                                      label509: {
                                                         label585: {
                                                            label586: {
                                                               if (var4 > 0L) {
                                                                  if (var66 != 0) {
                                                                     break label509;
                                                                  }

                                                                  var66 = 7501;
                                                                  if (var4 < 0L) {
                                                                     break label586;
                                                                  }

                                                                  var66 = a(7501, 989506214176546295L ^ var4);
                                                               }

                                                               if (var59 < var66) {
                                                                  break label585;
                                                               }

                                                               var59 = var24;
                                                               var66 = 0;
                                                            }

                                                            if (var4 <= 0L) {
                                                               break label510;
                                                            }

                                                            if (var66 != 0) {
                                                               break label509;
                                                            }

                                                            if (var59 < a(4369, 7958106249318486440L ^ var4)) {
                                                               var41 = JsonParser.parseString(var23.body());
                                                               if (!var41.isJsonObject() && !var41.isJsonArray()) {
                                                                  throw new SpotifyPurxiyLyrics.s(a(212464470 - (char)-8494, -212464470 - -((char)-22893), (int)var4));
                                                               }

                                                               var26 = var41;
                                                               var33 = false;
                                                               break label603;
                                                            }
                                                         }

                                                         var59 = var24;
                                                      }

                                                      var66 = 212464470 - (char)-8496;
                                                   }

                                                   var22 = a(var66, 212464470 - 30064, (int)var4) + var59;
                                                   var56 = var24;
                                                   var71 = false;
                                                   if (var4 >= 0L) {
                                                      if (true) {
                                                         if (var24 == a(20157, 7822830570444918280L ^ var4)) {
                                                            long var40 = b(var23.retryAfter(), var12);
                                                            var20 = var40 > 0L ? var40 : J;
                                                            var33 = false;
                                                            break label581;
                                                         }

                                                         var56 = var24;
                                                      }

                                                      var71 = false;
                                                   }

                                                   if (var4 <= 1L) {
                                                      var33 = false;
                                                      break label559;
                                                   }

                                                   if (var71) {
                                                      var33 = false;
                                                      break label558;
                                                   }

                                                   if (var56 >= a(20858, 4627682654660596174L ^ var4)) {
                                                      var20 = b(var23.retryAfter(), var12);
                                                      var33 = false;
                                                   } else {
                                                      var33 = false;
                                                   }
                                                }
                                             } catch (SpotifyPurxiyLyrics.Inner_h var34) {
                                                throw var34;
                                             } catch (InterruptedException var35) {
                                                Thread.currentThread().interrupt();
                                                throw new SpotifyPurxiyLyrics.s(a(212464470 - (char)-8503, -212464470 - -((char)-19839), (int)var4));
                                             } catch (ExecutionException var36) {
                                                String var58 = null;
                                                var10000 = var36;
                                                if (var4 > 0L) {
                                                   var10000 = var36.getCause();
                                                }

                                                label528: {
                                                   if (var4 > 1L) {
                                                      if (var10000 == null) {
                                                         var58 = var36.getClass().getSimpleName();
                                                         break label528;
                                                      }

                                                      var10000 = var36.getCause();
                                                   }

                                                   var58 = var10000.getClass().getSimpleName();
                                                }

                                                var22 = var58;
                                                if (var4 > 1L) {
                                                   var20 = 0L;
                                                   if (var4 <= 0L) {
                                                      var33 = false;
                                                      break label579;
                                                   }

                                                   var33 = false;
                                                } else {
                                                   var33 = false;
                                                }
                                                break label580;
                                             } catch (RuntimeException | SpotifyPurxiyLyrics.s var37) {
                                                var22 = var37 instanceof SpotifyPurxiyLyrics.s ? var37.getMessage() : var37.getClass().getSimpleName();
                                                var33 = false;
                                                break label556;
                                             } finally {
                                                if (var33) {
                                                   label402: {
                                                      CompletableFuture var55 = var19;
                                                      boolean var10001 = false;
                                                      if (var4 > 1L) {
                                                         if (true) {
                                                            if (var19.isDone()) {
                                                               break label402;
                                                            }

                                                            var55 = var19;
                                                         }

                                                         var10001 = true;
                                                      }

                                                      var55.cancel(var10001);
                                                   }
                                                }
                                             }

                                             var56 = ((var19.isDone()) ? 1 : 0);
                                             break label558;
                                          }

                                          var56 = ((var19.isDone()) ? 1 : 0);
                                          var66 = 0;
                                          if (var4 < 0L) {
                                             break label562;
                                          }

                                          if (false) {
                                             break label561;
                                          }

                                          if (var56 == 0) {
                                             var19.cancel(true);
                                          }
                                          break label579;
                                       }

                                       if (!var19.isDone()) {
                                          var19.cancel(true);
                                       }
                                       break label579;
                                    }

                                    var71 = false;
                                 }

                                 if (var71) {
                                    break label561;
                                 }

                                 if (var56 == 0) {
                                    var19.cancel(true);
                                 }
                              }

                              long var73;
                              var56 = (var73 = var20 - 0L) == 0L ? 0 : (var73 < 0L ? -1 : 1);
                           }

                           var66 = 0;
                        }

                        label589: {
                           if (var4 >= 0L) {
                              if (var66 == 0) {
                                 if (var56 < 0) {
                                    break label589;
                                 }

                                 var56 = var18;
                              }

                              var66 = 0;
                           }

                           label590: {
                              if (var4 >= 1L) {
                                 if (var66 != 0) {
                                    break label590;
                                 }

                                 var66 = this.B.length;
                              }

                              if (var56 >= var66) {
                                 break label589;
                              }

                              long var74;
                              var56 = (var74 = var20 - b(1578, 695289328920960430L ^ var4)) == 0L ? 0 : (var74 < 0L ? -1 : 1);
                           }

                           if (var56 <= 0) {
                              SpotifyPurxiyLyrics var62 = this;
                              if (var4 >= 0L) {
                                 this.E(Math.max(var20, this.B[var18]), var2, var14);
                                 var62 = this;
                              }

                              if (var4 > 1L) {
                                 var1 = var62.J(var1.url(), var2, var8);
                                 if (var1.future() != null) {
                                    var18++;
                                    continue;
                                 }

                                 var62 = this;
                              }

                              return var62.A(var1, var2, var10);
                           }
                        }

                        SpotifyPurxiyLyrics var63 = this;
                        if (var4 > 1L) {
                           this.u.put(var17, System.currentTimeMillis() + Math.min(J, Math.max(m, var20)));
                           var63 = this;
                        }

                        if (var63.e != null) {
                           this.e
                              .accept(
                                 a(212464470 - (char)-8544, 212464470 - (char)-22421, (int)var4)
                                    + var17
                                    + a(212464470 - (char)-8513, -212464470 - -((char)-8250), (int)var4)
                                    + var22
                                    + a(212464470 - (char)-8510, -212464470 - -((char)-14721), (int)var4)
                              );
                        }

                        throw new SpotifyPurxiyLyrics.s(var22);
                     }

                     CompletableFuture var60 = var19;
                     boolean var68 = false;
                     if (var4 >= 1L) {
                        if (true) {
                           if (var19.isDone()) {
                              return (JsonElement)var41;
                           }

                           var60 = var19;
                        }

                        var68 = true;
                     }

                     var60.cancel(var68);
                     return (JsonElement)var41;
                  }

                  CompletableFuture var61 = var19;
                  boolean var70 = false;
                  if (var4 >= 0L) {
                     if (true) {
                        if (var19.isDone()) {
                           return var26;
                        }

                        var61 = var19;
                     }

                     var70 = true;
                  }

                  var61.cancel(var70);
                  return var26;
               }

               CompletableFuture var65 = var19;
               boolean var72 = false;
               if (var4 >= 1L) {
                  if (true) {
                     if (var19.isDone()) {
                        return var41;
                     }

                     var65 = var19;
                  }

                  var72 = true;
               }

               var65.cancel(var72);
               return var41;
            }
         }

         var10000 = var1.refused();
      }

      throw (RuntimeException)var10000;
   }

   private SpotifyPurxiyLyrics.Inner_e c(int var1, SpotifyPurxiyLyrics.Inner_a var2, int var3, long var4) throws SpotifyPurxiyLyrics.s, InterruptedException, ExecutionException {
      long var6 = (long)var1 << 32 | (long)var3 << 32 >>> 32;
      long var10001 = var6 ^ 87633326195409L;
      int var8 = (int)((var6 ^ 87633326195409L) >>> 32);
      int var9 = (int)((var6 ^ 87633326195409L) << 32 >>> 56);
      int var10 = (int)(var10001 << 40 >>> 40);
      CompletableFuture var11 = var2.future();
      long var12 = var2.sentAt() + t.toNanos();

      while (true) {
         this.z(var8, (byte)var9, var10, var4);

         try {
            SpotifyPurxiyLyrics.Inner_e var14 = (SpotifyPurxiyLyrics.Inner_e)var11.get(b(19663, 8950223486568401298L ^ var6), TimeUnit.MILLISECONDS);
            this.z(var8, (byte)var9, var10, var4);
            return var14;
         } catch (TimeoutException var15) {
            if (System.nanoTime() >= var12) {
               throw new SpotifyPurxiyLyrics.s(a(-1252373850 - -32706, 1252373850 - (char)-26523, (int)var6));
            }
         }
      }
   }

   private void E(long var1, long var3, long var5) throws SpotifyPurxiyLyrics.s {
      long var10001 = var5 ^ 43858923806137L;
      int var7 = (int)((var5 ^ 43858923806137L) >>> 32);
      int var8 = (int)((var5 ^ 43858923806137L) << 32 >>> 56);
      int var9 = (int)(var10001 << 40 >>> 40);
      long var11 = System.nanoTime() + var1 * b(19673, 5281385872651523821L ^ var5);
      boolean var10 = false;

      do {
         try {
            while (true) {
               this.z(var7, (byte)var8, var9, var3);
               long var13 = (var11 - System.nanoTime()) / b(32332, 4865910717702055028L ^ var5);
               if (var13 <= 0L) {
                  break;
               }

               Thread.sleep(Math.min(b(28970, 2496892624510790427L ^ var5), var13));
            }
         } catch (InterruptedException var15) {
            Thread.currentThread().interrupt();
            throw new SpotifyPurxiyLyrics.s(a(-1081065360 + -((char)-5279), -1081065360 + -((char)-13460), (int)var5));
         }
      } while (var5 <= 0L || var10);
   }

   private static long b(String var0, long var1) {
      boolean var3 = false;
      if (var0 != null && !var0.isBlank()) {
         try {
            return Math.max(0L, Math.min(b(19765, 5540176819957365696L ^ var1), Long.parseLong(var0.strip()))) * b(15980, 2063476525429000337L ^ var1);
         } catch (NumberFormatException var8) {
            try {
               long var5 = ZonedDateTime.parse(var0.strip(), DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
               return Math.max(0L, Math.min(Duration.ofHours(1L).toMillis(), var5 - System.currentTimeMillis()));
            } catch (DateTimeException var7) {
               return 0L;
            }
         }
      } else {
         return 0L;
      }
   }

   static SpotifyHelper_GQ fromRecord(JsonObject var0) {
      String var3 = string(var0, "syncedLyrics");
      if (!var3.isBlank()) {
         SpotifyHelper_GQ var4 = dev.purxiy.features.spotify.SpotifyISO885917.parse(var3);
         if (var4.synced()) {
            return var4;
         }
      }

      String var6 = string(var0, "plainLyrics");
      if (!var6.isBlank()) {
         return SpotifyHelper_GQ.unsynced(var6);
      } else {
         JsonElement var5 = var0.get("instrumental");
         return var5 != null && var5.isJsonPrimitive() && var5.getAsBoolean() ? SpotifyHelper_GQ.Q : SpotifyHelper_GQ.f;
      }
   }

   @Nullable
   static JsonObject bestMatch(JsonArray var0, SpotifyPurxiyLyrics.Inner_x var1) {
      return bestMatch(var0, var1, 4.0);
   }

   @Nullable
   static JsonObject bestMatch(JsonArray var0, SpotifyPurxiyLyrics.Inner_x var1, double var2) {
      String var6 = normalize(cleanTitle(var1.title()));
      String var7 = normalize(var1.artist());
      String var8 = normalize(primaryArtist(var1.artist()));
      double var9 = (double)var1.durationMs() / 1000.0;
      JsonObject var11 = null;
      double var12 = 0.0;

      for (JsonElement var15 : var0) {
         if (var15.isJsonObject()) {
            JsonObject var16 = var15.getAsJsonObject();
            SpotifyHelper_GQ var17 = fromRecord(var16);
            if (var17.kind() != SpotifyHelper_GQ.k.H && var17.kind() != SpotifyHelper_GQ.k.I) {
               double var18 = similarity(normalize(cleanTitle(string(var16, "trackName"))), var6);
               String var20 = normalize(string(var16, "artistName"));
               double var21 = Math.max(
                  similarity(var20, var7), Math.max(similarity(var20, var8), (" " + var20 + " ").contains(" " + var8 + " ") && !var8.isEmpty() ? 0.9 : 0.0)
               );
               if (!(var18 < 0.8) && !(var21 < 0.7)) {
                  double var23 = var18 * 4.0 + var21 * 3.0;
                  JsonElement var25 = var16.get("duration");
                  if (var9 > 0.0 && var25 != null && !var25.isJsonNull()) {
                     double var26 = number(var16, "duration");
                     if (var26 <= 0.0) {
                        continue;
                     }

                     double var28 = Math.abs(var26 - var9);
                     if (var28 > var2) {
                        continue;
                     }

                     var23 += (var28 <= 2.0 ? 3.0 : (var28 <= 5.0 ? 1.5 : 0.0)) - var28 * 0.1;
                  }

                  if (var17.synced()) {
                     var23 += 10.0;
                  } else if (var17.kind() == SpotifyHelper_GQ.k.g) {
                     var23++;
                  }

                  if (!var1.album().isBlank()) {
                     if (normalize(string(var16, "albumName")).equals(normalize(var1.album()))) {
                        var23++;
                     }
                  }

                  if (var23 > var12) {
                     var12 = var23;
                     var11 = var16;
                  }
               }
            }
         }
      }

      return var11;
   }

   public static String cleanTitle(String var0) {
      String var1 = p.matcher(var0).replaceAll("");
      var1 = Y.matcher(var1).replaceAll("");
      var1 = d.matcher(var1).replaceAll("");
      var1 = var1.strip();
      return var1.isEmpty() ? var0.strip() : var1;
   }

   public static String primaryArtist(String var0) {
      String[] var1 = W.split(var0.strip(), 2);
      return var1.length == 0 ? "" : var1[0].strip();
   }

   public static String normalize(String var0) {
      String var10000 = Normalizer.normalize(var0, Form.NFD);
      var10000 = var10000.replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
      String var3 = var10000.replace("&", " and ");
      StringBuilder var4 = new StringBuilder(var3.length());
      boolean var5 = false;
      int var6 = 0;

      while (var6 < var3.length()) {
         int var7 = var3.codePointAt(var6);
         var6 += Character.charCount(var7);
         if (Character.isLetterOrDigit(var7)) {
            if (var5 && !var4.isEmpty()) {
               var4.append(' ');
            }

            var5 = false;
            var4.appendCodePoint(var7);
         } else if (var7 != 39 && var7 != 8217) {
            var5 = true;
         }
      }

      return var4.toString();
   }

   static double similarity(String var0, String var1) {
      if (var0.equals(var1)) {
         return var0.isEmpty() ? 0.0 : 1.0;
      } else if (!var0.isEmpty() && !var1.isEmpty()) {
         List var2 = List.of(var0.split(" "));
         ArrayList var3 = new ArrayList<>(List.of(var1.split(" ")));
         int var4 = 0;

         for (String var6 : (List<String>)var2) {
            if (var3.remove(var6)) {
               var4++;
            }
         }

         return 2.0 * (double)var4 / (double)(var2.size() + var1.split(" ").length);
      } else {
         return 0.0;
      }
   }

   static String string(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && !var2.isJsonNull() && var2.isJsonPrimitive() ? var2.getAsString() : "";
   }

   static double number(JsonObject var0, String var1) {
      try {
         double var2 = Double.parseDouble(string(var0, var1));
         return Double.isFinite(var2) ? var2 : -1.0;
      } catch (NumberFormatException var4) {
         return -1.0;
      }
   }

   static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   @Nullable
   private Path F(SpotifyPurxiyLyrics.Inner_x var1, byte var2, int var3, int var4) {
      long var5 = (long)var2 << 56 | (long)var3 << 32 >>> 8 | (long)var4 << 40 >>> 40;
      if (this.V == null) {
         return null;
      } else {
         try {
            byte[] var7 = MessageDigest.getInstance(a(-2053604760 + -24771, -2053604760 + -660, (int)var5)).digest(var1.key().getBytes(StandardCharsets.UTF_8));
            return this.V
               .resolve(HexFormat.of().formatHex(var7, 0, a(10237, 1825474059410664042L ^ var5)) + a(-2053604760 + -24799, 2053604760 + 5638, (int)var5));
         } catch (NoSuchAlgorithmException var8) {
            return null;
         }
      }
   }

   private static long t(SpotifyHelper_GQ var0, long var1, int var3, long var4) {
      long var6 = (long)var3 << 32 | var4 << 32 >>> 32;

      return switch (var0.kind()) {
         case H -> var1 + A;
         case g -> var1 + l;
         default -> b(5490, 4673375376125184004L ^ var6);
      };
   }
   @Nullable
   private SpotifyPurxiyLyrics.Inner_l V(SpotifyPurxiyLyrics.Inner_x var1, long var2) {
      long var41 = 0L;
      Object var33 = null;
      long var34 = 0L;
      int var36 = 0;
      byte var37 = 0;
      boolean var39 = false;
      Object var40 = null;
      int var43 = 0;
      long var10001 = var2 ^ 120421190742871L;
      int var4 = (int)((var2 ^ 120421190742871L) >>> 56);
      int var5 = (int)((var2 ^ 120421190742871L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      int var7 = (int)((var2 ^ 11308720388224L) >>> 32);
      long var8 = (var2 ^ 11308720388224L) << 32 >>> 32;
      Path var11 = this.F(var1, (byte)var4, var5, var6);
      byte var10 = 0;
      Path var10000 = var11;
      if (var10 == 0) {
         if (var11 == null) {
            return null;
         }

         var10000 = var11;
      }

      label215: {
         byte var44 = var10;
         if (var2 > 1L) {
            if (var10 != 0) {
               break label215;
            }

            var44 = 0;
         }

         if (!Files.isRegularFile(var10000)) {
            return null;
         }

         try {
            var10000 = var11;
         } catch (Exception var27) {
            boolean var45 = false;
            return null;
         }
      }

      JsonObject var12;
      SpotifyHelper_GQ.k var13;
      long var14;
      double var17;
      label202: {
         label201: {
            try {
               label216: {
                  label136: {
                     label217: {
                        var12 = JsonParser.parseString(Files.readString(var10000, StandardCharsets.UTF_8)).getAsJsonObject();
                        var13 = SpotifyHelper_GQ.k.valueOf(string(var12, a(1003734060 + 26267, 1003734060 + 27995, (int)var2)));
                        var33 = var12;
                        int var47 = var10;
                        if (var2 >= 1L) {
                           if (var10 != 0) {
                              break label217;
                           }

                           var47 = 1003734060 + 26300;
                        }

                        if (var2 >= 1L) {
                           if (!var12.has(a(var47, -1003734060 + -19160, (int)var2))) {
                              var34 = 0L;
                              break label136;
                           }

                           var33 = var12;
                           var47 = 1003734060 + 26300;
                        }

                        var33 = ((JsonObject)var33).get(a(var47, -1003734060 + -19160, (int)var2));
                     }

                     var34 = ((JsonElement)var33).getAsLong();
                  }

                  label144: {
                     label143: {
                        var14 = var34;
                        SpotifyHelper_GQ.k var35 = var13;
                        if (var10 == 0) {
                           if (var13 == SpotifyHelper_GQ.k.H) {
                              break label143;
                           }

                           var35 = var13;
                        }

                        if (var35 != SpotifyHelper_GQ.k.g) {
                           var36 = 0;
                           break label144;
                        }
                     }

                     var36 = 1;
                  }

                  byte var16 = (byte)(var36);
                  var37 = var10;
                  var17 = number(var12, "v");
                  if (var2 > 0L) {
                     if (var10 != 0) {
                        break label201;
                     }

                     var37 = var16;
                  }

                  if (var2 > 1L) {
                     if (var37 == 0) {
                        break label216;
                     }

                     double var57;
                     var37 = (byte)((var57 = var17 - 4.0) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1));
                  }

                  if (var10 != 0) {
                     break label202;
                  }

                  if (var37 != 0) {
                     return null;
                  }
               }
            } catch (Exception var31) {
               boolean var46 = false;
               return null;
            }

            try {
               Files.setLastModifiedTime(var11, FileTime.fromMillis(System.currentTimeMillis()));
            } catch (Exception var26) {
               boolean var48 = false;
               return null;
            }
         }

         try {
            var37 = (byte)(var13.ordinal() + 1);
         } catch (Exception var25) {
            boolean var49 = false;
            return null;
         }
      }

      SpotifyHelper_GQ var19;
      label184: {
         label183: {
            label182: {
               try {
                  label226: {
                     var19 = switch (var13) {
                        case H -> SpotifyHelper_GQ.f;
                        case g -> SpotifyHelper_GQ.unsynced(string(var12, a(1003734060 + 26314, -1003734060 + -((char)-30733), (int)var2)));
                        case k -> {
                           SpotifyHelper_GQ var20 = dev.purxiy.features.spotify.SpotifyISO885917.parse(string(var12, a(1003734060 + 26291, 1003734060 + 26138, (int)var2)));
                           if (var10 == 0) {
                              yield var20.synced() ? var20 : null;
                           }
                           yield var20;
                        }
                        case I -> SpotifyHelper_GQ.Q;
                     };
                     if (var19 != null) {
                        if (var13 != SpotifyHelper_GQ.k.g) {
                           break label226;
                        }

                        var39 = var19.plain().isBlank();
                        if (var10 != 0) {
                           break label182;
                        }

                        if (!var39) {
                           break label226;
                        }
                     }

                     return null;
                  }
               } catch (Exception var30) {
                  boolean var50 = false;
                  return null;
               }

               try {
                  var40 = var12;
                  int var52 = var10;
                  if (var2 > 0L) {
                     if (var10 != 0) {
                        break label183;
                     }

                     var52 = 1003734060 + 26266;
                  }

                  var39 = var12.has(a(var52, 1003734060 + (char)-22131, (int)var2));
               } catch (Exception var29) {
                  boolean var51 = false;
                  return null;
               }
            }

            try {
               if (!var39) {
                  var41 = t(var19, var14, var7, var8);
                  break label184;
               }

               var40 = var12.get(a(1003734060 + 26266, 1003734060 + (char)-22131, (int)var2));
            } catch (Exception var28) {
               boolean var53 = false;
               return null;
            }
         }

         try {
            var41 = ((JsonElement)var40).getAsLong();
         } catch (Exception var24) {
            boolean var54 = false;
            return null;
         }
      }

      try {
         long var32;
         label124: {
            label123: {
               label221: {
                  var32 = var41;
                  SpotifyHelper_GQ var42 = var19;
                  if (var10 == 0) {
                     if (!var19.synced()) {
                        break label221;
                     }

                     var42 = var19;
                  }

                  var43 = ((var42.wordTimed()) ? 1 : 0);
                  byte var56 = var10;
                  if (var2 >= 1L) {
                     if (var10 == 0) {
                        if ((var43) != 0) {
                           break label221;
                        }

                        double var58;
                        var43 = (((var58 = var17 - 4.0) == 0.0 ? 0 : (var58 < 0.0 ? -1 : 1)));
                     }

                     var56 = var10;
                  }

                  if (var56 != 0) {
                     break label124;
                  }

                  if (var43 < 0) {
                     break label123;
                  }

                  var43 = ((string(var12, a(1003734060 + 26304, -1003734060 + -((char)-25093), (int)var2))
                     .equals(a(1003734060 + 26306, 1003734060 + (char)-25686, (int)var2))) ? 1 : 0);
                  if (var10 != 0) {
                     break label124;
                  }

                  if ((var43) != 0) {
                     break label123;
                  }
               }

               var43 = ((0));
               break label124;
            }

            var43 = ((1));
         }

         int var22 = var43;
         return var32 > System.currentTimeMillis() ? new SpotifyPurxiyLyrics.Inner_l(var19, var32, (var22 != 0)) : null;
      } catch (Exception var23) {
         boolean var55 = false;
         return null;
      }
   }
   private void t(SpotifyPurxiyLyrics.Inner_x var1, SpotifyPurxiyLyrics.Inner_l var2, long var3) {
      long var10001 = var3 ^ 107392751744029L;
      int var5 = (int)((var3 ^ 107392751744029L) >>> 56);
      int var6 = (int)((var3 ^ 107392751744029L) << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = var3 ^ 72243678894649L;
      Path var11 = this.F(var1, (byte)var5, var6, var7);
      boolean var10 = false;
      if (var11 != null) {
         JsonObject var12;
         label48: {
            label47: {
               SpotifyHelper_GQ var13;
               SpotifyHelper_GQ var17;
               label54: {
                  var12 = new JsonObject();
                  var13 = var2.lyrics();
                  var12.addProperty("v", 4);
                  var12.addProperty(a(-683005770 + -31533, 683005770 + 12540, (int)var3), var13.kind().name());
                  var12.addProperty(a(-683005770 + -31528, 683005770 + 11449, (int)var3), System.currentTimeMillis());
                  var12.addProperty(a(-683005770 + -31505, -683005770 + -12671, (int)var3), var2.expiresAt());
                  boolean var10000 = var2.upgrade();
                  if (!var10) {
                     if (var10000) {
                        var12.addProperty(
                           a(-683005770 + -31540, -683005770 + -((char)-22397), (int)var3), a(-683005770 + -31525, -683005770 + -13675, (int)var3)
                        );
                     }

                     var17 = var13;
                     if (var10) {
                        break label54;
                     }

                     var10000 = var13.synced();
                  }

                  if (var10000) {
                     var12.addProperty(a(-683005770 + -31485, 683005770 + 31106, (int)var3), toLrc(var13));
                     if (var3 < 0L) {
                        break label48;
                     }

                     if (!var10) {
                        break label47;
                     }
                  }

                  var17 = var13;
               }

               if (var17.kind() == SpotifyHelper_GQ.k.g) {
                  var12.addProperty(a(-683005770 + -31479, 683005770 + 23094, (int)var3), var13.plain());
               }
            }

            try {
               Files.createDirectories(var11.getParent());
            } catch (IOException var16) {
               boolean var18 = false;
               return;
            }
         }

         try {
            Path var14 = var11.resolveSibling(var11.getFileName() + a(-683005770 + -31496, 683005770 + 16451, (int)var3));
            Files.writeString(var14, var12.toString(), StandardCharsets.UTF_8);
            Files.move(var14, var11, StandardCopyOption.REPLACE_EXISTING);
            this.s(var8);
         } catch (IOException var15) {
            boolean var19 = false;
         }
      }
   }

   private void s(long param1) throws IOException {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:53 from source 50_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: lload 1
      // 01: dup2
      // 02: ldc2_w 49494114497962
      // 05: lxor
      // 06: lstore 3
      // 07: pop2
      // 08: bipush 0
      // 09: istore 5
      // 0b: aload 0
      // 0c: getfield dev/purxiy/features/spotify/y.V Ljava/nio/file/Path;
      // 0f: ifnonnull 13
      // 12: return
      // 13: aload 0
      // 14: getfield dev/purxiy/features/spotify/y.V Ljava/nio/file/Path;
      // 17: invokestatic java/nio/file/Files.list (Ljava/nio/file/Path;)Ljava/util/stream/Stream;
      // 1a: astore 7
      // 1c: aload 7
      // 1e: lload 3
      // 1f: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/purxiy/features/spotify/y.h (JLjava/nio/file/Path;)Z, (Ljava/nio/file/Path;)Z ]
      // 24: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 29: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 2e: astore 6
      // 30: aload 7
      // 32: lload 1
      // 33: lconst_1
      // 34: lcmp
      // 35: iflt 3d
      // 38: ifnull 68
      // 3b: aload 7
      // 3d: invokeinterface java/util/stream/Stream.close ()V 1
      // 42: goto 68
      // 45: astore 8
      // 47: aload 7
      // 49: lload 1
      // 4a: lconst_1
      // 4b: lcmp
      // 4c: iflt 54
      // 4f: ifnull 65
      // 52: aload 7
      // 54: invokeinterface java/util/stream/Stream.close ()V 1
      // 59: goto 65
      // 5c: astore 9
      // 5e: aload 8
      // 60: aload 9
      // 62: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 65: aload 8
      // 67: athrow
      // 68: aload 6
      // 6a: invokeinterface java/util/List.size ()I 1
      // 6f: sipush 27839
      // 72: ldc2_w 978070753862274817
      // 75: lload 1
      // 76: lxor
      // 77: invokestatic dev/purxiy/features/spotify/y.a (IJ)I
      // 7a: if_icmpgt 7e
      // 7d: return
      // 7e: new java/util/ArrayList
      // 81: dup
      // 82: aload 6
      // 84: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 87: astore 7
      // 89: aload 7
      // 8b: invokedynamic applyAsLong ()Ljava/util/function/ToLongFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)J, dev/purxiy/features/spotify/y.c (Ljava/nio/file/Path;)J, (Ljava/nio/file/Path;)J ]
      // 90: invokestatic java/util/Comparator.comparingLong (Ljava/util/function/ToLongFunction;)Ljava/util/Comparator;
      // 93: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 98: bipush 0
      // 99: istore 8
      // 9b: iload 8
      // 9d: aload 7
      // 9f: invokeinterface java/util/List.size ()I 1
      // a4: sipush 16393
      // a7: ldc2_w 8907665345352000447
      // aa: lload 1
      // ab: lxor
      // ac: invokestatic dev/purxiy/features/spotify/y.a (IJ)I
      // af: isub
      // b0: if_icmpge ca
      // b3: aload 7
      // b5: iload 8
      // b7: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // bc: checkcast java/nio/file/Path
      // bf: invokestatic java/nio/file/Files.deleteIfExists (Ljava/nio/file/Path;)Z
      // c2: pop
      // c3: bipush 0
      // c4: iinc 8 1
      // c7: ifeq 9b
      // ca: lload 1
      // cb: lconst_0
      // cc: lcmp
      // cd: ifle c3
      // d0: return
   }

   static String toLrc(SpotifyHelper_GQ var0) {
      long var1 = 87234793523847L;
      int var3 = (int)((var1 ^ 129841925153540L) >>> 48);
      long var4 = (var1 ^ 129841925153540L) << 16 >>> 16;
      StringBuilder var6 = new StringBuilder();

      for (SpotifyHelper_GQ.m var8 : var0.lines()) {
         var6.append(o('[', var8.startMs(), ']', (char)var3, var4));
         List var9 = var8.words();
         if (var9.isEmpty()) {
            var6.append(var8.text());
            if (var8.hasEnd()) {
               var6.append(o('<', var8.endMs(), '>', (char)var3, var4));
            }
         } else {
            for (int var10 = 0; var10 < var9.size(); var10++) {
               SpotifyHelper_GQ.x var11 = (SpotifyHelper_GQ.x)var9.get(var10);
               var6.append(o('<', var11.startMs(), '>', (char)var3, var4)).append(var11.text());
               boolean var12 = var10 + 1 == var9.size();
               long var13 = var11.hasEnd() ? var11.endMs() : (var12 && var8.hasEnd() ? var8.endMs() : -1L);
               if (var13 > var11.startMs() && (var12 || var13 < ((SpotifyHelper_GQ.x)var9.get(var10 + 1)).startMs())) {
                  var6.append(o('<', var13, '>', (char)var3, var4));
               }
            }
         }

         var6.append('\n');
      }

      return var6.toString();
   }

   private static String o(char var0, long var1, char var3, char var4, long var5) {
      long var7 = (long)var4 << 48 | var5 << 16 >>> 16;
      return String.format(
         Locale.ROOT,
         a(1020117810 + 2247, -1020117810 + -9709, (int)var7),
         var0,
         var1 / b(20091, 8946165218665826966L ^ var7),
         var1 / b(5125, 3829743930675384549L ^ var7) % b(23243, 6520814853489565226L ^ var7),
         var1 % b(5125, 3829743930675384549L ^ var7),
         var3
      );
   }

   void closeOwned() {
      long var1 = 120302827357717L;
      this.i.incrementAndGet();
      this.I.shutdownNow();
      if (this.y instanceof SpotifyPurxiyLyrics.Inner_f var3) {
         var3.close();
      }

      try {
         if (!this.I.awaitTermination(6L, TimeUnit.SECONDS)) {
            int var6 = -793366710 + -((char)-29996);
            int var7 = 793366710 + 32309;
            int var8 = (int)var1;
            throw new IllegalStateException("Lyrics worker did not stop");
         }
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Lyrics worker shutdown interrupted");
      }

      this.X.clear();
      this.u.clear();
      this.M.clear();
   }
   static {
      long var19 = 99129741898657L;
      String[] var17 = new String[55];
      int var15 = 0;
      String var14 = "\u008e+\u0014Rtû\u0013¦dØ sXÃ\fÃñ\u0084\u0086u&g\u00adx\u0005Ý´\u0004&nÜa\u0015¬h6¨³\u000bo¡í8Õeü]0\u0001ÂÅ\u008b\u009dd\u0005\u0004\u0003\u009aÅø\u00074{°ü9#$\u0005\u009dÊ×2\u0096\n\u0019ñ6Ü\u0001{\u0083\u009b¶A\u0005\u009c*Váj\f\u0097AJr\u0005\\½Í:\u008b\bÄ\b\t*4rí÷d,\n\u0012Çô 4©\u0099Vúm\u0085ãñ·BÍª\bëe\u009eWzoÊ\u0002þÖþ%+\u0006<\u001f<\u001f\u0080\u0099KaR²1\u0090\u0002í\u0081æ7°Æ\u009c)ræ\u0016!K/tµ\u001e\u00006«º:¸Ù\u0081VÄ'~\u008e´z\u009c\bé\re\u001e\u001bÇÚ\u00164õKð[|<y*~à¼ý\u0095ÜÞû¯D\u0097ß\u0004VÑoI\u0000(â\u0010 |\u001eÔÖzq\u008c\u000b/Uüèë}ëë\u000fjqj]\u0095×ý6y\u0006|\u0004¬>ß\u0095\u0004Omàª\u0012Ð\r1\u0013¶\u00adÔ\u0080ô,Aüx\bEpW\b\u0005jgZ)\u001b\u0005\u0087jjN\u0090\u000eN\u0003\fWw[s²hZ¡#hÉ\u0015Á4¡ÉÃ\u0080±\u008c·i7yý\u0096\u0006¾ö(íi7\u0006¤×\u0011\u001d~\u00835èÄÆò\u001bfr§R$ð\u0088í\u0016-\u0011\u0092ö\rª\u0093æ+½WUñ\u00ad\u001145J\u008b~q]\u000b\u0086\u0086\u0091¿¶!´ã Ü\u0095í\u000f\u000bFd\u001aB\u0005p\u0012rè-\u008fÍ\u0095ÝÈR¼êù^Ön\fVÛ`¤ó=Ùÿ\u00144þ½=\u0007\u0019 \u208f þ÷\u0016úÔ¡\u0000\u0093\u0084\u0092´\u0018÷/!L\u0019Uç2Û}·K½s@k\u009e¾\t>ô\u00adª%ñ\u0090N\u0084\u0016\u0087vLFÊy\u008e\u0086uu\u0013Ì25\u0004k\u0080\u0089w=õi:\u0015\u009cú,è\u009f¢Àõ?lïxV>Õ\u008amHê\u0090\u0095,`XA\u0016)%\u0098óDh=G»aÞñò%¶\u0084«åÌÞ8~\u009d\u001f\u000b7>Ì\u009d\u0092{\u0016Õó<û\u009bØÐ\u0015p\nâí\u0094Î\fD\u0098\u0006H\u0000D¹\u0091«ç\u0012\rå$Nï³ì\u008fþQ(½\u0093±¡¼\u0081ÿ@i\u0014üMkIo[Î\u0089\u009cÐ\u008a¦÷ß7¥yÔ8\u0001¢i:_hÞ\u0016S\u0012Ò\u0096\u0005\u00ad°\u000e\u0095\u0005©ºÂ¶#\u0003¦ÎÙ\u000b\u0095J)\u0002\u008efÔx\u0016\u009bÑ\u000e\u0091Î\nk=ÇÄnð*cÞ¨¸\u0005\u00adÊ%\\¤\u001aùð\u009c¼ÿ~Å\u0003\u008cÿ?_\u0098÷\u008fA5}'oâx´Ë\u000bª5T\u009eQ¹é\u000f,\u008a\u0099\u0081\u0089<Â\u0080ÈÃ.¬\u009aáa\u008fu\u0090\u009cð\u0088\u0019>¢Ð\u00987$æ\u0016ùïØ¼t\u0013X\u0000Ì69GQU\u009c\r\u0096\u00056\u000bVdÊ\u0011>\u001d!\u0092=gV)gçöþçz\u0083=\t\u000e\u008c\u000e©sIÄJ\u000e!&Y_ï\u0088\u0005ê¥9ßK\u0015+ØÆ¾\u00adÉ¬ù\u00953Ú\u0004\u001dq\f\u0084Eu{\u008bz\u001b\b[Ï¼fÓ>û\rl`1ÔÑ#TW=a\u0087]Úä\u00ad\u0004\u0018ã@;\u0097¬\u008e®3d«ÿí\u0086\u009fß0yªmW\u0018÷þ~7ýzH:ò\u0014ÖL×\u001b\u000eÙíð\u008588ÛË,\u001b\u000eE£µ\u008e=Û×mrq\u0082d\u0000\u0096]\u000fwÒë\u000bxÿ\u009fúóÊè\u0016\u0001\u0012\u009a\"\u0080=(\u0015y\bL\u0093á\u0016X¸â²ë9\u009a»Ï\u007f*ûß:<TÜNØ£ØV#É\u0016ú£\u009c\t\båbä8wô\u0086cr\u007fâCR¤\u009cG\u0087\u0004Oa\u000e\u0081B®Ù\u001eGø\n®ÿ±\u001cÍ*<Àh\u0085\u009aöÍR!Z\u0090z\u0018\u009aJ÷&cÝ*%à`V}fý\u0013¸ÃÃÝâ·n3_X F\r\u0094°\u009d÷Y ,ûµu\"ÜA\rj¬ê»+äM~×÷H\u0082£\u0007\u0014ð´\u008d¹\r4\u0004¦û3Ò\u0004BÒPö\u000b+åþ÷tØ\u008b¯ýa¬\t«-Õ¼Ú\u009f¶áÝ\u0005øo\u0005H\u000b\u0010½p\u0005\u0091\u0094-û&xÞ¨UA_\u0098»\b@\u000b\u001dVÈsÀ¼\u0005k)zà\u001f";
      int var16 = "\u008e+\u0014Rtû\u0013¦dØ sXÃ\fÃñ\u0084\u0086u&g\u00adx\u0005Ý´\u0004&nÜa\u0015¬h6¨³\u000bo¡í8Õeü]0\u0001ÂÅ\u008b\u009dd\u0005\u0004\u0003\u009aÅø\u00074{°ü9#$\u0005\u009dÊ×2\u0096\n\u0019ñ6Ü\u0001{\u0083\u009b¶A\u0005\u009c*Váj\f\u0097AJr\u0005\\½Í:\u008b\bÄ\b\t*4rí÷d,\n\u0012Çô 4©\u0099Vúm\u0085ãñ·BÍª\bëe\u009eWzoÊ\u0002þÖþ%+\u0006<\u001f<\u001f\u0080\u0099KaR²1\u0090\u0002í\u0081æ7°Æ\u009c)ræ\u0016!K/tµ\u001e\u00006«º:¸Ù\u0081VÄ'~\u008e´z\u009c\bé\re\u001e\u001bÇÚ\u00164õKð[|<y*~à¼ý\u0095ÜÞû¯D\u0097ß\u0004VÑoI\u0000(â\u0010 |\u001eÔÖzq\u008c\u000b/Uüèë}ëë\u000fjqj]\u0095×ý6y\u0006|\u0004¬>ß\u0095\u0004Omàª\u0012Ð\r1\u0013¶\u00adÔ\u0080ô,Aüx\bEpW\b\u0005jgZ)\u001b\u0005\u0087jjN\u0090\u000eN\u0003\fWw[s²hZ¡#hÉ\u0015Á4¡ÉÃ\u0080±\u008c·i7yý\u0096\u0006¾ö(íi7\u0006¤×\u0011\u001d~\u00835èÄÆò\u001bfr§R$ð\u0088í\u0016-\u0011\u0092ö\rª\u0093æ+½WUñ\u00ad\u001145J\u008b~q]\u000b\u0086\u0086\u0091¿¶!´ã Ü\u0095í\u000f\u000bFd\u001aB\u0005p\u0012rè-\u008fÍ\u0095ÝÈR¼êù^Ön\fVÛ`¤ó=Ùÿ\u00144þ½=\u0007\u0019 \u208f þ÷\u0016úÔ¡\u0000\u0093\u0084\u0092´\u0018÷/!L\u0019Uç2Û}·K½s@k\u009e¾\t>ô\u00adª%ñ\u0090N\u0084\u0016\u0087vLFÊy\u008e\u0086uu\u0013Ì25\u0004k\u0080\u0089w=õi:\u0015\u009cú,è\u009f¢Àõ?lïxV>Õ\u008amHê\u0090\u0095,`XA\u0016)%\u0098óDh=G»aÞñò%¶\u0084«åÌÞ8~\u009d\u001f\u000b7>Ì\u009d\u0092{\u0016Õó<û\u009bØÐ\u0015p\nâí\u0094Î\fD\u0098\u0006H\u0000D¹\u0091«ç\u0012\rå$Nï³ì\u008fþQ(½\u0093±¡¼\u0081ÿ@i\u0014üMkIo[Î\u0089\u009cÐ\u008a¦÷ß7¥yÔ8\u0001¢i:_hÞ\u0016S\u0012Ò\u0096\u0005\u00ad°\u000e\u0095\u0005©ºÂ¶#\u0003¦ÎÙ\u000b\u0095J)\u0002\u008efÔx\u0016\u009bÑ\u000e\u0091Î\nk=ÇÄnð*cÞ¨¸\u0005\u00adÊ%\\¤\u001aùð\u009c¼ÿ~Å\u0003\u008cÿ?_\u0098÷\u008fA5}'oâx´Ë\u000bª5T\u009eQ¹é\u000f,\u008a\u0099\u0081\u0089<Â\u0080ÈÃ.¬\u009aáa\u008fu\u0090\u009cð\u0088\u0019>¢Ð\u00987$æ\u0016ùïØ¼t\u0013X\u0000Ì69GQU\u009c\r\u0096\u00056\u000bVdÊ\u0011>\u001d!\u0092=gV)gçöþçz\u0083=\t\u000e\u008c\u000e©sIÄJ\u000e!&Y_ï\u0088\u0005ê¥9ßK\u0015+ØÆ¾\u00adÉ¬ù\u00953Ú\u0004\u001dq\f\u0084Eu{\u008bz\u001b\b[Ï¼fÓ>û\rl`1ÔÑ#TW=a\u0087]Úä\u00ad\u0004\u0018ã@;\u0097¬\u008e®3d«ÿí\u0086\u009fß0yªmW\u0018÷þ~7ýzH:ò\u0014ÖL×\u001b\u000eÙíð\u008588ÛË,\u001b\u000eE£µ\u008e=Û×mrq\u0082d\u0000\u0096]\u000fwÒë\u000bxÿ\u009fúóÊè\u0016\u0001\u0012\u009a\"\u0080=(\u0015y\bL\u0093á\u0016X¸â²ë9\u009a»Ï\u007f*ûß:<TÜNØ£ØV#É\u0016ú£\u009c\t\båbä8wô\u0086cr\u007fâCR¤\u009cG\u0087\u0004Oa\u000e\u0081B®Ù\u001eGø\n®ÿ±\u001cÍ*<Àh\u0085\u009aöÍR!Z\u0090z\u0018\u009aJ÷&cÝ*%à`V}fý\u0013¸ÃÃÝâ·n3_X F\r\u0094°\u009d÷Y ,ûµu\"ÜA\rj¬ê»+äM~×÷H\u0082£\u0007\u0014ð´\u008d¹\r4\u0004¦û3Ò\u0004BÒPö\u000b+åþ÷tØ\u008b¯ýa¬\t«-Õ¼Ú\u009f¶áÝ\u0005øo\u0005H\u000b\u0010½p\u0005\u0091\u0094-û&xÞ¨UA_\u0098»\b@\u000b\u001dVÈsÀ¼\u0005k)zà\u001f"
         .length();
      char var13 = 14;
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var24, var24 + var13);
         int var10001 = -1;

         while (true) {
            char[] var56;
            label83: {
               char[] var35 = var10000.toCharArray();
               int var10003 = var35.length;
               int var18 = 0;
               var56 = var35;
               int _vf_len_1 = var10003;
               char[] var72;
               int var10004;
               if (var10003 <= 1) {
                  var72 = var35;
                  var10004 = var18;
               } else {
                  var56 = var35;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var72 = var35;
                  var10004 = var18;
               }

               while (true) {
                  var72[var10004] = (char)(var72[var10004] ^ switch (var18 % 7) {
                     case 0 -> 126;
                     case 1 -> 6;
                     case 2 -> 64;
                     case 3 -> 77;
                     case 4 -> 43;
                     case 5 -> 52;
                     default -> 41;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var72 = var56;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var72 = var56;
                     var10004 = var18;
                  }
               }
            }

            String var79 = new String(var56).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var79;
                  if ((var24 += var13) >= var16) {
                     a = var17;
                     b = new String[55];
                     long[] var10 = new long[13];
                     int var7 = 0;
                     String var8 = "Z\u0094A\u008d\u008fµN\u000f>!\u009e\u0011úB«\u00142LÝ¬Påýè.\u0087¯ÏÃIyAÐ\u008cÙÝk4\næ£\f>(\u009e\u0013\u0095y\u0092R\u0018E\u001d\u009ci\"«¿®µ\n\u0083\u0093\u0094\u009fÍü\u0084É*UÇÉC@ù\u001c©\u0007ªUÈÚ\u009eµh\u008a\u0015";
                     int var9 = "Z\u0094A\u008d\u008fµN\u000f>!\u009e\u0011úB«\u00142LÝ¬Påýè.\u0087¯ÏÃIyAÐ\u008cÙÝk4\næ£\f>(\u009e\u0013\u0095y\u0092R\u0018E\u001d\u009ci\"«¿®µ\n\u0083\u0093\u0094\u009fÍü\u0084É*UÇÉC@ù\u001c©\u0007ªUÈÚ\u009eµh\u008a\u0015"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var42 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var10;
                        var42 = var7++;
                        long var62 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var80 = -1;

                        while (true) {
                           long var85 = var62 ^ var19;
                           switch (var80) {
                              case 0:
                                 var26[var42] = var85;
                                 if (var6 >= var9) {
                                    c = var10;
                                    g = new Integer[13];
                                    short var27 = 21561;
                                    K = 600;
                                    short var28 = 15540;
                                    q = 4;
                                    long[] var4 = new long[13];
                                    int var1 = 0;
                                    String var2 = "\u0001ÙôW.^ì\u008f\"¦\u008f´×?ïÝLâ¶\tiyÝã\t¦M\"x/\u0091)IKqP,[\u0090Y|5Í¯\u0002ìÒj5%\u0098¹Ú¢\t/Z~õæÎiD4C\u0087\u0001,l\u0017\"À\u0088áZk\u0019j¢<\u001c¢ï\u0088\u000f\u009d#J";
                                    int var3 = "\u0001ÙôW.^ì\u008f\"¦\u008f´×?ïÝLâ¶\tiyÝã\t¦M\"x/\u0091)IKqP,[\u0090Y|5Í¯\u0002ìÒj5%\u0098¹Ú¢\t/Z~õæÎiD4C\u0087\u0001,l\u0017\"À\u0088áZk\u0019j¢<\u001c¢ï\u0088\u000f\u009d#J"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var47 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var47, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var4;
                                       var47 = var1++;
                                       long var64 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var82 = -1;

                                       while (true) {
                                          var85 = var64 ^ var19;
                                          switch (var82) {
                                             case 0:
                                                var29[var47] = var85;
                                                if (var0 >= var3) {
                                                   h = var4;
                                                   j = new Long[13];
                                                   Q = b(31631, var19 ^ 133406319261443403L);
                                                   A = Duration.ofHours(6L).toMillis();
                                                   l = Duration.ofDays(1L).toMillis();
                                                   t = Duration.ofSeconds(5L);
                                                   x = Duration.ofHours(1L).toMillis();
                                                   U = new long[]{600L, 1500L};
                                                   m = Duration.ofSeconds(8L).toMillis();
                                                   J = Duration.ofMinutes(1L).toMillis();
                                                   int var30 = -1896713970 - -8373;
                                                   var47 = -1896713970 - -13541;
                                                   int var66 = (int)var19;
                                                   d = Pattern.compile(
                                                      "(?i)\\s+[-–—]\\s+(?:\\d{4}\\s+)?(?:remaster|re-?master|live|radio|single|album|edit|mono|stereo|version|acoustic|from|feat|with|bonus|deluxe|original|extended|re-?recorded|sped|slowed|instrumental|demo|mix|remix|bonus).*$"
                                                   );
                                                   int var31 = -1896713970 - -8432;
                                                   var47 = -1896713970 - -19513;
                                                   int var67 = (int)var19;
                                                   p = Pattern.compile("(?i)\\s*[(\\[](?:feat\\.?|ft\\.?|featuring|with|prod\\.?)\\s[^)\\]]*[)\\]]");
                                                   int var32 = -1896713970 - -8394;
                                                   var47 = 1896713970 - 16234;
                                                   int var68 = (int)var19;
                                                   Y = Pattern.compile(
                                                      "(?i)\\s*[(\\[](?:\\d{4}\\s+)?(?:re-?master(?:ed)?|remaster(?:ed)?|radio edit|single version|album version|mono|stereo)(?:\\s[^)\\]]*)?[)\\]]"
                                                   );
                                                   int var33 = -1896713970 - -8419;
                                                   var47 = -1896713970 - -30954;
                                                   int var69 = (int)var19;
                                                   W = Pattern.compile("(?i)\\s*(?:,|;|&|/|\\sfeat\\.?\\s|\\sft\\.?\\s|\\sx\\s|\\sand\\s|\\sen\\s)\\s*");
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var29[var47] = var85;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "|'J·ª·ºÔ?$öÂ\u0095dtE";
                                                var3 = "|'J·ª·ºÔ?$öÂ\u0095dtE".length();
                                                var0 = 0;
                                          }

                                          int var49 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var49, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var4;
                                          var47 = var1++;
                                          var64 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var82 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var42] = var85;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "÷\u0015a®=SX|*\u008b¦\u000f2¶b\u000f";
                                 var9 = "÷\u0015a®=SX|*\u008b¦\u000f2¶b\u000f".length();
                                 var6 = 0;
                           }

                           int var44 = var6;
                           var6 += 8;
                           var11 = var8.substring(var44, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var10;
                           var42 = var7++;
                           var62 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var80 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var24);
                  break;
               default:
                  var17[var15++] = var79;
                  if ((var24 += var13) < var16) {
                     var13 = var14.charAt(var24);
                     continue label88;
                  }

                  var14 = "4[\u008b\t¤.\u0080\u0017\u0015>\u0089Õ:";
                  var16 = "4[\u008b\t¤.\u0080\u0017\u0015>\u0089Õ:".length();
                  var13 = 3;
                  var24 = -1;
            }

            var10000 = var14.substring(++var24, var24 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -7563) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 43;
            case 1 -> 195;
            case 2 -> 78;
            case 3 -> 245;
            case 4 -> 247;
            case 5 -> 40;
            case 6 -> 154;
            case 7 -> 76;
            case 8 -> 44;
            case 9 -> 132;
            case 10 -> 164;
            case 11 -> 66;
            case 12 -> 217;
            case 13 -> 185;
            case 14 -> 35;
            case 15 -> 240;
            case 16 -> 95;
            case 17 -> 104;
            case 18 -> 33;
            case 19 -> 60;
            case 20 -> 94;
            case 21 -> 27;
            case 22 -> 140;
            case 23 -> 203;
            case 24 -> 125;
            case 25 -> 137;
            case 26 -> 50;
            case 27 -> 100;
            case 28 -> 21;
            case 29 -> 158;
            case 30 -> 123;
            case 31 -> 189;
            case 32 -> 16;
            case 33 -> 139;
            case 34 -> 26;
            case 35 -> 150;
            case 36 -> 200;
            case 37 -> 226;
            case 38 -> 14;
            case 39 -> 157;
            case 40 -> 222;
            case 41 -> 103;
            case 42 -> 151;
            case 43 -> 118;
            case 44 -> 67;
            case 45 -> 248;
            case 46 -> 198;
            case 47 -> 124;
            case 48 -> 68;
            case 49 -> 57;
            case 50 -> 15;
            case 51 -> 250;
            case 52 -> 171;
            case 53 -> 184;
            case 54 -> 249;
            case 55 -> 105;
            case 56 -> 244;
            case 57 -> 163;
            case 58 -> 230;
            case 59 -> 85;
            case 60 -> 142;
            case 61 -> 109;
            case 62 -> 48;
            case 63 -> 213;
            case 64 -> 182;
            case 65 -> 1;
            case 66 -> 47;
            case 67 -> 2;
            case 68 -> 99;
            case 69 -> 236;
            case 70 -> 205;
            case 71 -> 28;
            case 72 -> 29;
            case 73 -> 70;
            case 74 -> 179;
            case 75 -> 149;
            case 76 -> 228;
            case 77 -> 113;
            case 78 -> 19;
            case 79 -> 204;
            case 80 -> 31;
            case 81 -> 61;
            case 82 -> 129;
            case 83 -> 18;
            case 84 -> 168;
            case 85 -> 53;
            case 86 -> 176;
            case 87 -> 162;
            case 88 -> 55;
            case 89 -> 45;
            case 90 -> 62;
            case 91 -> 56;
            case 92 -> 136;
            case 93 -> 79;
            case 94 -> 32;
            case 95 -> 241;
            case 96 -> 212;
            case 97 -> 69;
            case 98 -> 89;
            case 99 -> 115;
            case 100 -> 42;
            case 101 -> 220;
            case 102 -> 20;
            case 103 -> 160;
            case 104 -> 167;
            case 105 -> 54;
            case 106 -> 23;
            case 107 -> 223;
            case 108 -> 63;
            case 109 -> 199;
            case 110 -> 218;
            case 111 -> 246;
            case 112 -> 166;
            case 113 -> 147;
            case 114 -> 59;
            case 115 -> 202;
            case 116 -> 138;
            case 117 -> 49;
            case 118 -> 252;
            case 119 -> 144;
            case 120 -> 229;
            case 121 -> 133;
            case 122 -> 51;
            case 123 -> 91;
            case 124 -> 34;
            case 125 -> 4;
            case 126 -> 130;
            case 127 -> 234;
            case 128 -> 191;
            case 129 -> 169;
            case 130 -> 7;
            case 131 -> 251;
            case 132 -> 0;
            case 133 -> 173;
            case 134 -> 180;
            case 135 -> 117;
            case 136 -> 77;
            case 137 -> 224;
            case 138 -> 87;
            case 139 -> 24;
            case 140 -> 126;
            case 141 -> 242;
            case 142 -> 22;
            case 143 -> 106;
            case 144 -> 13;
            case 145 -> 131;
            case 146 -> 187;
            case 147 -> 65;
            case 148 -> 3;
            case 149 -> 81;
            case 150 -> 84;
            case 151 -> 210;
            case 152 -> 25;
            case 153 -> 193;
            case 154 -> 254;
            case 155 -> 231;
            case 156 -> 174;
            case 157 -> 116;
            case 158 -> 183;
            case 159 -> 159;
            case 160 -> 177;
            case 161 -> 255;
            case 162 -> 196;
            case 163 -> 114;
            case 164 -> 181;
            case 165 -> 216;
            case 166 -> 146;
            case 167 -> 9;
            case 168 -> 227;
            case 169 -> 88;
            case 170 -> 8;
            case 171 -> 12;
            case 172 -> 134;
            case 173 -> 201;
            case 174 -> 215;
            case 175 -> 30;
            case 176 -> 82;
            case 177 -> 119;
            case 178 -> 80;
            case 179 -> 127;
            case 180 -> 6;
            case 181 -> 197;
            case 182 -> 98;
            case 183 -> 10;
            case 184 -> 121;
            case 185 -> 135;
            case 186 -> 46;
            case 187 -> 243;
            case 188 -> 165;
            case 189 -> 190;
            case 190 -> 110;
            case 191 -> 233;
            case 192 -> 11;
            case 193 -> 239;
            case 194 -> 206;
            case 195 -> 128;
            case 196 -> 17;
            case 197 -> 74;
            case 198 -> 143;
            case 199 -> 37;
            case 200 -> 73;
            case 201 -> 148;
            case 202 -> 225;
            case 203 -> 111;
            case 204 -> 156;
            case 205 -> 209;
            case 206 -> 172;
            case 207 -> 153;
            case 208 -> 238;
            case 209 -> 145;
            case 210 -> 208;
            case 211 -> 219;
            case 212 -> 120;
            case 213 -> 214;
            case 214 -> 36;
            case 215 -> 152;
            case 216 -> 101;
            case 217 -> 107;
            case 218 -> 235;
            case 219 -> 175;
            case 220 -> 41;
            case 221 -> 58;
            case 222 -> 90;
            case 223 -> 188;
            case 224 -> 253;
            case 225 -> 207;
            case 226 -> 108;
            case 227 -> 178;
            case 228 -> 92;
            case 229 -> 141;
            case 230 -> 93;
            case 231 -> 192;
            case 232 -> 221;
            case 233 -> 5;
            case 234 -> 232;
            case 235 -> 39;
            case 236 -> 97;
            case 237 -> 64;
            case 238 -> 161;
            case 239 -> 71;
            case 240 -> 194;
            case 241 -> 112;
            case 242 -> 75;
            case 243 -> 155;
            case 244 -> 122;
            case 245 -> 211;
            case 246 -> 52;
            case 247 -> 102;
            case 248 -> 170;
            case 249 -> 83;
            case 250 -> 237;
            case 251 -> 86;
            case 252 -> 38;
            case 253 -> 96;
            case 254 -> 186;
            default -> 72;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13907;
      if (g[var3] == null) {
         g[var3] = (int)(c[var3] ^ var1);
      }

      return g[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 28005) & 32767;
      if (j[var3] == null) {
         j[var3] = h[var3] ^ var1;
      }

      return j[var3];
   }

   private static record Inner_a(String m, String u, long e, @Nullable CompletableFuture<SpotifyPurxiyLyrics.Inner_e> K, @Nullable SpotifyPurxiyLyrics.s t) {
      void cancel() {
         if (this.K != null && !this.K.isDone()) {
            this.K.cancel(true);
         }
      }

      public String url() {
         return this.m;
      }

      public String host() {
         return this.u;
      }

      public long sentAt() {
         return this.e;
      }

      @Nullable
      public CompletableFuture<SpotifyPurxiyLyrics.Inner_e> future() {
         return this.K;
      }

      @Nullable
      public SpotifyPurxiyLyrics.s refused() {
         return this.t;
      }
   }

   static record Inner_e(int P, String F, String V) {
      public int status() {
         return this.P;
      }

      public String body() {
         return this.F;
      }

      public String retryAfter() {
         return this.V;
      }
   }

   private static final class Inner_f implements SpotifyPurxiyLyrics.w, AutoCloseable {
      private final ExecutorService W;
      private final HttpClient f;
      private static final String[] a;
      private static final String[] b;

      private Inner_f(long var1) {
         this.W = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor(a(1122352410 - (char)-72, -1122352410 - -((char)-17057), (int)var1));
         this.f = dev.purxiy.loader.fabric.bridge.RenderBridge.visualHttpClient(this.W);
      }

      @Override
      public CompletableFuture<SpotifyPurxiyLyrics.Inner_e> send(HttpRequest var1) {
         long var4x = 0L;
         int var0 = 0;
         int var2x = 0;
         long var2 = 103079761561832L;
         long var10001 = var2 ^ 122170655266951L;
         int var4 = (int)((var2 ^ 122170655266951L) >>> 48);
         int var5 = (int)((var2 ^ 122170655266951L) << 16 >>> 32);
         int var6 = (int)(var10001 << 48 >>> 48);
         long var7 = var2 ^ 1160638094215L;
         CompletableFuture var9 = this.f.sendAsync(var1, MixinHTTPBodyLimit.handler(2097152));
         CompletableFuture var10 = var9.thenApply(
            var3 -> {
               long var4xx = (long)var0 << 48 | (long)var5 << 32 >>> 16 | (long)var2x << 48 >>> 48;
               java.net.http.HttpResponse<?> var3r = (java.net.http.HttpResponse<?>)var3;
               return new SpotifyPurxiyLyrics.Inner_e(
                  var3r.statusCode(),
                  new String((byte[])var3r.body(), StandardCharsets.UTF_8),
                  var3r.headers().firstValue(a(839896560 + 14989, 839896560 + 18641, (int)var4xx)).orElse("")
               );
            }
         );
         var10.whenComplete((_l_var4x, var5x) -> {
            boolean var6x = false;
            CompletableFuture var10000 = var10;
            boolean var10001x = false;
            if (var7 > 0L) {
               if (true) {
                  if (!var10.isCancelled()) {
                     return;
                  }

                  var10000 = var9;
               }

               var10001x = true;
            }

            var10000.cancel(var10001x);
         });
         return var10;
      }

      @Override
      public void close() {
         long var1 = 6977974919909L;
         this.f.shutdownNow();

         try {
            if (!this.f.awaitTermination(Duration.ofSeconds(6L))) {
               int var9 = -1346875320 + -((char)-10925);
               int var10 = -1347006390 - -((char)-11119);
               int var11 = (int)var1;
               throw new IllegalStateException("Lyrics HTTP client did not stop");
            }
         } catch (InterruptedException var7) {
            Thread.currentThread().interrupt();
            int var10002 = -1346875320 + -((char)-10924);
            int var10003 = -1346875320 + -((char)-5221);
            int var10004 = (int)var1;
            throw new IllegalStateException("Lyrics shutdown interrupted");
         } finally {
            this.W.shutdownNow();
         }
      }
      static {
         _vf_static: {
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "[A\u0012[X%ª}\u001dta5l`g°\bçÇ\u001b;c;$`\u0016×Å&ò\u0080\u001b\u00144ûõeð\rüÕ9çÝ\u0010ªbÔH\u009c|,\u0089²@ÔëÄ\u009a";
         int var4 = "[A\u0012[X%ª}\u001dta5l`g°\bçÇ\u001b;c;$`\u0016×Å&ò\u0080\u001b\u00144ûõeð\rüÕ9çÝ\u0010ªbÔH\u009c|,\u0089²@ÔëÄ\u009a".length();
         char var1 = 31;
         int var8 = -1;

         label52:
         while (true) {
            String var10000 = var2.substring(++var8, var8 + var1);
            int var10001 = -1;

            while (true) {
               char[] var20;
               label47: {
                  char[] var11 = var10000.toCharArray();
                  int var10003 = var11.length;
                  int var6 = 0;
                  var20 = var11;
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 46;
                        case 1 -> 121;
                        case 2 -> 11;
                        case 3 -> 99;
                        case 4 -> 36;
                        case 5 -> 21;
                        default -> 10;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var28 = var20;
                        var10004 = var6;
                     }
                  }
               }

               String var35 = new String(var20).intern();
               switch (var10001) {
                  case 0:
                     var5[var3++] = var35;
                     if ((var8 += var1) >= var4) {
                        a = var5;
                        b = new String[4];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "\u000f×C\r®ÉL[¬jQ\u0012ðóø\u0091\u000fE\u000b>\u0004¾óÍ0\u0018ßK «";
                     var4 = "\u000f×C\r®ÉL[¬jQ\u0012ðóø\u0091\u000fE\u000b>\u0004¾óÍ0\u0018ßK «".length();
                     var1 = 11;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 6160) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 203;
               case 1 -> 239;
               case 2 -> 235;
               case 3 -> 201;
               case 4 -> 40;
               case 5 -> 170;
               case 6 -> 208;
               case 7 -> 137;
               case 8 -> 139;
               case 9 -> 221;
               case 10 -> 230;
               case 11 -> 164;
               case 12 -> 128;
               case 13 -> 144;
               case 14 -> 41;
               case 15 -> 168;
               case 16 -> 229;
               case 17 -> 46;
               case 18 -> 219;
               case 19 -> 189;
               case 20 -> 66;
               case 21 -> 140;
               case 22 -> 116;
               case 23 -> 70;
               case 24 -> 196;
               case 25 -> 142;
               case 26 -> 114;
               case 27 -> 96;
               case 28 -> 141;
               case 29 -> 7;
               case 30 -> 8;
               case 31 -> 105;
               case 32 -> 124;
               case 33 -> 59;
               case 34 -> 123;
               case 35 -> 163;
               case 36 -> 174;
               case 37 -> 244;
               case 38 -> 225;
               case 39 -> 133;
               case 40 -> 43;
               case 41 -> 55;
               case 42 -> 13;
               case 43 -> 11;
               case 44 -> 120;
               case 45 -> 132;
               case 46 -> 33;
               case 47 -> 204;
               case 48 -> 151;
               case 49 -> 21;
               case 50 -> 10;
               case 51 -> 95;
               case 52 -> 193;
               case 53 -> 150;
               case 54 -> 184;
               case 55 -> 198;
               case 56 -> 214;
               case 57 -> 254;
               case 58 -> 210;
               case 59 -> 65;
               case 60 -> 113;
               case 61 -> 88;
               case 62 -> 16;
               case 63 -> 4;
               case 64 -> 227;
               case 65 -> 236;
               case 66 -> 6;
               case 67 -> 119;
               case 68 -> 181;
               case 69 -> 246;
               case 70 -> 233;
               case 71 -> 37;
               case 72 -> 126;
               case 73 -> 98;
               case 74 -> 153;
               case 75 -> 1;
               case 76 -> 38;
               case 77 -> 190;
               case 78 -> 134;
               case 79 -> 250;
               case 80 -> 53;
               case 81 -> 71;
               case 82 -> 115;
               case 83 -> 167;
               case 84 -> 234;
               case 85 -> 186;
               case 86 -> 195;
               case 87 -> 131;
               case 88 -> 100;
               case 89 -> 79;
               case 90 -> 197;
               case 91 -> 12;
               case 92 -> 255;
               case 93 -> 155;
               case 94 -> 213;
               case 95 -> 125;
               case 96 -> 17;
               case 97 -> 249;
               case 98 -> 202;
               case 99 -> 93;
               case 100 -> 169;
               case 101 -> 211;
               case 102 -> 68;
               case 103 -> 86;
               case 104 -> 154;
               case 105 -> 118;
               case 106 -> 36;
               case 107 -> 91;
               case 108 -> 243;
               case 109 -> 29;
               case 110 -> 182;
               case 111 -> 78;
               case 112 -> 175;
               case 113 -> 183;
               case 114 -> 77;
               case 115 -> 127;
               case 116 -> 0;
               case 117 -> 5;
               case 118 -> 138;
               case 119 -> 2;
               case 120 -> 176;
               case 121 -> 222;
               case 122 -> 20;
               case 123 -> 147;
               case 124 -> 117;
               case 125 -> 130;
               case 126 -> 57;
               case 127 -> 224;
               case 128 -> 129;
               case 129 -> 73;
               case 130 -> 75;
               case 131 -> 101;
               case 132 -> 45;
               case 133 -> 19;
               case 134 -> 241;
               case 135 -> 238;
               case 136 -> 34;
               case 137 -> 74;
               case 138 -> 161;
               case 139 -> 92;
               case 140 -> 148;
               case 141 -> 194;
               case 142 -> 112;
               case 143 -> 179;
               case 144 -> 31;
               case 145 -> 23;
               case 146 -> 54;
               case 147 -> 223;
               case 148 -> 107;
               case 149 -> 212;
               case 150 -> 14;
               case 151 -> 72;
               case 152 -> 152;
               case 153 -> 30;
               case 154 -> 145;
               case 155 -> 177;
               case 156 -> 32;
               case 157 -> 231;
               case 158 -> 58;
               case 159 -> 218;
               case 160 -> 159;
               case 161 -> 178;
               case 162 -> 94;
               case 163 -> 247;
               case 164 -> 26;
               case 165 -> 252;
               case 166 -> 80;
               case 167 -> 251;
               case 168 -> 81;
               case 169 -> 242;
               case 170 -> 248;
               case 171 -> 50;
               case 172 -> 240;
               case 173 -> 188;
               case 174 -> 97;
               case 175 -> 228;
               case 176 -> 84;
               case 177 -> 110;
               case 178 -> 51;
               case 179 -> 108;
               case 180 -> 237;
               case 181 -> 62;
               case 182 -> 185;
               case 183 -> 61;
               case 184 -> 69;
               case 185 -> 245;
               case 186 -> 121;
               case 187 -> 22;
               case 188 -> 149;
               case 189 -> 157;
               case 190 -> 67;
               case 191 -> 85;
               case 192 -> 207;
               case 193 -> 209;
               case 194 -> 172;
               case 195 -> 135;
               case 196 -> 158;
               case 197 -> 18;
               case 198 -> 24;
               case 199 -> 226;
               case 200 -> 216;
               case 201 -> 191;
               case 202 -> 136;
               case 203 -> 39;
               case 204 -> 9;
               case 205 -> 48;
               case 206 -> 160;
               case 207 -> 220;
               case 208 -> 47;
               case 209 -> 103;
               case 210 -> 102;
               case 211 -> 143;
               case 212 -> 173;
               case 213 -> 56;
               case 214 -> 90;
               case 215 -> 199;
               case 216 -> 82;
               case 217 -> 200;
               case 218 -> 217;
               case 219 -> 76;
               case 220 -> 106;
               case 221 -> 156;
               case 222 -> 166;
               case 223 -> 111;
               case 224 -> 15;
               case 225 -> 35;
               case 226 -> 215;
               case 227 -> 87;
               case 228 -> 253;
               case 229 -> 165;
               case 230 -> 27;
               case 231 -> 232;
               case 232 -> 52;
               case 233 -> 187;
               case 234 -> 89;
               case 235 -> 64;
               case 236 -> 192;
               case 237 -> 104;
               case 238 -> 83;
               case 239 -> 99;
               case 240 -> 63;
               case 241 -> 206;
               case 242 -> 171;
               case 243 -> 122;
               case 244 -> 60;
               case 245 -> 109;
               case 246 -> 28;
               case 247 -> 49;
               case 248 -> 146;
               case 249 -> 44;
               case 250 -> 205;
               case 251 -> 162;
               case 252 -> 25;
               case 253 -> 180;
               case 254 -> 3;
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

            b[var3] = new String(var4).intern();
         }

         return b[var3];
      }
   }

   private static final class Inner_h extends RuntimeException {
      Inner_h() {
         super(null, null, false, false);
      }
   }

   private static record Inner_l(SpotifyHelper_GQ v, long i, boolean F) {
      Inner_l(SpotifyHelper_GQ var1, long var2) {
         this(var1, var2, false);
      }

      public SpotifyHelper_GQ lyrics() {
         return this.v;
      }

      public long expiresAt() {
         return this.i;
      }

      public boolean upgrade() {
         return this.F;
      }
   }

   private static record Inner_m(SpotifyHelper_GQ U, boolean Z, boolean b) {
      Inner_m(SpotifyHelper_GQ var1, boolean var2) {
         this(var1, var2, true);
      }

      public SpotifyHelper_GQ lyrics() {
         return this.U;
      }

      public boolean complete() {
         return this.Z;
      }

      public boolean wordsAsked() {
         return this.b;
      }
   }

   public static final class s extends Exception {
      private final SpotifyHelper_GQ d;

      public s(String var1) {
         this(var1, SpotifyHelper_GQ.f);
      }

      public s(String var1, SpotifyHelper_GQ var2) {
         super(var1);
         this.d = var2;
      }

      public SpotifyHelper_GQ found() {
         return this.d;
      }
   }

   @FunctionalInterface
   interface w {
      CompletableFuture<SpotifyPurxiyLyrics.Inner_e> send(HttpRequest var1);
   }

   public static record Inner_x(String j, String y, String P, long J) {
      String key() {
         return dev.purxiy.features.spotify.SpotifyPurxiyLyrics.normalize(this.j)
            + "|"
            + dev.purxiy.features.spotify.SpotifyPurxiyLyrics.normalize(this.y)
            + "|"
            + dev.purxiy.features.spotify.SpotifyPurxiyLyrics.normalize(this.P)
            + "|"
            + Math.round((double)this.J / 1000.0);
      }

      public String title() {
         return this.j;
      }

      public String artist() {
         return this.y;
      }

      public String album() {
         return this.P;
      }

      public long durationMs() {
         return this.J;
      }
   }
}
