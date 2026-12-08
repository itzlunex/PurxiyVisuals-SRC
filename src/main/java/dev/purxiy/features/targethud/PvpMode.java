package dev.purxiy.features.targethud;

import java.util.Locale;

public enum PvpMode {
   s("General", "General", "crosshair", "Armour, held item and who is ahead"),
   U("Crystal", "Crystal PvP", "gem", "Totem pops, totem in hand and armour wear"),
   X("Sword", "Sword", "sword", "Combo, hits traded and who is ahead"),
   Y("Axe", "Axe & shield", "axe", "Shield up, down or disabled, hits and armour"),
   D("Mace", "Mace", "hammer", "Height in the air, totem pops and wind charges"),
   l("UHC", "UHC", "apple", "Golden apples eaten, arrow hits and armour"),
   j("Pot", "Pot", "flask-conical", "Potions thrown, active effects and armour"),
   g("NethOP", "NethOP", "flask-round", "Potions, experience bottles and totem pops"),
   a("SMP", "SMP", "tent-tree", "Totem pops, ender pearls and golden apples"),
   P;

   public final String R;
   public final String S;
   public final String Z;
   public final String C;
   private final String z;
   private static final long[] b;
   private static final Integer[] c;

   private PvpMode() {
      this("", "", "", "");
   }

   private PvpMode(String var3, String var4, String var5, String var6) {
      this.R = var3;
      this.S = var4;
      this.Z = var5;
      this.C = var6;
      this.z = var3.toUpperCase(Locale.ROOT);
   }

   public String badge() {
      return this.z;
   }

   public static String[] labels() {
      PvpMode[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].R;
      }

