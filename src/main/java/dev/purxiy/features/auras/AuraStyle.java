package dev.purxiy.features.auras;

public enum AuraStyle {
   J("Orbit", "Comets", "Three soft lights circle you, each trailing a fading tail."),
   L("Fireflies", "Motes", "Soft motes drift around you like fireflies on a summer night."),
   v("Spiral", "Rising", "Threads of light spiral up around you and dissolve above your head."),
   G;

   public final String b;
   public final String U;
   public final String l;
   public static int u;

   private AuraStyle() {
      this("", "", "");
   }

   private AuraStyle(String var3, String var4, String var5) {
      this.b = var3;
      this.U = var4;
      this.l = var5;
   }

   public static String[] names() {
      AuraStyle[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].b;
      }

      return var1;
   }

   public static AuraStyle of(String var0) {
      for (AuraStyle var4 : values()) {
         if (var4.b.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return J;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[16];
      int var4 = 0;
      String var3 = "\u001bRM b\t\u0012I],pa^1SC\u0000H],wiDtOIizdP<T\u000f:fdE5L\u000f<f-V&OZ'r-N;U\u000f(xi\u00170I\\:yaA1\u0000N+y{RtY@<d-_1AKg\u0006\u0007pf\u001bWA\u0005\u0019O[,e\u0005\u001brm\u0000B\u0006\u0006I\\ xj=\u0007OI=6`X E\\ir\u007f^2T\u000f(dbB:D\u000f0yx\u00178ID,6k^&EI%\u007fhDtOAiw-D!MB,d-Y=GG=8\r\u0017OA:bh[8A[ yc:\u0000H],s-D;F[izdP<T\\iudE7LJiobBx\u0000J(ue\u0017 RN zdY3\u0000NiplS=NHibl^8\u000e\u0006\u0017OB,b~\u0005\u0007TN;e7\u0015\u0000\\$wa[tC@'eyR8LN=\u007fbYtOIieyV&S\u000f=c\u007fY'\u0000\\%yz[-\u0000N;yxY0\u0000V&c#\u0006\u0007PF;wa";
      int var5 = "\u001bRM b\t\u0012I],pa^1SC\u0000H],wiDtOIizdP<T\u000f:fdE5L\u000f<f-V&OZ'r-N;U\u000f(xi\u00170I\\:yaA1\u0000N+y{RtY@<d-_1AKg\u0006\u0007pf\u001bWA\u0005\u0019O[,e\u0005\u001brm\u0000B\u0006\u0006I\\ xj=\u0007OI=6`X E\\ir\u007f^2T\u000f(dbB:D\u000f0yx\u00178ID,6k^&EI%\u007fhDtOAiw-D!MB,d-Y=GG=8\r\u0017OA:bh[8A[ yc:\u0000H],s-D;F[izdP<T\\iudE7LJiobBx\u0000J(ue\u0017 RN zdY3\u0000NiplS=NHibl^8\u000e\u0006\u0017OB,b~\u0005\u0007TN;e7\u0015\u0000\\$wa[tC@'eyR8LN=\u007fbYtOIieyV&S\u000f=c\u007fY'\u0000\\%yz[-\u0000N;yxY0\u0000V&c#\u0006\u0007PF;wa"
         .length();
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
                     case 0 -> 84;
                     case 1 -> 32;
                     case 2 -> 47;
                     case 3 -> 73;
                     case 4 -> 22;
                     case 5 -> 13;
                     default -> 55;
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




                     break label53;
                  }

                  var2 = var3.charAt(var10);
                  break;
               default:
                  var0[var4++] = var37;
                  if ((var10 += var2) < var5) {
                     var2 = var3.charAt(var10);
                     continue label53;
                  }

                  var3 = "\u0017oa\u001aBH{\u0018a{\u0000YC\t\u0012i}\fPA~\u0011s";
                  var5 = "\u0017oa\u001aBH{\u0018a{\u0000YC\t\u0012i}\fPA~\u0011s".length();
                  var2 = '\r';
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
