package dev.purxiy.features.trail;

public enum TrailStyle {
   q("Line", "A clean line of light that glows softly behind you."),
   D("Path", "A soft path of light glows on the ground behind you."),
   Y("Helix", "Two fine threads of light that wind around each other."),
   T;

   public final String Z;
   public final String p;
   public static boolean P;

   private TrailStyle() {
      this("", "");
   }

   private TrailStyle(String var3, String var4) {
      this.Z = var3;
      this.p = var4;
   }

   public static String[] names() {
      TrailStyle[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].Z;
      }

      return var1;
   }

   public static TrailStyle of(String var0) {
      for (TrailStyle var4 : values()) {
         if (var4.Z.equals(var0)) {
            return var4;
         }
      }

      return q;
   }

   boolean atHips() {
      return this == q || this == Y;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[12];
      int var4 = 0;
      String var3 = "$z3z\u0004$Z\u0013Z4)\u0013\u000ePq(\u0013\u0018R\tW73UH_\u0014X\u007f(\u0013\u000f_\u0012Hd|\\\u0006\u0013\tWr|T\u001a\\\bQs|Q\r[\u0014Qs|J\u0007FS\b;g<mS\t`<3)\u0013\u001eSr=]H_\u0014Qr|\\\u000e\u0013\u0011Vp4GHG\u0015^c|T\u0004\\\nL7/\\\u000eG\u0011F7>V\u0000Z\u0013[7%\\\u001d\u001d\u00048R\tW-;\\\u001bK71\\\u001cV\u000e\u001fx:\u0013\u0004Z\u001aWc|W\u001aZ\u001bK7)CHU\u000fPz|J\u0007F\u000f\u001fd(V\u0018@S6<D\u0012\u001fq5]\r\u0013\tWe9R\f@]Pq|_\u0001T\u0015K7([\tG]H~2WHR\u000fPb2WHV\u001c\\\u007f|\\\u001c[\u0018M9\u0005 v1vO\u0005 V\u0011Vo";
      int var5 = "$z3z\u0004$Z\u0013Z4)\u0013\u000ePq(\u0013\u0018R\tW73UH_\u0014X\u007f(\u0013\u000f_\u0012Hd|\\\u0006\u0013\tWr|T\u001a\\\bQs|Q\r[\u0014Qs|J\u0007FS\b;g<mS\t`<3)\u0013\u001eSr=]H_\u0014Qr|\\\u000e\u0013\u0011Vp4GHG\u0015^c|T\u0004\\\nL7/\\\u000eG\u0011F7>V\u0000Z\u0013[7%\\\u001d\u001d\u00048R\tW-;\\\u001bK71\\\u001cV\u000e\u001fx:\u0013\u0004Z\u001aWc|W\u001aZ\u001bK7)CHU\u000fPz|J\u0007F\u000f\u001fd(V\u0018@S6<D\u0012\u001fq5]\r\u0013\tWe9R\f@]Pq|_\u0001T\u0015K7([\tG]H~2WHR\u000fPb2WHV\u001c\\\u007f|\\\u001c[\u0018M9\u0005 v1vO\u0005 V\u0011Vo"
         .length();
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
                     case 0 -> 104;
                     case 1 -> 51;
                     case 2 -> 125;
                     case 3 -> 63;
                     case 4 -> 23;
                     case 5 -> 92;
                     default -> 51;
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

                  var3 = ";G\u001cMs)@\u001c\u00048r)w";
                  var5 = ";G\u001cMs)@\u001c\u00048r)w".length();
                  var2 = '\b';
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
