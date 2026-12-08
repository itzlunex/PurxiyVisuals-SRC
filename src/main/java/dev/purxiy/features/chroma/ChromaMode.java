package dev.purxiy.features.chroma;

public enum ChromaMode {
   f("Lilac", -12897708, -5990462, -263937),
   v("Cream", -12963028, -5529197, -132623),
   A;

   public final String Q;
   public final int Z;
   public final int V;
   public final int r;

   private ChromaMode() {
      this("", 0, 0, 0);
   }

   private ChromaMode(String var3, int var4, int var5, int var6) {
      this.Q = var3;
      this.Z = var4;
      this.V = var5;
      this.r = var6;
   }

   public static String[] names() {
      ChromaMode[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].Q;
      }

      return var1;
   }

   public static ChromaMode of(String var0) {
      for (ChromaMode var4 : values()) {
         if (var4.Q.equals(var0)) {
            return var4;
         }
      }

      return f;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[6];
      int var4 = 0;
      String var3 = "zV{?\u0005wkW\f-\u0005wKw,\r\u0004zv[\u001f";
      int var5 = "zV{?\u0005wkW\f-\u0005wKw,\r\u0004zv[\u001f".length();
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
                     case 0 -> 52;
                     case 1 -> 57;
                     case 2 -> 18;
                     case 3 -> 77;
                     case 4 -> 96;
                     case 5 -> 20;
                     default -> 17;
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

                  var3 = "xP~,\u0003\u0005xp^\f#";
                  var5 = "xP~,\u0003\u0005xp^\f#".length();
                  var2 = 5;
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
