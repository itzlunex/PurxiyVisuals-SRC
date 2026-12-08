package dev.purxiy.features.mount;

public record MountISO885916(String b, long k, String B, String N, String l, long H, long e, long X, MountISO885916.n a, int s, MountISO885916.Inner_q O, int z) {
   public static final int r = 1;
   public static final int t;
   public static final int J;
   public static final int R;
   public static final int K;
   public static final int q;
   public static final int w;
   public static final int Z;

   public boolean playing() {
      return this.a == MountISO885916.n.w;
   }

   public boolean can(int var1) {
      return (this.z & var1) != 0;
   }

   public long positionAt(long var1) {
      long var3 = this.e;
      if (this.playing()) {
         var3 += (var1 - this.X) / 1000000L;
      }

      return this.H > 0L ? Math.max(0L, Math.min(this.H, var3)) : Math.max(0L, var3);
   }

   public boolean sameTrack(MountISO885916 var1) {
      return var1 != null && this.k == var1.k;
   }

   public String app() {
      return this.b;
   }

   public long track() {
      return this.k;
   }

   public String title() {
      return this.B;
   }

   public String artist() {
      return this.N;
   }

   public String album() {
      return this.l;
   }

   public long durationMs() {
      return this.H;
   }

   public long positionMs() {
      return this.e;
   }

   public long anchorNanos() {
      return this.X;
   }

   public MountISO885916.n status() {
      return this.a;
   }

   public int shuffle() {
      return this.s;
   }

   public MountISO885916.Inner_q repeat() {
      return this.O;
   }

   public int controls() {
      return this.z;
   }

   static {
      long var1 = 13933665874849L;
      long[] var0 = new long[7];
      int var4 = 0;
      String var5 = "e<\u0002x/4s©NûÒa/4sá®\u009bd\u0082/4s£µ¡Òë/4s\u0081Y=*o/4s±";
      int var6 = "e<\u0002x/4s©NûÒa/4sá®\u009bd\u0082/4s£µ¡Òë/4s\u0081Y=*o/4s±".length();
      int var3 = 0;

      label20:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var0;
         var10001 = var4++;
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
            long var13 = var10002 ^ var1;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var3 >= var6) {
                     q = 0;
                     J = 0;
                     K = 1;
                     R = 2;
                     w = 3;
                     t = 4;
                     Z = 5;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var3 < var6) {
                     continue label20;
                  }

                  var5 = "iÓ|Ô/4s!xV4'/4s¥";
                  var6 = "iÓ|Ô/4s!xV4'/4s¥".length();
                  var3 = 0;
            }

            int var10 = var3;
            var3 += 8;
            var7 = var5.substring(var10, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var0;
            var10001 = var4++;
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

   public static enum n {
      k(),
      q(),
      M(),
      c(),
      w(),
      T;

      private static final long a;

      static MountISO885916.n of(int var0) {
         MountISO885916.n[] var1 = values();
         return var0 >= 0 && var0 < var1.length ? var1[var0] : k;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 16543782764139L;
         String[] var0 = new String[6];
         int var4 = 0;
         String var3 = "}\u001c*Em)J\bm\u0000$[z%@i\u0006a\u0018 [x(\u0006~\t0Fx(";
         int var5 = "}\u001c*Em)J\bm\u0000$[z%@i\u0006a\u0018 [x(\u0006~\t0Fx(".length();
         char var2 = 7;
         int var12 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var12, var12 + var2);
            int var10001 = -1;

            while (true) {
               char[] var25;
               label48: {
                  char[] var15 = var10000.toCharArray();
                  int var10003 = var15.length;
                  int var6 = 0;
                  var25 = var15;
                  int _vf_len_1 = var10003;
                  char[] var34;
                  int var10004;
                  if (var10003 <= 1) {
                     var34 = var15;
                     var10004 = var6;
                  } else {
                     var25 = var15;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var34 = var15;
                     var10004 = var6;
                  }

                  while (true) {
                     var34[var10004] = (char)(var34[var10004] ^ switch (var6 % 7) {
                        case 0 -> 46;
                        case 1 -> 72;
                        case 2 -> 101;
                        case 3 -> 21;
                        case 4 -> 61;
                        case 5 -> 108;
                        default -> 14;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var34 = var25;
                     } else {
                        if (_vf_len_1 <= var6) {
                           break;
                        }

                        var34 = var25;
                        var10004 = var6;
                     }
                  }
               }

               String var41 = new String(var25).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var41;
                     if ((var12 += var2) >= var5) {
                        long var31 = -8291195779925967251L ^ var7;
                        byte var22 = -1;
                        a = var31;






                        break _vf_static;
                     }

                     var2 = var3.charAt(var12);
                     break;
                  default:
                     var0[var4++] = var41;
                     if ((var12 += var2) < var5) {
                        var2 = var3.charAt(var12);
                        continue label53;
                     }

                     var3 = "~\u0004$Lt\"I\u0006m\u0004*Fx(";
                     var5 = "~\u0004$Lt\"I\u0006m\u0004*Fx(".length();
                     var2 = 7;
                     var12 = -1;
               }

               var10000 = var3.substring(++var12, var12 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static enum Inner_q {
      C,
      W,
      Q,
      w;

      static MountISO885916.Inner_q of(int var0) {
         return switch (var0) {
            case 0 -> C;
            case 1 -> W;
            case 2 -> Q;
            default -> w;
         };
      }

      int winrt() {
         return switch (this) {
            case W -> 1;
            case Q -> 2;
            default -> 0;
         };
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "$_h;d\u0004<Dz,";
         int var5 = "$_h;d\u0004<Dz,".length();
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
                        case 0 -> 112;
                        case 1 -> 13;
                        case 2 -> 41;
                        case 3 -> 120;
                        case 4 -> 47;
                        case 5 -> 111;
                        default -> 79;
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

                     var3 = "?Ko\u0007%Cb6`8\u0001";
                     var5 = "?Ko\u0007%Cb6`8\u0001".length();
                     var2 = 3;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
