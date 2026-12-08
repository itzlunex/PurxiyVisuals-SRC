package dev.purxiy.features.home;

final class HomeISO885913 {
   static final HomeISO885913.z f;
   static final HomeISO885913.z C;
   static final HomeISO885913.z c;
   static final HomeISO885913.z X;
   private final HomeISO885913.z l;
   private HomeISO885913.z a;
   private HomeISO885913.z k;
   private String n;
   private double t;
   private boolean J;
   private HomeISO885913.z Y;
   private static final String[] b;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] g;

   HomeISO885913() {
      super();
      this.l = C.copy();
      this.a = C.copy();
      this.k = C;
      this.n = "Day";
      this.t = -100.0;
      this.J = true;
      this.Y = C.copy();
   }

   HomeISO885913.z update(String var1, double var2, double var4) {
      long var6 = 112368026185928L;
      long var10001 = var6 ^ 108685576341341L;
      int var8 = (int)((var6 ^ 108685576341341L) >>> 48);
      int var9 = (int)((var6 ^ 108685576341341L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      HomeISO885913.z var11 = this.E(var1, (short)var8, (char)var9, var10);
      if (this.J) {
         this.J = false;
         this.n = var1;
         this.k = var11;
         this.l.set(var11, var11, 0.0F);
         this.a = this.l.copy();
         return this.l;
      } else {
         if (!var1.equals(this.n)) {
            this.n = var1;
            this.a = this.l.copy();
            this.t = var2;
         }

         this.k = var11;
         float var12 = (float)Math.min(1.0, Math.max(0.0, (var2 - this.t) / var4));
         var12 = var12 * var12 * (3.0F - 2.0F * var12);
         this.l.set(this.a, this.k, var12);
         return this.l;
      }
   }

   HomeISO885913.z current() {
      return this.l;
   }

   private HomeISO885913.z E(String var1, short var2, char var3, int var4) {
      long var7;
      int var10000;
      long var5 = (long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32;
      var7 = var5 ^ 61329190840792L;
      boolean var9 = false;
      byte var11 = -1;
      var10000 = var1.hashCode();
      label75:
      if (!var9) {
         label78: {
            label72: {
               label79: {
                  label70: {
                     label80: {
                        switch (var10000) {
                           case -1390162012:
                              var10000 = ((var1.equals(a(312208740 + (char)-14219, -312208740 + -((char)-4121), (int)var5))) ? 1 : 0);
                              if (var9) {
                                 break label75;
                              }

                              if (var10000 == 0) {
                                 break label78;
                              }

                              var10000 = 0;
                              if (var2 < 0) {
                                 break;
                              }

                              var11 = 0;
                              if (!var9) {
                                 break label78;
                              }
                           case -1807305034:
                              var10000 = ((var1.equals(a(312208740 + (char)-14218, 312208740 + (char)-6504, (int)var5))) ? 1 : 0);
                              break;
                           case 75265016:
                              break label80;
                           case 1061379055:
                              break label79;
                           default:
                              break label78;
                        }

                        if (var9) {
                           break label75;
                        }

                        if (var10000 == 0) {
                           break label78;
                        }

                        var10000 = 1;
                        if (var2 < 0) {
                           break label70;
                        }

                        var11 = 1;
                        if (!var9) {
                           break label78;
                        }
                     }

                     var10000 = ((var1.equals(a(312208740 + (char)-14220, -312208740 + -((char)-5467), (int)var5))) ? 1 : 0);
                  }

                  if (var9) {
                     break label75;
                  }

                  if (var10000 == 0) {
                     break label78;
                  }

                  var10000 = 2;
                  if (var3 <= 0) {
                     break label72;
                  }

                  var11 = 2;
                  if (!var9) {
                     break label78;
                  }
               }

               var10000 = ((var1.equals(a(312208740 + (char)-14215, -312208740 + -((char)-26334), (int)var5))) ? 1 : 0);
            }

            if (var9) {
               break label75;
            }

            if (var10000 != 0) {
               var11 = 3;
            }
         }

         var10000 = var11;
      }
      return switch (var10000) {
         case 0 -> f;
         case 1 -> c;
         case 2 -> X;
         case 3 -> this.f(var7);
         default -> C;
      };
   }

   private HomeISO885913.z f(long param1) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:38 from source 28_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: invokestatic java/time/LocalTime.now ()Ljava/time/LocalTime;
      // 004: astore 4
      // 006: aload 4
      // 008: invokevirtual java/time/LocalTime.getHour ()I
      // 00b: i2f
      // 00c: aload 4
      // 00e: invokevirtual java/time/LocalTime.getMinute ()I
      // 011: i2f
      // 012: ldc 60.0
      // 014: fdiv
      // 015: fadd
      // 016: aload 4
      // 018: invokevirtual java/time/LocalTime.getSecond ()I
      // 01b: i2f
      // 01c: ldc 3600.0
      // 01e: fdiv
      // 01f: fadd
      // 020: fstore 5
      // 022: sipush 26106
      // 025: ldc2_w 2675140431407217803
      // 028: lload 1
      // 029: lxor
      // 02a: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 02d: newarray 6
      // 02f: dup
      // 030: bipush 0
      // 031: fconst_0
      // 032: fastore
      // 033: dup
      // 034: bipush 1
      // 035: ldc 5.4
      // 037: fastore
      // 038: dup
      // 039: bipush 2
      // 03a: ldc 6.6
      // 03c: fastore
      // 03d: dup
      // 03e: bipush 3
      // 03f: ldc 8.6
      // 041: fastore
      // 042: dup
      // 043: bipush 4
      // 044: ldc 17.6
      // 046: fastore
      // 047: dup
      // 048: bipush 5
      // 049: ldc 19.4
      // 04b: fastore
      // 04c: dup
      // 04d: sipush 11790
      // 050: ldc2_w 5444511229733025662
      // 053: lload 1
      // 054: lxor
      // 055: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 058: ldc 20.7
      // 05a: fastore
      // 05b: dup
      // 05c: sipush 9983
      // 05f: ldc2_w 6726989720400117645
      // 062: lload 1
      // 063: lxor
      // 064: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 067: ldc 24.0
      // 069: fastore
      // 06a: astore 6
      // 06c: sipush 1097
      // 06f: ldc2_w 7975619272312790330
      // 072: lload 1
      // 073: lxor
      // 074: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 077: anewarray 7
      // 07a: dup
      // 07b: bipush 0
      // 07c: getstatic dev/purxiy/features/home/t.X Ldev/purxiy/features/home/t$z;
      // 07f: aastore
      // 080: dup
      // 081: bipush 1
      // 082: getstatic dev/purxiy/features/home/t.X Ldev/purxiy/features/home/t$z;
      // 085: aastore
      // 086: dup
      // 087: bipush 2
      // 088: getstatic dev/purxiy/features/home/t.f Ldev/purxiy/features/home/t$z;
      // 08b: aastore
      // 08c: dup
      // 08d: bipush 3
      // 08e: getstatic dev/purxiy/features/home/t.C Ldev/purxiy/features/home/t$z;
      // 091: aastore
      // 092: dup
      // 093: bipush 4
      // 094: getstatic dev/purxiy/features/home/t.C Ldev/purxiy/features/home/t$z;
      // 097: aastore
      // 098: dup
      // 099: bipush 5
      // 09a: getstatic dev/purxiy/features/home/t.c Ldev/purxiy/features/home/t$z;
      // 09d: aastore
      // 09e: dup
      // 09f: sipush 16468
      // 0a2: ldc2_w 6259824745081133359
      // 0a5: lload 1
      // 0a6: lxor
      // 0a7: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 0aa: getstatic dev/purxiy/features/home/t.X Ldev/purxiy/features/home/t$z;
      // 0ad: aastore
      // 0ae: dup
      // 0af: sipush 20983
      // 0b2: ldc2_w 8269598060504533122
      // 0b5: lload 1
      // 0b6: lxor
      // 0b7: invokestatic dev/purxiy/features/home/t.a (IJ)I
      // 0ba: getstatic dev/purxiy/features/home/t.X Ldev/purxiy/features/home/t$z;
      // 0bd: aastore
      // 0be: astore 7
      // 0c0: bipush 0
      // 0c1: istore 8
      // 0c3: istore 3
      // 0c4: iload 8
      // 0c6: aload 6
      // 0c8: arraylength
      // 0c9: bipush 1
      // 0ca: isub
      // 0cb: if_icmpge 14c
      // 0ce: fload 5
      // 0d0: aload 6
      // 0d2: iload 8
      // 0d4: iload 3
      // 0d5: ifne 0ef
      // 0d8: faload
      // 0d9: fcmpl
      // 0da: lload 1
      // 0db: lconst_1
      // 0dc: lcmp
      // 0dd: ifle 149
      // 0e0: iflt 145
      // 0e3: fload 5
      // 0e5: iload 3
      // 0e6: ifne 115
      // 0e9: aload 6
      // 0eb: iload 8
      // 0ed: bipush 1
      // 0ee: iadd
      // 0ef: faload
      // 0f0: fcmpg
      // 0f1: lload 1
      // 0f2: lconst_1
      // 0f3: lcmp
      // 0f4: iflt 149
      // 0f7: ifgt 145
      // 0fa: fload 5
      // 0fc: aload 6
      // 0fe: iload 8
      // 100: faload
      // 101: fsub
      // 102: ldc 0.001
      // 104: aload 6
      // 106: iload 8
      // 108: bipush 1
      // 109: iadd
      // 10a: faload
      // 10b: aload 6
      // 10d: iload 8
      // 10f: faload
      // 110: fsub
      // 111: invokestatic java/lang/Math.max (FF)F
      // 114: fdiv
      // 115: fstore 9
      // 117: lload 1
      // 118: lconst_1
      // 119: lcmp
      // 11a: iflt 148
      // 11d: iload 3
      // 11e: fload 9
      // 120: fload 9
      // 122: fmul
      // 123: ldc 3.0
      // 125: fconst_2
      // 126: fload 9
      // 128: fmul
      // 129: fsub
      // 12a: fmul
      // 12b: fstore 9
      // 12d: aload 0
      // 12e: getfield dev/purxiy/features/home/t.Y Ldev/purxiy/features/home/t$z;
      // 131: aload 7
      // 133: iload 8
      // 135: aaload
      // 136: aload 7
      // 138: iload 8
      // 13a: bipush 1
      // 13b: iadd
      // 13c: aaload
      // 13d: fload 9
      // 13f: invokevirtual dev/purxiy/features/home/t$z.set (Ldev/purxiy/features/home/t$z;Ldev/purxiy/features/home/t$z;F)V
      // 142: ifeq 14c
      // 145: iinc 8 1
      // 148: iload 3
      // 149: ifeq 0c4
      // 14c: lload 1
      // 14d: lconst_0
      // 14e: lcmp
      // 14f: iflt 148
      // 152: aload 0
      // 153: getfield dev/purxiy/features/home/t.Y Ldev/purxiy/features/home/t$z;
      // 156: areturn
      return this.Y;
   }

   private static HomeISO885913.z O(
      int var0,
      int var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      float var10,
      float var11,
      long var12,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18
   ) {
      long var19 = var12 ^ 67576253162833L;
      HomeISO885913.z var21 = new HomeISO885913.z();
      g(var21.e, var0, var19);
      g(var21.Q, var1, var19);
      g(var21.m, var2, var19);
      g(var21.Y, var3, var19);
      var21.Z = var4;
      var21.L[0] = var5;
      var21.L[1] = var6;
      var21.L[2] = var7;
      var21.V[0] = var8;
      var21.V[1] = var8;
      var21.V[2] = var8 * 1.5F;
      g(var21.A, var9, var19);
      var21.w = var10;
      var21.y = var11;
      var21.n = var14;
      var21.r = var15;
      var21.v = var16;
      var21.i = var17;
      var21.d = var18;
      var21.S = var18 > 0.5F ? 30.0F : 40.0F;
      var21.k = 64.0F;
      return var21;
   }

   private static void g(float[] var0, int var1, long var2) {
      short var10003 = 12669;
      long var10004 = 7766334668362298287L ^ var2;
      int var10002 = var1 >> 16;
      var10003 = 25549;
      var10004 = 5346186032349274397L ^ var2;
      var0[0] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 1097;
      var10004 = 7975626408967243420L ^ var2;
      var10002 = var1 >> 8;
      var10003 = 3604;
      var10004 = 7094263480940661957L ^ var2;
      var0[1] = (float)(var10002 & 0xFF) / 255.0F;
      var10003 = 3604;
      var10004 = 7094263480940661957L ^ var2;
      var0[2] = (float)(var1 & 0xFF) / 255.0F;
   }

   static void mix(float[] var0, float[] var1, float[] var2, float var3) {
      for (int var4 = 0; var4 < var0.length; var4++) {
         var0[var4] = var1[var4] + (var2[var4] - var1[var4]) * var3;
      }
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float k(float var0, float var1, float var2) {
      float var3 = ((var1 - var0) % 360.0F + 540.0F) % 360.0F - 180.0F;
      return var0 + var3 * var2;
   }

   static float[] direction(float var0, float var1) {
      double var2 = Math.toRadians((double)var0);
      double var4 = Math.toRadians((double)var1);
      return new float[]{(float)(Math.cos(var2) * Math.sin(var4)), (float)Math.sin(var2), (float)(Math.cos(var2) * Math.cos(var4))};
   }
   static {
      long var13 = 32315939731534L;
      long var15 = var13 ^ 28259425917172L;
      String[] var11 = new String[5];
      int var9 = 0;
      String var8 = "%9Þ¸õ¿\u0085\u0005í©±j²\u0003\u0085\u008fé";
      int var10 = "%9Þ¸õ¿\u0085\u0005í©±j²\u0003\u0085\u008fé".length();
      char var7 = 7;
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
                     case 0 -> 119;
                     case 1 -> 2;
                     case 2 -> 2;
                     case 3 -> 51;
                     case 4 -> 59;
                     case 5 -> 3;
                     default -> 127;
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
                     b = var11;
                     d = new String[5];
                     long[] var4 = new long[9];
                     int var1 = 0;
                     String var2 = "CC\u001c\u0013,,;1ÍZÛ®íý\u0099\u0089\tª,¦\u001b\u0095Z\u0080æÚòPf\u0006\u0011{-èP[ÿå1\u009f/.ÀÐzÎÜGF÷þ?¶{n\u0086";
                     int var3 = "CC\u001c\u0013,,;1ÍZÛ®íý\u0099\u0089\tª,¦\u001b\u0095Z\u0080æÚòPf\u0006\u0011{-èP[ÿå1\u009f/.ÀÐzÎÜGF÷þ?¶{n\u0086".length();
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
                                    g = new Integer[9];
                                    f = O(
                                       8365800,
                                       16044470,
                                       15390150,
                                       16756872,
                                       0.6F,
                                       1.0F,
                                       0.87F,
                                       0.76F,
                                       0.05F,
                                       16772578,
                                       0.6F,
                                       9.0F,
                                       var15,
                                       98.0F,
                                       -30.0F,
                                       278.0F,
                                       0.05F,
                                       0.0F
                                    );
                                    C = O(
                                       7249663,
                                       12572415,
                                       12900863,
                                       16777215,
                                       0.0F,
                                       1.0F,
                                       0.985F,
                                       0.95F,
                                       0.0F,
                                       16777215,
                                       0.62F,
                                       56.0F,
                                       var15,
                                       150.0F,
                                       -40.0F,
                                       330.0F,
                                       0.0F,
                                       0.0F
                                    );
                                    c = O(
                                       4872114,
                                       15506865,
                                       13540023,
                                       16751194,
                                       0.9F,
                                       1.0F,
                                       0.74F,
                                       0.6F,
                                       0.08F,
                                       16762048,
                                       0.62F,
                                       3.0F,
                                       var15,
                                       262.0F,
                                       -20.0F,
                                       82.0F,
                                       0.18F,
                                       0.15F
                                    );
                                    X = O(
                                       395803,
                                       1712454,
                                       1317431,
                                       0,
                                       0.0F,
                                       0.3F,
                                       0.35F,
                                       0.55F,
                                       0.05F,
                                       5397632,
                                       0.5F,
                                       -35.0F,
                                       var15,
                                       82.0F,
                                       44.0F,
                                       205.0F,
                                       1.0F,
                                       1.0F
                                    );
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "¢\u008b[#Ñ\u0012\u008e\u001a\u0012|\u0006Ü\u0017\u0018\u007f*";
                                 var3 = "¢\u008b[#Ñ\u0012\u008e\u001a\u0012|\u0006Ü\u0017\u0018\u007f*".length();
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

                  var8 = "HÐ²Áë4\tò\u0091Ëäol¸\rÛ";
                  var10 = "HÐ²Áë4\tò\u0091Ëäol¸\rÛ".length();
                  var7 = 6;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -15796) & 65535;
      if (d[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 231;
            case 1 -> 139;
            case 2 -> 212;
            case 3 -> 69;
            case 4 -> 60;
            case 5 -> 178;
            case 6 -> 47;
            case 7 -> 14;
            case 8 -> 163;
            case 9 -> 153;
            case 10 -> 147;
            case 11 -> 21;
            case 12 -> 246;
            case 13 -> 211;
            case 14 -> 241;
            case 15 -> 116;
            case 16 -> 175;
            case 17 -> 201;
            case 18 -> 87;
            case 19 -> 110;
            case 20 -> 113;
            case 21 -> 124;
            case 22 -> 234;
            case 23 -> 133;
            case 24 -> 170;
            case 25 -> 83;
            case 26 -> 208;
            case 27 -> 146;
            case 28 -> 3;
            case 29 -> 203;
            case 30 -> 240;
            case 31 -> 255;
            case 32 -> 128;
            case 33 -> 94;
            case 34 -> 160;
            case 35 -> 209;
            case 36 -> 251;
            case 37 -> 56;
            case 38 -> 181;
            case 39 -> 168;
            case 40 -> 22;
            case 41 -> 64;
            case 42 -> 190;
            case 43 -> 143;
            case 44 -> 213;
            case 45 -> 57;
            case 46 -> 74;
            case 47 -> 19;
            case 48 -> 125;
            case 49 -> 54;
            case 50 -> 2;
            case 51 -> 174;
            case 52 -> 226;
            case 53 -> 196;
            case 54 -> 52;
            case 55 -> 80;
            case 56 -> 222;
            case 57 -> 132;
            case 58 -> 158;
            case 59 -> 183;
            case 60 -> 236;
            case 61 -> 216;
            case 62 -> 30;
            case 63 -> 253;
            case 64 -> 36;
            case 65 -> 45;
            case 66 -> 106;
            case 67 -> 49;
            case 68 -> 192;
            case 69 -> 219;
            case 70 -> 233;
            case 71 -> 199;
            case 72 -> 59;
            case 73 -> 53;
            case 74 -> 72;
            case 75 -> 166;
            case 76 -> 79;
            case 77 -> 9;
            case 78 -> 249;
            case 79 -> 90;
            case 80 -> 51;
            case 81 -> 86;
            case 82 -> 1;
            case 83 -> 247;
            case 84 -> 108;
            case 85 -> 48;
            case 86 -> 50;
            case 87 -> 10;
            case 88 -> 186;
            case 89 -> 242;
            case 90 -> 220;
            case 91 -> 205;
            case 92 -> 134;
            case 93 -> 129;
            case 94 -> 179;
            case 95 -> 217;
            case 96 -> 31;
            case 97 -> 177;
            case 98 -> 105;
            case 99 -> 218;
            case 100 -> 40;
            case 101 -> 102;
            case 102 -> 67;
            case 103 -> 176;
            case 104 -> 225;
            case 105 -> 239;
            case 106 -> 104;
            case 107 -> 34;
            case 108 -> 84;
            case 109 -> 126;
            case 110 -> 122;
            case 111 -> 243;
            case 112 -> 184;
            case 113 -> 206;
            case 114 -> 76;
            case 115 -> 151;
            case 116 -> 127;
            case 117 -> 138;
            case 118 -> 227;
            case 119 -> 75;
            case 120 -> 103;
            case 121 -> 149;
            case 122 -> 161;
            case 123 -> 61;
            case 124 -> 229;
            case 125 -> 85;
            case 126 -> 197;
            case 127 -> 42;
            case 128 -> 172;
            case 129 -> 159;
            case 130 -> 204;
            case 131 -> 26;
            case 132 -> 93;
            case 133 -> 24;
            case 134 -> 185;
            case 135 -> 130;
            case 136 -> 195;
            case 137 -> 73;
            case 138 -> 0;
            case 139 -> 150;
            case 140 -> 81;
            case 141 -> 137;
            case 142 -> 98;
            case 143 -> 32;
            case 144 -> 200;
            case 145 -> 148;
            case 146 -> 28;
            case 147 -> 89;
            case 148 -> 155;
            case 149 -> 207;
            case 150 -> 145;
            case 151 -> 123;
            case 152 -> 65;
            case 153 -> 78;
            case 154 -> 142;
            case 155 -> 135;
            case 156 -> 115;
            case 157 -> 101;
            case 158 -> 221;
            case 159 -> 182;
            case 160 -> 44;
            case 161 -> 35;
            case 162 -> 20;
            case 163 -> 18;
            case 164 -> 154;
            case 165 -> 245;
            case 166 -> 13;
            case 167 -> 223;
            case 168 -> 165;
            case 169 -> 38;
            case 170 -> 228;
            case 171 -> 167;
            case 172 -> 70;
            case 173 -> 136;
            case 174 -> 120;
            case 175 -> 238;
            case 176 -> 164;
            case 177 -> 169;
            case 178 -> 11;
            case 179 -> 62;
            case 180 -> 71;
            case 181 -> 215;
            case 182 -> 107;
            case 183 -> 156;
            case 184 -> 114;
            case 185 -> 173;
            case 186 -> 55;
            case 187 -> 15;
            case 188 -> 25;
            case 189 -> 131;
            case 190 -> 224;
            case 191 -> 112;
            case 192 -> 41;
            case 193 -> 17;
            case 194 -> 121;
            case 195 -> 111;
            case 196 -> 141;
            case 197 -> 77;
            case 198 -> 252;
            case 199 -> 254;
            case 200 -> 109;
            case 201 -> 180;
            case 202 -> 95;
            case 203 -> 8;
            case 204 -> 6;
            case 205 -> 100;
            case 206 -> 193;
            case 207 -> 230;
            case 208 -> 188;
            case 209 -> 157;
            case 210 -> 187;
            case 211 -> 7;
            case 212 -> 244;
            case 213 -> 250;
            case 214 -> 198;
            case 215 -> 140;
            case 216 -> 97;
            case 217 -> 33;
            case 218 -> 144;
            case 219 -> 29;
            case 220 -> 189;
            case 221 -> 68;
            case 222 -> 92;
            case 223 -> 27;
            case 224 -> 99;
            case 225 -> 12;
            case 226 -> 88;
            case 227 -> 37;
            case 228 -> 194;
            case 229 -> 214;
            case 230 -> 232;
            case 231 -> 152;
            case 232 -> 46;
            case 233 -> 162;
            case 234 -> 82;
            case 235 -> 5;
            case 236 -> 248;
            case 237 -> 235;
            case 238 -> 39;
            case 239 -> 23;
            case 240 -> 210;
            case 241 -> 4;
            case 242 -> 202;
            case 243 -> 237;
            case 244 -> 96;
            case 245 -> 16;
            case 246 -> 63;
            case 247 -> 118;
            case 248 -> 191;
            case 249 -> 66;
            case 250 -> 91;
            case 251 -> 58;
            case 252 -> 119;
            case 253 -> 171;
            case 254 -> 117;
            default -> 43;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1854;
      if (g[var3] == null) {
         g[var3] = (int)(e[var3] ^ var1);
      }

      return g[var3];
   }

   static final class z {
      float[] e = new float[3];
      float[] Q = new float[3];
      float[] m = new float[3];
      float[] Y = new float[3];
      float Z;
      float[] L = new float[3];
      float[] V = new float[3];
      float[] A = new float[3];
      float w;
      float y;
      float n;
      float r;
      float v;
      float i;
      float d;
      float S;
      float k;

      HomeISO885913.z copy() {
         HomeISO885913.z var1 = new HomeISO885913.z();
         var1.set(this, this, 0.0F);
         return var1;
      }

      void set(HomeISO885913.z var1, HomeISO885913.z var2, float var3) {
         dev.purxiy.features.home.HomeISO885913.mix(this.e, var1.e, var2.e, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.Q, var1.Q, var2.Q, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.m, var1.m, var2.m, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.Y, var1.Y, var2.Y, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.L, var1.L, var2.L, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.V, var1.V, var2.V, var3);
         dev.purxiy.features.home.HomeISO885913.mix(this.A, var1.A, var2.A, var3);
         this.Z = dev.purxiy.features.home.HomeISO885913.lerp(var1.Z, var2.Z, var3);
         this.w = dev.purxiy.features.home.HomeISO885913.lerp(var1.w, var2.w, var3);
         this.y = dev.purxiy.features.home.HomeISO885913.lerp(var1.y, var2.y, var3);
         this.n = dev.purxiy.features.home.HomeISO885913.k(var1.n, var2.n, var3);
         this.r = dev.purxiy.features.home.HomeISO885913.lerp(var1.r, var2.r, var3);
         this.v = dev.purxiy.features.home.HomeISO885913.k(var1.v, var2.v, var3);
         this.i = dev.purxiy.features.home.HomeISO885913.lerp(var1.i, var2.i, var3);
         this.d = dev.purxiy.features.home.HomeISO885913.lerp(var1.d, var2.d, var3);
         this.S = dev.purxiy.features.home.HomeISO885913.lerp(var1.S, var2.S, var3);
         this.k = dev.purxiy.features.home.HomeISO885913.lerp(var1.k, var2.k, var3);
      }
   }
}
