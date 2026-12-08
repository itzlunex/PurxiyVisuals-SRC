package dev.purxiy.features.spotify;

final class SpotifyHelper_E {
   static final String a;
   static final String z;
   static final String o;
   static final long G;
   static final SpotifyHelper_GQ f;

   private SpotifyHelper_E() {
   }
   static {
      long var9 = 114193229487431L;
      String[] var2 = new String[4];
      int var6 = 0;
      String var5 = "UO\"y10\u0018<OO\u000fhoWm_~*fkB.\u0016acqlC|\u0016|$!w^|\u0010g$i#Bf\u001a20jz<UO\"y14\u0018:OO&wfDw_c6hfB.\ff\"s#_}_p6sm_`\u001820mlA\u0004$\"s;2\u0007 I\"\u001evf\u0016m\u001e|cmfB.\u000bz&!aC}\u000624nqZj_u,!aO\u0004$\"s;2\u0003 G\"\u001ehm\u0016z\u0017wcwjYb\u001afcilC|XacffXz\u0013wcfoYyuIs19\u0004>Q&s\\\tm>O(q4-\u0006>\"t,nwEz\u001ab0!fUf\u00102,o#Bf\u001a20ho@k\r21nbR\u0004$\"s;1\u000f M\"\u001eeq_h\u000b{-f#Ea\u0019f/x#Af\u001a`&!w^k_`*wfD}_p&og<UO\"y20\u0018:OO\"mo\u0016z\u0017wcblZa\n`0!lP.\u000bz&!m_i\u0017fctmPa\u0013vIZ3\u00064L%m73kx\u0016}/dw\u0016f\u0010g1-#Ez\u001ekctmBg\u001327if\u0016k\u0011vIZ3\u00064K m33k\u0004\u0006^\n`;hz";
      int var7 = "UO\"y10\u0018<OO\u000fhoWm_~*fkB.\u0016acqlC|\u0016|$!w^|\u0010g$i#Bf\u001a20jz<UO\"y14\u0018:OO&wfDw_c6hfB.\ff\"s#_}_p6sm_`\u001820mlA\u0004$\"s;2\u0007 I\"\u001evf\u0016m\u001e|cmfB.\u000bz&!aC}\u000624nqZj_u,!aO\u0004$\"s;2\u0003 G\"\u001ehm\u0016z\u0017wcwjYb\u001afcilC|XacffXz\u0013wcfoYyuIs19\u0004>Q&s\\\tm>O(q4-\u0006>\"t,nwEz\u001ab0!fUf\u00102,o#Bf\u001a20ho@k\r21nbR\u0004$\"s;1\u000f M\"\u001eeq_h\u000b{-f#Ea\u0019f/x#Af\u001a`&!w^k_`*wfD}_p&og<UO\"y20\u0018:OO\"mo\u0016z\u0017wcblZa\n`0!lP.\u000bz&!m_i\u0017fctmPa\u0013vIZ3\u00064L%m73kx\u0016}/dw\u0016f\u0010g1-#Ez\u001ekctmBg\u001327if\u0016k\u0011vIZ3\u00064K m33k\u0004\u0006^\n`;hz"
         .length();
      char var4 = 379;
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var5.substring(++var12, var12 + var4);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var8 = 0;
               var25 = var15;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var15;
                  var10004 = var8;
               } else {
                  var25 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var34 = var15;
                  var10004 = var8;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var8 % 7) {
                     case 0 -> 14;
                     case 1 -> 127;
                     case 2 -> 18;
                     case 3 -> 67;
                     case 4 -> 1;
                     case 5 -> 3;
                     default -> 54;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var25;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var34 = var25;
                     var10004 = var8;
                  }
               }
            }

            String var41 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var2[var6++] = var41;
                  if ((var12 += var4) >= var7) {
                     z = var2[1];
                     o = var2[3];
                     a = var2[2];
                     long var31 = 114193229524727L ^ var9;
                     byte var22 = -1;
                     long var0 = var31;
                     G = var0;
                     f = SpotifyISO885917.parse(var2[0]);
                     break label52;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var2[var6++] = var41;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label52;
                  }

                  var5 = "X\u0016}/dw\u0016F\u0010g1\u0012@\u0016u+ueWb\u00132\u0010dpEg\u0010|0";
                  var7 = "X\u0016}/dw\u0016F\u0010g1\u0012@\u0016u+ueWb\u00132\u0010dpEg\u0010|0".length();
                  var4 = 11;
                  var12 = -1;
            }

            var10000 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }
}
