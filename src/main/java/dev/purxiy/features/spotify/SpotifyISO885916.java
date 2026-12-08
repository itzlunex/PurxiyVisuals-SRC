package dev.purxiy.features.spotify;

public record SpotifyISO885916(String u, long Z, String w, String K, String S, long T, long e, long X, SpotifyISO885916.g s, int J, SpotifyISO885916.d t, int D) {
   public static final int V = 1;
   public static final int H;
   public static final int O;
   public static final int y;
   public static final int M;
   public static final int z;
   public static final int k;
   public static final int r;

   public boolean playing() {
      return this.s == SpotifyISO885916.g.t;
   }

   public boolean can(int var1) {
      return (this.D & var1) != 0;
   }

   public long positionAt(long var1) {
      long var3 = this.e;
      if (this.playing()) {
         var3 += (var1 - this.X) / 1000000L;
      }

      return this.T > 0L ? Math.max(0L, Math.min(this.T, var3)) : Math.max(0L, var3);
   }

   public boolean sameTrack(SpotifyISO885916 var1) {
      return var1 != null && this.Z == var1.Z;
   }

   public String app() {
      return this.u;
   }

   public long track() {
      return this.Z;
   }

   public String title() {
      return this.w;
   }

   public String artist() {
      return this.K;
   }

   public String album() {
      return this.S;
   }

   public long durationMs() {
      return this.T;
   }

   public long positionMs() {
      return this.e;
   }

   public long anchorNanos() {
      return this.X;
   }

   public SpotifyISO885916.g status() {
      return this.s;
   }

   public int shuffle() {
      return this.J;
   }

   public SpotifyISO885916.d repeat() {
      return this.t;
   }

   public int controls() {
      return this.D;
   }

   static {
      long var1 = 16225515642022L;
      long[] var0 = new long[7];
      int var4 = 0;
      String var5 = "bZ¢\u0016Ì\u0018\u009c¢\u0095þ&ÖÌ\u0018\u009cæi<62Ì\u0018\u009c¤ s\u007f©Ì\u0018\u009c&ßja³Ì\u0018\u009c®";
      int var6 = "bZ¢\u0016Ì\u0018\u009c¢\u0095þ&ÖÌ\u0018\u009cæi<62Ì\u0018\u009c¤ s\u007f©Ì\u0018\u009c&ßja³Ì\u0018\u009c®".length();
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
                     H = 0;
                     k = 1;
                     r = 2;
                     O = 3;
                     y = 4;
                     M = 5;
                     z = 6;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var3 < var6) {
                     continue label20;
                  }

                  var5 = "Åó6rÌ\u0018\u009c\u0086#¯ËèÌ\u0018\u009c¶";
                  var6 = "Åó6rÌ\u0018\u009c\u0086#¯ËèÌ\u0018\u009c¶".length();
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

   public static enum d {
      n(),
      r(),
      H(),
      D;

      static SpotifyISO885916.d of(int var0) {
         return switch (var0) {
            case 0 -> n;
            case 1 -> r;
            case 2 -> H;
            default -> D;
         };
      }

      int winrt() {
         return switch (this) {
            case r -> 1;
            case H -> 2;
            default -> 0;
         };
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "!\"\u000fe\u000599\u001dr\n";
         int var5 = "!\"\u000fe\u000599\u001dr\n".length();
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
                  int _vf_len_1 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 109;
                        case 1 -> 107;
                        case 2 -> 92;
                        case 3 -> 49;
                        case 4 -> 65;
                        case 5 -> 43;
                        default -> 101;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var30 = var22;
                     } else {
                        if (_vf_len_1 <= var6) {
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

                     var3 = "8%\u0017\u007f\u000e|+\u0003\"-\u001a";
                     var5 = "8%\u0017\u007f\u000e|+\u0003\"-\u001a".length();
                     var2 = 7;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static enum g {
      V(),
      Y(),
      L(),
      g(),
      t(),
      z;

      private static final long a;

      static SpotifyISO885916.g of(int var0) {
         SpotifyISO885916.g[] var1 = values();
         return var0 >= 0 && var0 < var1.length ? var1[var0] : V;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 96744290033186L;
         String[] var0 = new String[6];
         int var4 = 0;
         String var3 = "hmOaQ\u0011\u0007h`[k]\u001b\u0015\u0006{`UaQ\u0011\b{d[|S\u001c\u001c\u007f";
         int var5 = "hmOaQ\u0011\u0007h`[k]\u001b\u0015\u0006{`UaQ\u0011\b{d[|S\u001c\u001c\u007f".length();
         char var2 = 6;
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
                  int _vf_len_2 = var10003;
                  char[] var34;
                  int var10004;
                  if (var10003 <= 1) {
                     var34 = var15;
                     var10004 = var6;
                  } else {
                     var25 = var15;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var34 = var15;
                     var10004 = var6;
                  }

                  while (true) {
                     var34[var10004] = (char)(var34[var10004] ^ switch (var6 % 7) {
                        case 0 -> 56;
                        case 1 -> 44;
                        case 2 -> 26;
                        case 3 -> 50;
                        case 4 -> 20;
                        case 5 -> 85;
                        default -> 82;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var34 = var25;
                     } else {
                        if (_vf_len_2 <= var6) {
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
                        long var31 = 3949054675991043620L ^ var7;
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

                     var3 = "w|_|Q\u0011\u0007kxUbD\u0010\u0016";
                     var5 = "w|_|Q\u0011\u0007kxUbD\u0010\u0016".length();
                     var2 = 6;
                     var12 = -1;
               }

               var10000 = var3.substring(++var12, var12 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
