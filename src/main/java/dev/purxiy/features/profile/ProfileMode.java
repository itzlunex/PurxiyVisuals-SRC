package dev.purxiy.features.profile;

public enum ProfileMode {
   P("Playtime", "clock"),
   V("Distance", "footprints"),
   p("Blocks", "pickaxe"),
   C;

   public final String S;
   public final String z;

   private ProfileMode() {
      this("", "");
   }

   private ProfileMode(String var3, String var4) {
      this.S = var3;
      this.z = var4;
   }

   public double of(ProfilePlay var1) {
      return switch (this) {
         case P -> var1.A;
         case V -> var1.distance();
         case p -> (double)var1.blocks();
         case C -> (double)var1.allKills();
      };
   }

   public String format(double var1) {
      return switch (this) {
         case P -> ProfileHelper_N.duration(var1);
         case V -> ProfileHelper_N.distance(var1);
         case p, C -> ProfileHelper_N.count(Math.round(var1));
      };
   }

   public String axis(double var1) {
      return switch (this) {
         case P -> ProfileHelper_N.durationShort(var1);
         case V -> ProfileHelper_N.distanceShort(var1);
         case p, C -> ProfileHelper_N.countShort(Math.round(var1));
      };
   }

   public double step(double var1, int var3) {
      int var16 = 0;
      double var4 = Math.max(var1, this.minimum()) / (double)Math.max(1, var3);
      if (this == P) {
         double[] var13 = new double[]{60.0, 300.0, 600.0, 900.0, 1800.0, 3600.0, 7200.0, 10800.0, 14400.0, 21600.0, 28800.0, 43200.0};

         for (double _f_var16 : var13) {
            if (_f_var16 >= var4) {
               // hoisted _f_var16
            }
         }

         return Math.ceil(var4 / 43200.0) * 43200.0;
      } else {
         double var6 = Math.pow(10.0, Math.floor(Math.log10(var4)));

         for (double var11 : new double[]{1.0, 2.0, 2.5, 5.0, 10.0}) {
            if (var11 * var6 >= var4) {
               return Math.max(this != p && this != C ? 0.0 : 1.0, var11 * var6);
            }
         }

         return 10.0 * var6;
      }
   }

   public double minimum() {
      return switch (this) {
         case P -> 1800.0;
         case V -> 500.0;
         case p -> 50.0;
         case C -> 5.0;
      };
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[12];
      int var4 = 0;
      String var3 = "\u0003+;{6{\u000e\u0002\u0006\u0004\r\u0005M\u0016A\u0005$\u000e\u0007L\u001c\u0006\u0005\u000e\u0007L\u001cF\b\u0003\u000b\u001b[\u0016[.\"\u0006\u0004-%m6a\u00064\u0015\u0007]\u0013F\b\u0017\u000e\tV\u0003\\ \"\u00077\u000b\u000bD\u0016M(\u0006\u0005.'l<f";
      int var5 = "\u0003+;{6{\u000e\u0002\u0006\u0004\r\u0005M\u0016A\u0005$\u000e\u0007L\u001c\u0006\u0005\u000e\u0007L\u001cF\b\u0003\u000b\u001b[\u0016[.\"\u0006\u0004-%m6a\u00064\u0015\u0007]\u0013F\b\u0017\u000e\tV\u0003\\ \"\u00077\u000b\u000bD\u0016M(\u0006\u0005.'l<f"
         .length();
      char var2 = '\b';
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
                     case 0 -> 71;
                     case 1 -> 98;
                     case 2 -> 104;
                     case 3 -> 47;
                     case 4 -> 119;
                     case 5 -> 53;
                     default -> 77;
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

                  var3 = "\u0017.)v#|\u0000\u0002\n!\r\u0007[\u0007G$)\u0016\u001b";
                  var5 = "\u0017.)v#|\u0000\u0002\n!\r\u0007[\u0007G$)\u0016\u001b".length();
                  var2 = '\b';
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
