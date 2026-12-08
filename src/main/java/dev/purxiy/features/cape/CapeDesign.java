package dev.purxiy.features.cape;

public enum CapeDesign {
   B("Purxiy", "Signature", "The mark on deep violet, the light catching its glasses", -4222985),
   U("Midnight", "Minimal", "Black satin, the mark drawn in one line of light", -5665803),
   d("Pearl", "Minimal", "Pearl white with colour flowing through, the mark in violet", -2504449),
   W("Nebula", "Cosmos", "A violet nebula drifting slowly between the stars", -5210894),
   O("Aurora", "Cosmos", "Northern lights over a snowy spruce forest", -9443147),
   G("Eclipse", "Cosmos", "A black sun in a slowly turning corona", -1845505),
   z("Amethyst", "Minecraft", "Crystals from a geode, glittering as they catch the light", -4616961),
   N("The End", "Minecraft", "The End portal's starfield, drifting in layers", -8396608),
   V;

   public final String E;
   public final String g;
   public final String L;
   public final int o;
   private static final long[] a;
   private static final Integer[] b;

   private CapeDesign() {
      this("", "", "", 0);
   }

   private CapeDesign(String var3, String var4, String var5, int var6) {
      this.E = var3;
      this.g = var4;
      this.L = var5;
      this.o = var6;
   }

   public static String[] labels() {
      CapeDesign[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].E;
      }

