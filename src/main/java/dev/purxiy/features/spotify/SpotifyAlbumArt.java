package dev.purxiy.features.spotify;

import java.nio.ByteBuffer;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1011;
import net.minecraft.class_1011.class_1012;
import javax.annotation.Nullable;

final class SpotifyAlbumArt {
   private static final int w;
   private static final float p = 1.6F;
   private static final ExecutorService N;
   @Nullable
   private dev.purxiy.gfx.texture.TextureTexture Z;
   private String d = "";
   @Nullable
   private dev.purxiy.gfx.texture.TextureTexture G;
   private float u = 1.0F;
   @Nullable
   private CompletableFuture<SpotifyAlbumArt.i> z;
   private String s = "";
   private String j = "";
   private float q;
   private int W = dev.purxiy.ui.theme.ThemePalette.PURPLE;
   private int e = dev.purxiy.ui.theme.ThemePalette.PURPLE;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;

   void want(String var1) {
      if (!var1.equals(this.j)) {
         this.j = var1;
         this.q = 0.0F;
      }
   }

   void offer(String var1, byte[] var2) {
      long var3 = 86663639312249L;
      long var5 = var3 ^ 90095019784541L;
      if (!var1.equals(this.d) && !var1.equals(this.s)) {
         this.s = var1;
         CompletableFuture<SpotifyAlbumArt.i> var7 = this.z;
         this.z = CompletableFuture.supplyAsync(() -> {
            int var4 = (int)((var5 ^ 51075646315537L) >>> 48);
            long var5x = (var5 ^ 51075646315537L) << 16 >>> 16;
            return U(var1, (char)var4, var2, var5x);
         }, N);
         if (var7 != null) {
            var7.thenAccept(var0 -> var0.image().close());
         }
      }
   }

   void update(float var1) {
      long var2 = 120015613290240L;
      long var4 = var2 ^ 12513634148389L;
      CompletableFuture var6 = this.z;
      if (var6 != null && var6.isDone()) {
         this.z = null;
         this.s = "";

         try {
            SpotifyAlbumArt.i var7 = (SpotifyAlbumArt.i)var6.join();
            if (var7.key().equals(this.j)) {
               int var9 = 1342156800 - (char)-27528;
               int var10 = -1342156800 - -20369;
               int var11 = (int)var2;
               this.Z(dev.purxiy.gfx.texture.TextureTexture.of("album art", var7.image()), var7.key(), var7.accent(), var4);
            } else {
               var7.image().close();
            }
         } catch (Exception var8) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.debug("Could not decode album art", var8);
         }
      }

      if (!this.j.equals(this.d)) {
         this.q += var1;
         if (this.q > 1.6F && this.Z != null) {
            this.Z(null, this.j, dev.purxiy.ui.theme.ThemePalette.PURPLE, var4);
         }
      }

      if (this.u < 1.0F) {
         this.u = Math.min(1.0F, this.u + var1 / 0.45F);
         if (this.u >= 1.0F && this.G != null) {
            this.G.close();
            this.G = null;
         }
      }

      if (this.Z == null) {
         this.e = dev.purxiy.ui.theme.ThemePalette.PURPLE;
      }

