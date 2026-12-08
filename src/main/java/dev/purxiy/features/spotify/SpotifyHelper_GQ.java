package dev.purxiy.features.spotify;

import java.util.List;

public final class SpotifyHelper_GQ {
   public static final SpotifyHelper_GQ f = new SpotifyHelper_GQ(SpotifyHelper_GQ.k.H, List.of(), "");
   public static final SpotifyHelper_GQ Q = new SpotifyHelper_GQ(SpotifyHelper_GQ.k.I, List.of(), "");
   private final SpotifyHelper_GQ.k g;
   private final List<SpotifyHelper_GQ.m> M;
   private final String S;
   float X = -1.0F;
   public static boolean y;

   public SpotifyHelper_GQ(SpotifyHelper_GQ.k var1, List<SpotifyHelper_GQ.m> var2, String var3) {
      this.g = var1;
      this.M = List.copyOf(var2);
      this.S = var3;
   }

   public static SpotifyHelper_GQ unsynced(String var0) {
      return new SpotifyHelper_GQ(SpotifyHelper_GQ.k.g, List.of(), var0);
   }

   public SpotifyHelper_GQ.k kind() {
      return this.g;
   }

   public boolean synced() {
      return this.g == SpotifyHelper_GQ.k.k && !this.M.isEmpty();
   }

   public boolean wordTimed() {
      boolean var4 = false;
      int var1 = 0;
      int var2 = 0;

      for (SpotifyHelper_GQ.m _f_var4 : this.M) {
         if (!_f_var4.isBreak()) {
            var1++;
            var2 += _f_var4.wordTimed() ? 1 : 0;
         }
      }

      return var1 > 0 && var2 * 2 >= var1;
   }

   public List<SpotifyHelper_GQ.m> lines() {
      return this.M;
   }

   public String plain() {
      return this.S;
   }

   public int indexAt(long var1) {
      int var3 = 0;
      int var4 = this.M.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (this.M.get(var6).startMs() <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5;
   }

   public long nextStart(int var1, long var2) {
      return var1 + 1 < this.M.size() ? this.M.get(var1 + 1).startMs() : var2;
   }

   public static enum k {
      k(),
      g(),
      I(),
      H;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "a|\ra\u0006|j\rg^-";
         int var5 = "a|\ra\u0006|j\rg^-".length();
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
                        case 0 -> 47;
                        case 1 -> 51;
                        case 2 -> 67;
                        case 3 -> 36;
                        case 4 -> 27;
                        case 5 -> 105;
                        default -> 14;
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

                     var3 = "z}\u0010}U*Kk\ff}\u0010pI<Cj}\u0017eW";
                     var5 = "z}\u0010}U*Kk\ff}\u0010pI<Cj}\u0017eW".length();
                     var2 = '\b';
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static record m(long k, String q, List<SpotifyHelper_GQ.x> p, long Y) {
      public m(long var1, String var3, List<SpotifyHelper_GQ.x> var4) {
         this(var1, var3, var4, -1L);
      }

      public boolean isBreak() {
         return this.q.isBlank();
      }

      public boolean wordTimed() {
         return !this.p.isEmpty();
      }

      public boolean hasEnd() {
         return this.Y > this.k;
      }

      public long startMs() {
         return this.k;
      }

      public String text() {
         return this.q;
      }

      public List<SpotifyHelper_GQ.x> words() {
         return this.p;
      }

      public long endMs() {
         return this.Y;
      }
   }

   public static record x(long w, String E, long r) {
      public x(long var1, String var3) {
         this(var1, var3, -1L);
      }

      public boolean hasEnd() {
         return this.r > this.w;
      }

      public long startMs() {
         return this.w;
      }

      public String text() {
         return this.E;
      }

      public long endMs() {
         return this.r;
      }
   }
}