      return var1;
   }

   public static PvpMode byLabel(String var0) {
      for (PvpMode var4 : values()) {
         if (var4.R.equals(var0)) {
            return var4;
         }
      }

      return s;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 139330486336072L;
      String[] var6 = new String[48];
      int var10 = 0;
      String var9 = "\u0019={b`P\u0015x'saq\u0002P,*{-tL]x8~b5KJx.~htF,\u000b'\u007fhyF\u0019-?:-qMN6oy\u007f5FP+.tapF\u0015x'\u007fyf\u0002X6+6lgOV-=\u0004\u0015\u000eUH\u0004\u0015.uh\u0003\u0019\u0017S\u0006\u0016\nBEZr\r>#w~~\u000fZ7!\u007fntN\u0007\u001f*xhgCU\u0004\u0015.uh#\u001b {oz\u000e\u00190&b~5VK9+si5CW<oaez\u0002P+owepC]\u000b>#w~~\u000fK7:xi\u0007\u001b=o~aCU\u0007\u001f\nXHGcu\u0003\u000b\u0002F\u0005\u000b\u001fSLG)\f bhx\u0002I7?e!5VV,*{-|L\u00190.xi5CW<ow\u007fxML*oahtP\u00059?fap\u0005\u000b8y\u007fq*\u001f zipL\u00199?fapQ\u0019=.bh{\u000e\u00199=dbb\u0002Q1;e-tL]x.d`zWK)\b bdzLJx;~\u007fzUWtownaKO=osksGZ,<6l{F\u00199={b`P\u00060.{`pP\u0003\r\u0007U\u000397s*\b bdzLJtosueGK1*xnp\u0002[7;bapQ\u00199!r-aMM=\"6}zRJ\r5 `h8WIu=\u007fj}V\u0005\u000b8y\u007fq\u0003\u000b\u0002F\u0005+8y\u007fq\u000b\u001b=o~aCUx\u001f`]\u0003\b b\t,*xy8VK=*\u0005\u000b\u0018Y_Q\u0003\b b\u0007\u001b\u001dO^Acu\u0006\u0016*beZr\u0003\b\u0000B\t;=y~fJX1=\u0003\u00197s\u0003?*{\u0005\u000b?slg\u0006\u0016*beZr*\f bhx\u0002I7?e!5GW<*d-eGX*#e-tL]x(yaqGWx.f}yGJ\u0007\u001f*xhgCU\f\u00197s-3\u0002J0&saq.\u0010*\u007fj}V\u00191!6y}G\u00199&d!5VV,*{-eMI+owcq\u0002N1!r-vJX*(s~\u0005\u000b?slg";
      int var11 = "\u0019={b`P\u0015x'saq\u0002P,*{-tL]x8~b5KJx.~htF,\u000b'\u007fhyF\u0019-?:-qMN6oy\u007f5FP+.tapF\u0015x'\u007fyf\u0002X6+6lgOV-=\u0004\u0015\u000eUH\u0004\u0015.uh\u0003\u0019\u0017S\u0006\u0016\nBEZr\r>#w~~\u000fZ7!\u007fntN\u0007\u001f*xhgCU\u0004\u0015.uh#\u001b {oz\u000e\u00190&b~5VK9+si5CW<oaez\u0002P+owepC]\u000b>#w~~\u000fK7:xi\u0007\u001b=o~aCU\u0007\u001f\nXHGcu\u0003\u000b\u0002F\u0005\u000b\u001fSLG)\f bhx\u0002I7?e!5VV,*{-|L\u00190.xi5CW<ow\u007fxML*oahtP\u00059?fap\u0005\u000b8y\u007fq*\u001f zipL\u00199?fapQ\u0019=.bh{\u000e\u00199=dbb\u0002Q1;e-tL]x.d`zWK)\b bdzLJx;~\u007fzUWtownaKO=osksGZ,<6l{F\u00199={b`P\u00060.{`pP\u0003\r\u0007U\u000397s*\b bdzLJtosueGK1*xnp\u0002[7;bapQ\u00199!r-aMM=\"6}zRJ\r5 `h8WIu=\u007fj}V\u0005\u000b8y\u007fq\u0003\u000b\u0002F\u0005+8y\u007fq\u000b\u001b=o~aCUx\u001f`]\u0003\b b\t,*xy8VK=*\u0005\u000b\u0018Y_Q\u0003\b b\u0007\u001b\u001dO^Acu\u0006\u0016*beZr\u0003\b\u0000B\t;=y~fJX1=\u0003\u00197s\u0003?*{\u0005\u000b?slg\u0006\u0016*beZr*\f bhx\u0002I7?e!5GW<*d-eGX*#e-tL]x(yaqGWx.f}yGJ\u0007\u001f*xhgCU\f\u00197s-3\u0002J0&saq.\u0010*\u007fj}V\u00191!6y}G\u00199&d!5VV,*{-eMI+owcq\u0002N1!r-vJX*(s~\u0005\u000b?slg"
         .length();
      char var8 = '"';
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
                     case 0 -> 88;
                     case 1 -> 79;
                     case 2 -> 22;
                     case 3 -> 13;
                     case 4 -> 21;
                     case 5 -> 34;
                     default -> 57;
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
                     long[] var4 = new long[5];
                     int var1 = 0;
                     String var2 = "\nø×åî8\u0018\u008e69\u0019Ì÷C\u001fOJ®²ô\u0099ý¥D";
                     int var3 = "\nø×åî8\u0018\u008e69\u0019Ì÷C\u001fOJ®²ô\u0099ý¥D".length();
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
                                    b = var4;
                                    c = new Integer[5];










                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u009bH5\u000f£õ\u008aK\u0013M9tÐÖY±";
                                 var3 = "\u009bH5\u000f£õ\u008aK\u0013M9tÐÖY±".length();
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

                  var9 = "\r\u0007U#\u000b?shq\u000e\u00190&b~5VK9+si5CW<oaez\u0002P+owepC]";
                  var11 = "\r\u0007U#\u000b?shq\u000e\u00190&b~5VK9+si5CW<oaez\u0002P+owepC]".length();
                  var8 = 3;
                  var19 = -1;
            }

            var10000 = var9.substring(++var19, var19 + var8);
            var10001 = 0;
         }
      }
   }

}