      this.W = dev.purxiy.gfx.GfxHelper_L.lerp(this.W, this.e, Math.min(1.0F, var1 * 3.5F));
   }

   private void Z(@Nullable dev.purxiy.gfx.texture.TextureTexture var1, String var2, int var3, long var4) {
      label26: {
         boolean var6 = false;
         dev.purxiy.gfx.texture.TextureTexture var10000 = this.G;
         if (var4 > 1L) {
            if (this.G == null) {
               break label26;
            }

            var10000 = this.G;
         }

         var10000.close();
      }

      SpotifyAlbumArt var7 = this;
      if (var4 >= 1L) {
         this.G = this.Z;
         this.Z = var1;
         var7 = this;
      }

      var7.d = var2;
      this.u = this.G == null && var1 == null ? 1.0F : 0.0F;
      this.e = var3;
   }

   void clear() {
      long var1 = 28428111457182L;
      long var3 = var1 ^ 140308766829755L;
      this.j = "";
      if (this.Z != null || this.G != null) {
         this.Z(null, "", dev.purxiy.ui.theme.ThemePalette.PURPLE, var3);
      }
   }

   @Nullable
   dev.purxiy.gfx.texture.TextureTexture current() {
      return this.Z;
   }

   @Nullable
   dev.purxiy.gfx.texture.TextureTexture previous() {
      return this.G;
   }

   float fade() {
      return this.u;
   }

   int accent() {
      return this.W;
   }

   private static SpotifyAlbumArt.i U(String param0, char param1, byte[] param2, long param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: lload 3
      // 006: bipush 16
      // 008: lshl
      // 009: bipush 16
      // 00b: lushr
      // 00c: lor
      // 00d: lstore 5
      // 00f: lload 5
      // 011: dup2
      // 012: ldc2_w 121605698863512
      // 015: lxor
      // 016: lstore 7
      // 018: dup2
      // 019: ldc2_w 43415120647471
      // 01c: lxor
      // 01d: lstore 9
      // 01f: pop2
      // 020: bipush 0
      // 021: istore 11
      // 023: aload 2
      // 024: arraylength
      // 025: sipush 30037
      // 028: ldc2_w 2378691747496722645
      // 02b: lload 5
      // 02d: lxor
      // 02e: invokestatic dev/purxiy/features/spotify/n.a (IJ)I
      // 031: if_icmple 051
      // 034: new java/lang/IllegalArgumentException
      // 037: dup
      // 038: ldc -351791880
      // 03a: sipush -5695
      // 03d: i2c
      // 03e: ineg
      // 03f: isub
      // 040: ldc 351791880
      // 042: sipush -14238
      // 045: i2c
      // 046: isub
      // 047: lload 5
      // 049: l2i
      // 04a: invokestatic dev/purxiy/features/spotify/n.a (III)Ljava/lang/String;
      // 04d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 050: athrow
      // 051: aload 2
      // 052: arraylength
      // 053: invokestatic org/lwjgl/system/MemoryUtil.memAlloc (I)Ljava/nio/ByteBuffer;
      // 056: astore 12
      // 058: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 05b: astore 13
      // 05d: aload 12
      // 05f: aload 2
      // 060: invokevirtual java/nio/ByteBuffer.put ([B)Ljava/nio/ByteBuffer;
      // 063: invokevirtual java/nio/ByteBuffer.flip ()Ljava/nio/ByteBuffer;
      // 066: pop
      // 067: aload 13
      // 069: bipush 1
      // 06a: invokevirtual org/lwjgl/system/MemoryStack.mallocInt (I)Ljava/nio/IntBuffer;
      // 06d: astore 14
      // 06f: aload 13
      // 071: bipush 1
      // 072: invokevirtual org/lwjgl/system/MemoryStack.mallocInt (I)Ljava/nio/IntBuffer;
      // 075: astore 15
      // 077: aload 13
      // 079: bipush 1
      // 07a: invokevirtual org/lwjgl/system/MemoryStack.mallocInt (I)Ljava/nio/IntBuffer;
      // 07d: astore 16
      // 07f: aload 12
      // 081: aload 14
      // 083: aload 15
      // 085: aload 16
      // 087: invokestatic org/lwjgl/stb/STBImage.stbi_info_from_memory (Ljava/nio/ByteBuffer;Ljava/nio/IntBuffer;Ljava/nio/IntBuffer;Ljava/nio/IntBuffer;)Z
      // 08a: ifeq 0fc
      // 08d: aload 14
      // 08f: bipush 0
      // 090: bipush 0
      // 091: iload 1
      // 092: iflt 0a2
      // 095: ifne 0a1
      // 098: invokevirtual java/nio/IntBuffer.get (I)I
      // 09b: ifle 0fc
      // 09e: aload 15
      // 0a0: bipush 0
      // 0a1: bipush 0
      // 0a2: ifne 0b6
      // 0a5: invokevirtual java/nio/IntBuffer.get (I)I
      // 0a8: ifle 0fc
      // 0ab: aload 14
      // 0ad: bipush 0
      // 0ae: iload 1
      // 0af: iflt 0cb
      // 0b2: ifne 0ca
      // 0b5: bipush 0
      // 0b6: invokevirtual java/nio/IntBuffer.get (I)I
      // 0b9: sipush 29184
      // 0bc: ldc2_w 4660178052704241543
      // 0bf: lload 5
      // 0c1: lxor
      // 0c2: invokestatic dev/purxiy/features/spotify/n.a (IJ)I
      // 0c5: if_icmpgt 0fc
      // 0c8: aload 15
      // 0ca: bipush 0
      // 0cb: invokevirtual java/nio/IntBuffer.get (I)I
      // 0ce: sipush 16087
      // 0d1: ldc2_w 7364831371459971925
      // 0d4: lload 5
      // 0d6: lxor
      // 0d7: invokestatic dev/purxiy/features/spotify/n.a (IJ)I
      // 0da: if_icmpgt 0fc
      // 0dd: aload 14
      // 0df: bipush 0
      // 0e0: invokevirtual java/nio/IntBuffer.get (I)I
      // 0e3: i2l
      // 0e4: aload 15
      // 0e6: bipush 0
      // 0e7: invokevirtual java/nio/IntBuffer.get (I)I
      // 0ea: i2l
      // 0eb: lmul
      // 0ec: sipush 11329
      // 0ef: ldc2_w 6988696184742696228
      // 0f2: lload 5
      // 0f4: lxor
      // 0f5: invokestatic dev/purxiy/features/spotify/n.b (IJ)J
      // 0f8: lcmp
      // 0f9: ifle 11a
      // 0fc: new java/lang/IllegalArgumentException
      // 0ff: dup
      // 100: ldc -351791880
      // 102: sipush -5694
      // 105: i2c
      // 106: ineg
      // 107: isub
      // 108: ldc -351791880
      // 10a: sipush -28656
      // 10d: i2c
      // 10e: ineg
      // 10f: isub
      // 110: lload 5
      // 112: l2i
      // 113: invokestatic dev/purxiy/features/spotify/n.a (III)Ljava/lang/String;
      // 116: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 119: athrow
      // 11a: aload 12
      // 11c: aload 14
      // 11e: aload 15
      // 120: aload 16
      // 122: bipush 4
      // 123: invokestatic org/lwjgl/stb/STBImage.stbi_load_from_memory (Ljava/nio/ByteBuffer;Ljava/nio/IntBuffer;Ljava/nio/IntBuffer;Ljava/nio/IntBuffer;I)Ljava/nio/ByteBuffer;
      // 126: astore 17
      // 128: aload 17
      // 12a: bipush 0
      // 12b: iload 1
      // 12c: iflt 16b
      // 12f: ifne 165
      // 132: ifnonnull 163
      // 135: new java/lang/IllegalStateException
      // 138: dup
      // 139: new java/io/IOException
      // 13c: dup
      // 13d: invokestatic org/lwjgl/stb/STBImage.stbi_failure_reason ()Ljava/lang/String;
      // 140: ldc -351791880
      // 142: sipush -5693
      // 145: i2c
      // 146: ineg
      // 147: isub
      // 148: ldc -351791880
      // 14a: sipush -13934
      // 14d: i2c
      // 14e: ineg
      // 14f: isub
      // 150: lload 5
      // 152: l2i
      // 153: invokestatic dev/purxiy/features/spotify/n.a (III)Ljava/lang/String;
      // 156: swap
      // 157: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 15c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 15f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/Throwable;)V
      // 162: athrow
      // 163: aload 17
      // 165: aload 14
      // 167: bipush 0
      // 168: invokevirtual java/nio/IntBuffer.get (I)I
      // 16b: aload 15
      // 16d: bipush 0
      // 16e: invokevirtual java/nio/IntBuffer.get (I)I
      // 171: lload 7
      // 173: dup2_x1
      // 174: pop2
      // 175: invokestatic dev/purxiy/features/spotify/n.R (Ljava/nio/ByteBuffer;IJI)Lnet/minecraft/class_1011;
      // 178: astore 18
      // 17a: iload 1
      // 17b: new dev/purxiy/features/spotify/n$i
      // 17e: dup
      // 17f: aload 0
      // 180: aload 18
      // 182: aload 18
      // 184: lload 9
      // 186: invokestatic dev/purxiy/features/spotify/n.U (Lnet/minecraft/class_1011;J)I
      // 189: invokespecial dev/purxiy/features/spotify/n$i.<init> (Ljava/lang/String;Lnet/minecraft/class_1011;I)V
      // 18c: astore 19
      // 18e: iflt 1ab
      // 191: aload 17
      // 193: invokestatic org/lwjgl/stb/STBImage.stbi_image_free (Ljava/nio/ByteBuffer;)V
      // 196: aload 13
      // 198: lload 3
      // 199: lconst_0
      // 19a: lcmp
      // 19b: iflt 1a3
      // 19e: ifnull 1a6
      // 1a1: aload 13
      // 1a3: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 1a6: aload 12
      // 1a8: invokestatic org/lwjgl/system/MemoryUtil.memFree (Ljava/nio/Buffer;)V
      // 1ab: aload 19
      // 1ad: areturn
      // 1ae: astore 20
      // 1b0: aload 17
      // 1b2: invokestatic org/lwjgl/stb/STBImage.stbi_image_free (Ljava/nio/ByteBuffer;)V
      // 1b5: aload 20
      // 1b7: athrow
      // 1b8: astore 14
      // 1ba: aload 13
      // 1bc: iload 1
      // 1bd: iflt 1c5
      // 1c0: ifnull 1d4
      // 1c3: aload 13
      // 1c5: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 1c8: goto 1d4
      // 1cb: astore 15
      // 1cd: aload 14
      // 1cf: aload 15
      // 1d1: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1d4: aload 14
      // 1d6: athrow
      // 1d7: astore 21
      // 1d9: aload 12
      // 1db: invokestatic org/lwjgl/system/MemoryUtil.memFree (Ljava/nio/Buffer;)V
      // 1de: aload 21
      // 1e0: athrow
      return null;
   }
   private static class_1011 R(ByteBuffer var0, int var1, long var2, int var4) {
      boolean var33 = false;
      int var6 = Math.min(var1, var4);
      long var10001 = 8103529668056385302L ^ var2;
      int var7 = (var1 - var6) / 2;
      int var8 = (var4 - var6) / 2;
      boolean var5 = false;
      int var9 = Math.min(a(13056, var10001), var6);
      class_1011 var10 = new class_1011(class_1012.field_4997, var9, var9, false);
      double var11 = (double)var6 / (double)var9;
      int var13 = 0;

      label105:
      while (true) {
         int var10000 = var13;
         int var35 = var9;

         label102:
         while (var10000 < var35 || var2 <= 0L) {
            int var14 = var8 + (int)Math.floor((double)var13 * var11);
            int var15 = Math.max(var14 + 1, var8 + (int)Math.floor((double)(var13 + 1) * var11));
            int var16 = 0;

            while (var16 < var9) {
               int var17 = var7 + (int)Math.floor((double)var16 * var11);
               var10000 = var17;
               var35 = 1;
               if (var5) {
                  continue label102;
               }

               var10000 = Math.max(var17 + 1, var7 + (int)Math.floor((double)(var16 + 1) * var11));
               if (var2 >= 0L) {
                  int var18 = var10000;
                  long var19 = 0L;
                  long var21 = 0L;
                  long var23 = 0L;
                  long var25 = 0L;
                  int var27 = 0;
                  int var28 = var14;
                  var10000 = var14;

                  label113: {
                     label93:
                     while (var10000 < var15) {
                        var33 = var5;

                        label90:
                        while (true) {
                           if (var2 < 1L) {
                              break label113;
                           }

                           if (var33) {
                              var33 = var5;
                              break label113;
                           }

                           int var29 = var17;

                           while (true) {
                              if (var29 >= var18) {
                                 break label90;
                              }

                              var10000 = var28;
                              if (var5) {
                                 continue label93;
                              }

                              int var30 = (var28 * var1 + var29) * 4;
                              var33 = var5;
                              var19 += (long)(var0.get(var30) & a(9974, 8507356828535362274L ^ var2));
                              var21 += (long)(var0.get(var30 + 1) & a(10677, 3778960385322753452L ^ var2));
                              if (var2 < 0L) {
                                 break;
                              }

                              var23 += (long)(var0.get(var30 + 2) & a(10677, 3778960385322753452L ^ var2));
                              var25 += (long)(var0.get(var30 + 3) & a(10677, 3778960385322753452L ^ var2));
                              var27++;
                              var29++;
                              if (var5) {
                                 break label90;
                              }
                           }
                        }

                        if (var2 <= 1L) {
                           var16++;
                           var33 = var5;
                           break label113;
                        }

                        var28++;
                        if (var5) {
                           break;
                        }

                        var10000 = var28;
                     }

                     if (var2 < 1L) {
                        return var10;
                     }

                     var10.method_61941(
                        var16,
                        var13,
                        (int)(var25 / (long)var27) << a(7736, 8926061266283997739L ^ var2)
                           | (int)(var19 / (long)var27) << a(23234, 7854317177225375440L ^ var2)
                           | (int)(var21 / (long)var27) << a(4216, 4523155418444309609L ^ var2)
                           | (int)(var23 / (long)var27)
                     );
                     var16++;
                     var33 = var5;
                  }

                  if (var33) {
                     break;
                  }
               } else {
                  var16 = var10000;
               }
            }

            var13++;
            if (var2 <= 1L) {
               break;
            }

            if (!var5) {
               continue label105;
            }

            if (var2 > 0L) {
               break;
            }
         }

         return var10;
      }
   }

   private static int U(class_1011 var0, long var1) {
      int var37 = 0;
      long var3 = var1 ^ 53076196925046L;
      long var5 = var1 ^ 63559935374925L;
      int var8 = a(7868, 4491087591566147100L ^ var1);
      float[] var9 = new float[var8];
      float[] var10 = new float[var8];
      float[] var11 = new float[var8];
      float[] var12 = new float[var8];
      float[] var13 = new float[3];
      float var14 = 0.0F;
      int var15 = 0;
      byte var7 = 0;

      while (true) {
         if (var15 < var0.method_4323()) {
            byte var10000 = var7;
            if (var1 >= 0L) {
               if (var7 != 0) {
                  break;
               }

               var10000 = 0;
            }

            byte var16 = var10000;

            label164: {
               while (true) {
                  if (var16 < var0.method_4307()) {
                     int var17 = var0.method_61940(var16, var15);
                     var10000 = var7;
                     if (var1 < 1L) {
                        break label164;
                     }

                     float var18 = (float)(var17 >> a(19261, 5680622649454209942L ^ var1) & a(10677, 3779040805135337755L ^ var1)) / 255.0F;
                     float var19 = (float)(var17 >> a(21765, 4666556525258749353L ^ var1) & a(10677, 3779040805135337755L ^ var1)) / 255.0F;
                     float var20 = (float)(var17 & a(10677, 3779040805135337755L ^ var1)) / 255.0F;
                     if (var7 != 0) {
                        break;
                     }

                     var10000 = var7;
                     if (var1 > 0L) {
                        if (var7 == 0) {
                           label176: {
                              m(var5, var18, var19, var20, var13);
                              float[] var31 = var13;
                              byte var10001 = 1;
                              if (var1 >= 1L) {
                                 if (var13[1] < 0.2F) {
                                    break label176;
                                 }

                                 var31 = var13;
                                 var10001 = 2;
                              }

                              float var32 = var31[var10001];
                              if (var7 == 0) {
                                 float var38 = 0.18F;
                                 if (var1 >= 1L) {
                                    if (var32 < 0.18F && var7 == 0) {
                                       break label176;
                                    }

                                    var32 = var13[1] * var13[1];
                                    var38 = var13[2];
                                 }

                                 var32 *= var38;
                              }

                              float var21 = var32;
                              int var22 = Math.min(var8 - 1, (int)(var13[0] * (float)var8));
                              var9[var22] += var21;
                              var10[var22] += var18 * var21;
                              var11[var22] += var19 * var21;
                              var12[var22] += var20 * var21;
                              var14 += var21;
                           }

                           var16 += 2;
                        }

                        var10000 = var7;
                     }

                     if (var10000 == 0) {
                        continue;
                     }
                  }

                  if (var1 > 0L) {
                     var15 += 2;
                  }
                  break;
               }

               var10000 = var7;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var1 > 1L) {
            var15 = -1;
         }
         break;
      }

      float var23 = 0.0F;
      int var24 = 0;

      float var33;
      label124: {
         float var39;
         label177: {
            label178: {
               label121: {
                  float var10002;
                  while (true) {
                     if (var24 < var8) {
                        var33 = var9[var24];
                        var39 = 0.5F;
                        if (var1 < 1L) {
                           break label121;
                        }

                        var10002 = var9[(var24 + var8 - 1) % var8];
                        if (var7 != 0) {
                           break;
                        }

                        float var25 = var33 + 0.5F * (var10002 + var9[(var24 + 1) % var8]);
                        byte var34 = var7;
                        if (var1 > 0L) {
                           if (var7 == 0) {
                              label111: {
                                 var33 = var25;
                                 if (var1 > 1L) {
                                    if (!(var25 > var23)) {
                                       break label111;
                                    }

                                    var33 = var25;
                                 }

                                 var23 = var33;
                                 var15 = var24;
                              }

                              var24++;
                           }

                           var34 = var7;
                        }

                        if (var34 == 0) {
                           continue;
                        }
                     }

                     int var36 = var0.method_4307();
                     if (var1 >= 0L) {
                        var37 = ((var36 / 2));
                        if (var1 <= 0L) {
                           break label178;
                        }

                        int var43 = var37 * (var0.method_4323() / 2);
                        if (var7 != 0) {
                           return var43;
                        }

                        var24 = var43;
                        var36 = var15;
                     }

                     if (var1 > 1L) {
                        if (var36 < 0) {
                           return dev.purxiy.ui.theme.ThemePalette.PURPLE;
                        }

                        float var41;
                        var36 = (var41 = var9[var15] - 0.0F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                     }

                     if (var7 != 0) {
                        return var36;
                     }

                     if (var36 <= 0) {
                        return dev.purxiy.ui.theme.ThemePalette.PURPLE;
                     }

                     var33 = var14;
                     int var40 = var7;
                     if (var1 >= 1L) {
                        if (var7 != 0) {
                           break label124;
                        }

                        var40 = var24;
                     }

                     var39 = (float)var40;
                     var10002 = 0.012F;
                     break;
                  }

                  var39 *= var10002;
               }

               if (var1 < 0L) {
                  break label177;
               }

               float var42;
               var37 = (((var42 = var33 - var39) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1)));
            }

            if (var37 < 0) {
               return dev.purxiy.ui.theme.ThemePalette.PURPLE;
            }

            var33 = var10[var15];
            var39 = var9[var15];
         }

         var33 /= var39;
      }

      float var26 = var33;
      float var27 = var11[var15] / var9[var15];
      float var28 = var12[var15] / var9[var15];
      m(var5, var26, var27, var28, var13);
      return J(var13[0], Math.max(0.42F, Math.min(0.82F, var13[1])), var3, Math.max(0.8F, Math.min(0.98F, var13[2])));
   }

   private static void m(long var0, float var2, float var3, float var4, float[] var5) {
      boolean var6;
      float var7;
      float var9;
      float var10;
      label92: {
         var7 = Math.max(var2, Math.max(var3, var4));
         float var8 = Math.min(var2, Math.min(var3, var4));
         var9 = var7 - var8;
         var6 = false;
         float var10000 = var9;
         float var10001 = 1.0E-6F;
         boolean var10002 = var6;
         if (var0 > 0L) {
            if (!var6) {
               label84: {
                  if (var9 <= 1.0E-6F) {
                     var10000 = 0.0F;
                     if (var0 <= 0L) {
                        break label84;
                     }

                     var10 = 0.0F;
                     if (!var6) {
                        break label92;
                     }
                  }

                  var10000 = var7;
               }

               var10001 = var2;
            }

            var10002 = var6;
         }

         label94: {
            if (!var10002) {
               label71: {
                  if (var10000 == var10001) {
                     var10000 = (var3 - var4) / var9;
                     float var18;
                     int var14 = (var18 = var3 - var4) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
                     if (!var6) {
                        var14 = var14 < 0 ? a(12249, 1379346544690919731L ^ var0) : 0;
                     }

                     var10000 += (float)var14;
                     if (var0 <= 1L) {
                        break label71;
                     }

                     var10 = var10000 / 6.0F;
                     if (!var6) {
                        break label92;
                     }
                  }

                  var10000 = var7;
               }

               if (var6) {
                  break label94;
               }

               var10001 = var3;
            }

            label61: {
               if (var10000 == var10001) {
                  var10000 = var4;
                  if (var0 <= 0L) {
                     break label61;
                  }

                  var10 = ((var4 - var2) / var9 + 2.0F) / 6.0F;
                  if (!var6) {
                     break label92;
                  }
               }

               var10000 = (var2 - var3) / var9 + 4.0F;
            }

            var10000 /= 6.0F;
         }

         var10 = var10000;
      }

      float[] var13;
      byte var15;
      float var17;
      label52: {
         label97: {
            var13 = var5;
            var15 = 0;
            if (var0 >= 1L) {
               var17 = var10;
               if (var6) {
                  break label97;
               }

               var5[0] = var10;
               var13 = var5;
               var15 = 1;
            }

            var17 = var7;
            if (var0 <= 0L) {
               break label52;
            }

            if (var7 <= 0.0F) {
               var17 = 0.0F;
               break label52;
            }

            var17 = var9;
         }

         var17 /= var7;
      }

      var13[var15] = var17;
      var5[2] = var7;
   }

   private static int J(float var0, float var1, long var2, float var4) {
      int var9 = (int)Math.floor((double)(var0 * 6.0F)) % a(4428, 3667163593209409427L ^ var2);
      float var10 = var0 * 6.0F - (float)Math.floor((double)(var0 * 6.0F));
      float var11 = var4 * (1.0F - var1);
      float var12 = var4 * (1.0F - var10 * var1);
      float var13 = var4 * (1.0F - (1.0F - var10) * var1);
      byte var5 = 0;
      float var6;
      float var7;
      float var8;
      switch (var9) {
         case 0:
            var6 = var4;
            var7 = var13;
            var8 = var11;
            if (var2 <= 0L) {
               return var5;
            }

            if (var5 == 0) {
               break;
            }
         case 1:
            var6 = var12;
            var7 = var4;
            var8 = var11;
            if (var2 <= 1L) {
               return var5;
            }

            if (var5 == 0) {
               break;
            }
         case 2:
            var6 = var11;
            var7 = var4;
            var8 = var13;
            if (var2 <= 0L) {
               return var5;
            }

            if (var5 == 0) {
               break;
            }
         case 3:
            var6 = var11;
            var7 = var12;
            var8 = var4;
            if (var2 <= 0L) {
               return var5;
            }

            if (var5 == 0) {
               break;
            }
         case 4:
            var6 = var13;
            var7 = var11;
            var8 = var4;
            if (var2 <= 1L) {
               return var5;
            }

            if (var5 == 0) {
               break;
            }
         default:
            var6 = var4;
            var7 = var11;
            var8 = var12;
      }

      return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, var6, var7, var8);
   }

   static void stopDecoder() {
      long var0 = 27928302926123L;
      long var2 = var0 ^ 115495342120207L;
      N.shutdown();
      g(N, var2, "album decoder");
   }
   private static void g(ExecutorService var0, long var1, String var3) {
      label22: {
         boolean var4 = false;
         if (var1 >= 0L) {
            try {
               if (var0.awaitTermination(b(31944, 2762837575556965309L ^ var1), TimeUnit.SECONDS)) {
                  return;
               }

               var0.shutdownNow();
            } catch (InterruptedException var7) {
               boolean var10001 = false;
               break label22;
            }
         }

         try {
            int var9 = 1245951420 + (char)-23823;
            int var10 = -1245951420 + -20419;
            int var11 = (int)var1;
            throw new IllegalStateException(var3 + " did not stop");
         } catch (Exception var6) {
            boolean var8 = false;
         }
      }

      var0.shutdownNow();
      Thread.currentThread().interrupt();
      throw new IllegalStateException(var3 + " interrupted");
   }

   void closeOwned() {
      CompletableFuture var1 = this.z;
      this.z = null;
      if (var1 != null && var1.isDone() && !var1.isCompletedExceptionally() && !var1.isCancelled()) {
         ((SpotifyAlbumArt.i)var1.join()).image().close();
      }

      if (this.Z != null) {
         this.Z.close();
      }

      if (this.G != null) {
         this.G.close();
      }

      this.Z = null;
      this.G = null;
   }
   static {
      long var19 = 124231608640438L;
      String[] var17 = new String[9];
      int var15 = 0;
      String var14 = "\u0086b\u0005é!ÎmpQ\u001fSt\u0095\t\u0002û÷ÂXÖ¨òr\fÔíH¤*iü\u001a\u008dt\u0083õ\u001aè\u0011Ûå!\b 4\u009d¼\u00043~ÂÚá\u000b½Ìí\u000f\u0080D)÷ù\u00102ÊöÓn\u0001«IcºÑñ´½¾ô\u0010§Û1µ\t*lv´wª®m[þ\u0081\u0016\u000eg\u0004\"¯Ø¯(.¼BÈ÷iª\u0082N\baø\u0003Õ";
      int var16 = "\u0086b\u0005é!ÎmpQ\u001fSt\u0095\t\u0002û÷ÂXÖ¨òr\fÔíH¤*iü\u001a\u008dt\u0083õ\u001aè\u0011Ûå!\b 4\u009d¼\u00043~ÂÚá\u000b½Ìí\u000f\u0080D)÷ù\u00102ÊöÓn\u0001«IcºÑñ´½¾ô\u0010§Û1µ\t*lv´wª®m[þ\u0081\u0016\u000eg\u0004\"¯Ø¯(.¼BÈ÷iª\u0082N\baø\u0003Õ"
         .length();
      char var13 = '\r';
      int var23 = -1;

      label79:
      while (true) {
         String var10000 = var14.substring(++var23, var23 + var13);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label74: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var18 = 0;
               var45 = var29;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var29;
                  var10004 = var18;
               } else {
                  var45 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label74;
                  }

                  var56 = var29;
                  var10004 = var18;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var18 % 7) {
                     case 0 -> 125;
                     case 1 -> 18;
                     case 2 -> 55;
                     case 3 -> 107;
                     case 4 -> 3;
                     case 5 -> 24;
                     default -> 98;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var45;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var56 = var45;
                     var10004 = var18;
                  }
               }
            }

            String var63 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var63;
                  if ((var23 += var13) >= var16) {
                     a = var17;
                     b = new String[9];
                     long[] var10 = new long[15];
                     int var7 = 0;
                     String var8 = "Ê¸HzZP\u000eÛde\u009f«c¯J(\u008cãgÃ8\u001fûÔ] 7HãÕÄzÝ{\b&ôÃf\r¿ÉåöÿAJ¨\u0013§\u008ce¡Ìr\u0006\u0089Å¢\u001fé¿ÒÄ\u00808êð\u0099iÊÖ\u008fïkk5c\u0081\r Õ.>\u0098Ý¡VFÖÆ£TûýH¿ú¸ìP\u0097EO";
                     int var9 = "Ê¸HzZP\u000eÛde\u009f«c¯J(\u008cãgÃ8\u001fûÔ] 7HãÕÄzÝ{\b&ôÃf\r¿ÉåöÿAJ¨\u0013§\u008ce¡Ìr\u0006\u0089Å¢\u001fé¿ÒÄ\u00808êð\u0099iÊÖ\u008fïkk5c\u0081\r Õ.>\u0098Ý¡VFÖÆ£TûýH¿ú¸ìP\u0097EO"
                        .length();
                     int var6 = 0;

                     label53:
                     while (true) {
                        int var36 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var36, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var10;
                        var36 = var7++;
                        long var51 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var68 = var51 ^ var19;
                           switch (var64) {
                              case 0:
                                 var25[var36] = var68;
                                 if (var6 >= var9) {
                                    c = var10;
                                    f = new Integer[15];
                                    short var26 = 1994;
                                    w = 256;
                                    long[] var4 = new long[2];
                                    int var1 = 0;
                                    String var2 = "`ü\u0097\u0088øXô§&W\u0092³¡\u008f¤)";
                                    int var3 = "`ü\u0097\u0088øXô§&W\u0092³¡\u008f¤)".length();
                                    int var0 = 0;

                                    do {
                                       int var40 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       var40 = var1++;
                                       var68 = (
                                             ((long)var5[0] & 255L) << 56
                                                | ((long)var5[1] & 255L) << 48
                                                | ((long)var5[2] & 255L) << 40
                                                | ((long)var5[3] & 255L) << 32
                                                | ((long)var5[4] & 255L) << 24
                                                | ((long)var5[5] & 255L) << 16
                                                | ((long)var5[6] & 255L) << 8
                                                | (long)var5[7] & 255L
                                          )
                                          ^ var19;
                                       byte var66 = -1;
                                       var4[var40] = var68;
                                    } while (var0 < var3);

                                    g = var4;
                                    h = new Long[2];
                                    int var27 = -320335080 + -((char)-19491);
                                    var36 = 320466150 - (char)-2571;
                                    int var53 = (int)var19;
                                    N = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy Album Art");
                                    break label79;
                                 }
                                 break;
                              default:
                                 var25[var36] = var68;
                                 if (var6 < var9) {
                                    continue label53;
                                 }

                                 var8 = "Bº\u008e}\u008am\u0086\u0004íã:)\u008aö\u001f*";
                                 var9 = "Bº\u008e}\u008am\u0086\u0004íã:)\u008aö\u001f*".length();
                                 var6 = 0;
                           }

                           int var38 = var6;
                           var6 += 8;
                           var11 = var8.substring(var38, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var10;
                           var36 = var7++;
                           var51 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var23);
                  break;
               default:
                  var17[var15++] = var63;
                  if ((var23 += var13) < var16) {
                     var13 = var14.charAt(var23);
                     continue label79;
                  }

                  var14 = "Ùò.±}î\u0081)Oö\u0001\u0091\u001eIZ½ \u0082\rÚ¥ì\t;¯ÁÊígÿî\u0010";
                  var16 = "Ùò.±}î\u0081)Oö\u0001\u0091\u001eIZ½ \u0082\rÚ¥ì\t;¯ÁÊígÿî\u0010".length();
                  var13 = 18;
                  var23 = -1;
            }

            var10000 = var14.substring(++var23, var23 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 31881) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 162;
            case 1 -> 130;
            case 2 -> 228;
            case 3 -> 53;
            case 4 -> 126;
            case 5 -> 164;
            case 6 -> 149;
            case 7 -> 34;
            case 8 -> 214;
            case 9 -> 118;
            case 10 -> 182;
            case 11 -> 171;
            case 12 -> 159;
            case 13 -> 157;
            case 14 -> 251;
            case 15 -> 56;
            case 16 -> 102;
            case 17 -> 76;
            case 18 -> 212;
            case 19 -> 255;
            case 20 -> 170;
            case 21 -> 119;
            case 22 -> 141;
            case 23 -> 66;
            case 24 -> 37;
            case 25 -> 98;
            case 26 -> 232;
            case 27 -> 113;
            case 28 -> 103;
            case 29 -> 82;
            case 30 -> 125;
            case 31 -> 75;
            case 32 -> 38;
            case 33 -> 97;
            case 34 -> 71;
            case 35 -> 148;
            case 36 -> 230;
            case 37 -> 88;
            case 38 -> 140;
            case 39 -> 220;
            case 40 -> 54;
            case 41 -> 249;
            case 42 -> 203;
            case 43 -> 70;
            case 44 -> 226;
            case 45 -> 196;
            case 46 -> 187;
            case 47 -> 229;
            case 48 -> 2;
            case 49 -> 57;
            case 50 -> 5;
            case 51 -> 46;
            case 52 -> 134;
            case 53 -> 4;
            case 54 -> 47;
            case 55 -> 223;
            case 56 -> 191;
            case 57 -> 242;
            case 58 -> 132;
            case 59 -> 120;
            case 60 -> 199;
            case 61 -> 152;
            case 62 -> 83;
            case 63 -> 93;
            case 64 -> 180;
            case 65 -> 235;
            case 66 -> 87;
            case 67 -> 52;
            case 68 -> 107;
            case 69 -> 44;
            case 70 -> 106;
            case 71 -> 194;
            case 72 -> 28;
            case 73 -> 27;
            case 74 -> 183;
            case 75 -> 163;
            case 76 -> 74;
            case 77 -> 29;
            case 78 -> 50;
            case 79 -> 40;
            case 80 -> 244;
            case 81 -> 10;
            case 82 -> 161;
            case 83 -> 158;
            case 84 -> 138;
            case 85 -> 84;
            case 86 -> 6;
            case 87 -> 248;
            case 88 -> 176;
            case 89 -> 175;
            case 90 -> 221;
            case 91 -> 208;
            case 92 -> 94;
            case 93 -> 123;
            case 94 -> 216;
            case 95 -> 168;
            case 96 -> 116;
            case 97 -> 39;
            case 98 -> 99;
            case 99 -> 20;
            case 100 -> 239;
            case 101 -> 62;
            case 102 -> 219;
            case 103 -> 108;
            case 104 -> 15;
            case 105 -> 241;
            case 106 -> 218;
            case 107 -> 207;
            case 108 -> 127;
            case 109 -> 3;
            case 110 -> 41;
            case 111 -> 42;
            case 112 -> 25;
            case 113 -> 133;
            case 114 -> 179;
            case 115 -> 13;
            case 116 -> 31;
            case 117 -> 205;
            case 118 -> 12;
            case 119 -> 240;
            case 120 -> 156;
            case 121 -> 117;
            case 122 -> 9;
            case 123 -> 234;
            case 124 -> 177;
            case 125 -> 253;
            case 126 -> 135;
            case 127 -> 115;
            case 128 -> 81;
            case 129 -> 169;
            case 130 -> 198;
            case 131 -> 65;
            case 132 -> 137;
            case 133 -> 178;
            case 134 -> 145;
            case 135 -> 144;
            case 136 -> 85;
            case 137 -> 222;
            case 138 -> 111;
            case 139 -> 67;
            case 140 -> 11;
            case 141 -> 23;
            case 142 -> 245;
            case 143 -> 155;
            case 144 -> 95;
            case 145 -> 48;
            case 146 -> 233;
            case 147 -> 195;
            case 148 -> 131;
            case 149 -> 49;
            case 150 -> 153;
            case 151 -> 45;
            case 152 -> 136;
            case 153 -> 24;
            case 154 -> 73;
            case 155 -> 51;
            case 156 -> 247;
            case 157 -> 128;
            case 158 -> 110;
            case 159 -> 186;
            case 160 -> 1;
            case 161 -> 55;
            case 162 -> 101;
            case 163 -> 204;
            case 164 -> 206;
            case 165 -> 167;
            case 166 -> 188;
            case 167 -> 79;
            case 168 -> 190;
            case 169 -> 201;
            case 170 -> 105;
            case 171 -> 22;
            case 172 -> 238;
            case 173 -> 33;
            case 174 -> 122;
            case 175 -> 254;
            case 176 -> 150;
            case 177 -> 26;
            case 178 -> 86;
            case 179 -> 165;
            case 180 -> 18;
            case 181 -> 246;
            case 182 -> 64;
            case 183 -> 243;
            case 184 -> 215;
            case 185 -> 21;
            case 186 -> 213;
            case 187 -> 211;
            case 188 -> 224;
            case 189 -> 78;
            case 190 -> 80;
            case 191 -> 147;
            case 192 -> 30;
            case 193 -> 231;
            case 194 -> 200;
            case 195 -> 227;
            case 196 -> 189;
            case 197 -> 142;
            case 198 -> 90;
            case 199 -> 129;
            case 200 -> 139;
            case 201 -> 19;
            case 202 -> 32;
            case 203 -> 160;
            case 204 -> 114;
            case 205 -> 60;
            case 206 -> 68;
            case 207 -> 7;
            case 208 -> 109;
            case 209 -> 121;
            case 210 -> 197;
            case 211 -> 96;
            case 212 -> 104;
            case 213 -> 146;
            case 214 -> 210;
            case 215 -> 154;
            case 216 -> 92;
            case 217 -> 252;
            case 218 -> 250;
            case 219 -> 172;
            case 220 -> 100;
            case 221 -> 0;
            case 222 -> 174;
            case 223 -> 185;
            case 224 -> 209;
            case 225 -> 17;
            case 226 -> 89;
            case 227 -> 112;
            case 228 -> 14;
            case 229 -> 151;
            case 230 -> 166;
            case 231 -> 35;
            case 232 -> 36;
            case 233 -> 77;
            case 234 -> 8;
            case 235 -> 184;
            case 236 -> 58;
            case 237 -> 63;
            case 238 -> 91;
            case 239 -> 236;
            case 240 -> 61;
            case 241 -> 59;
            case 242 -> 192;
            case 243 -> 143;
            case 244 -> 237;
            case 245 -> 181;
            case 246 -> 193;
            case 247 -> 225;
            case 248 -> 124;
            case 249 -> 16;
            case 250 -> 72;
            case 251 -> 202;
            case 252 -> 217;
            case 253 -> 43;
            case 254 -> 173;
            default -> 69;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30655;
      if (f[var3] == null) {
         f[var3] = (int)(c[var3] ^ var1);
      }

      return f[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 31568) & 32767;
      if (h[var3] == null) {
         h[var3] = g[var3] ^ var1;
      }

      return h[var3];
   }

   private static record i(String Y, class_1011 z, int C) {
      public String key() {
         return this.Y;
      }

      public class_1011 image() {
         return this.z;
      }

      public int accent() {
         return this.C;
      }
   }
}