      return var1;
   }

   public static CapeDesign byLabel(String var0) {
      for (CapeDesign var4 : values()) {
         if (var4.E.equals(var0)) {
            return var4;
         }
      }

      return B;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 6415053015242L;
      String[] var6 = new String[34];
      int var10 = 0;
      String var9 = "6w\bY\u0007f\u001d#.#R(-\nQ*WJ\"\u007f;^\"PIm~;^<\u0011S(a+\u0013n\u0013H$k;V \u0010\u001a$coS/\u000e_?~\u00072Y!d?L+\u00066o\u001fB\u001d~94H4~;^\"\u0004\u001a+\u007f Rn\u0016\u001a*h [+[\u001a*a&K:\u0012H$c(\u001f/\u0004\u001a9e*Fn\u0014[9n'\u001f:\u001f_ma&X&\u0003\u00072y\u0001D\u001fl\u000b\u00064r\b_\u001df\u00064R(\u007f=F\u0007#R(-\nQ*;'_,\u007f#\u001f9\u001fS9hoH'\u0003Rmn S!\u0002Hmk#P9\u001eT*-;W<\u0018O*ec\u001f:\u001f_m`.M%WS#-9V!\u001b_9\b:s\tC\u0006x\u0006#\u0007:S#d\"^\"\u00069\u007f\u000fX\u0003~16\u001a;d S+\u0003\u001a#h-J\"\u0016\u001a)\u007f&Y:\u001eT*-<S!\u0000V4--Z:\u0000_(coK&\u0012\u001a>y.M=\u0005'_,\u007f#\u00064U>` L\u00032t\t\b:S)c&X&\u0003*9U?y'Z<\u0019\u001a!d(W:\u0004\u001a\"{*Mn\u0016\u001a>c H7WI=\u007f:\\+W\\\"\u007f*L:\u00066O?b=^\u0006'o\u001fU\u0006f\u00064U>` L&6\u001a/a.\\%WI8coV W[m~#P9\u001bCmy:M \u001eT*-,P<\u0018T,\u0005'\u007f\f_\u0003\t:S#h,M/\u0011N\u0006'O?u&F\t$S*c.K;\u0005_7#R(-\"^<\u001c\u001a\"co[+\u0012Jm{&P\"\u0012Na-;W+WV$j'Kn\u0014[9n'V \u0010\u001a$y<\u001f)\u001b[>~*L\u0007:S#d\"^\"\u00069_/x#^\t:S#h,M/\u0011N05V,n$\u001f=\u0016N$cc\u001f:\u001f_m`.M%W^?l8Qn\u001eTmb!Zn\u001bS#hoP(WV$j'K";
      int var11 = "6w\bY\u0007f\u001d#.#R(-\nQ*WJ\"\u007f;^\"PIm~;^<\u0011S(a+\u0013n\u0013H$k;V \u0010\u001a$coS/\u000e_?~\u00072Y!d?L+\u00066o\u001fB\u001d~94H4~;^\"\u0004\u001a+\u007f Rn\u0016\u001a*h [+[\u001a*a&K:\u0012H$c(\u001f/\u0004\u001a9e*Fn\u0014[9n'\u001f:\u001f_ma&X&\u0003\u00072y\u0001D\u001fl\u000b\u00064r\b_\u001df\u00064R(\u007f=F\u0007#R(-\nQ*;'_,\u007f#\u001f9\u001fS9hoH'\u0003Rmn S!\u0002Hmk#P9\u001eT*-;W<\u0018O*ec\u001f:\u001f_m`.M%WS#-9V!\u001b_9\b:s\tC\u0006x\u0006#\u0007:S#d\"^\"\u00069\u007f\u000fX\u0003~16\u001a;d S+\u0003\u001a#h-J\"\u0016\u001a)\u007f&Y:\u001eT*-<S!\u0000V4--Z:\u0000_(coK&\u0012\u001a>y.M=\u0005'_,\u007f#\u00064U>` L\u00032t\t\b:S)c&X&\u0003*9U?y'Z<\u0019\u001a!d(W:\u0004\u001a\"{*Mn\u0016\u001a>c H7WI=\u007f:\\+W\\\"\u007f*L:\u00066O?b=^\u0006'o\u001fU\u0006f\u00064U>` L&6\u001a/a.\\%WI8coV W[m~#P9\u001bCmy:M \u001eT*-,P<\u0018T,\u0005'\u007f\f_\u0003\t:S#h,M/\u0011N\u0006'O?u&F\t$S*c.K;\u0005_7#R(-\"^<\u001c\u001a\"co[+\u0012Jm{&P\"\u0012Na-;W+WV$j'Kn\u0014[9n'V \u0010\u001a$y<\u001f)\u001b[>~*L\u0007:S#d\"^\"\u00069_/x#^\t:S#h,M/\u0011N05V,n$\u001f=\u0016N$cc\u001f:\u001f_m`.M%W^?l8Qn\u001eTmb!Zn\u001bS#hoP(WV$j'K"
         .length();
      char var8 = '\b';
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var9.substring(++var19, var19 + var8);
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
                     case 1 -> 58;
                     case 2 -> 77;
                     case 3 -> 13;
                     case 4 -> 79;
                     case 5 -> 63;
                     default -> 78;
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
                  var6[var10++] = var52;
                  if ((var19 += var8) >= var11) {
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "T\u009fj\u008d5xx\u001fïñÙ\u000bÊ\u0019ì\u000f";
                     int var3 = "T\u009fj\u008d5xx\u001fïñÙ\u000bÊ\u0019ì\u000f".length();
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
                                    a = var4;
                                    b = new Integer[4];









                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "o\fVéÂ0Í)Ã:\b\u0086B`Ú7";
                                 var3 = "o\fVéÂ0Í)Ã:\b\u0086B`Ú7".length();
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

                  var8 = var9.charAt(var19);
                  break;
               default:
                  var6[var10++] = var52;
                  if ((var19 += var8) < var11) {
                     var8 = var9.charAt(var19);
                     continue label70;
                  }

                  var9 = "6\u001a.e*M<\u000e\u001a/\u007f.Q-\u001f\u001a$co]\"\u0018U !oO+\u0003[!~o[<\u001e\\9d!Xn\u0013U:c\b6W(y'F=\u0003";
                  var11 = "6\u001a.e*M<\u000e\u001a/\u007f.Q-\u001f\u001a$co]\"\u0018U !oO+\u0003[!~o[<\u001e\\9d!Xn\u0013U:c\b6W(y'F=\u0003".length();
                  var8 = '.';
                  var19 = -1;
            }

            var10000 = var9.substring(++var19, var19 + var8);
            var10001 = 0;
         }
      }
   }

}
