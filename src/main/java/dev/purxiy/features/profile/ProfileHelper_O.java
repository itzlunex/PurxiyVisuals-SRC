package dev.purxiy.features.profile;

import java.time.LocalDate;
import java.util.List;
import java.util.Map.Entry;
import javax.annotation.Nullable;

public final class ProfileHelper_O {
   public static final double X = 60.0;
   private static final double a = 15.0;

   private ProfileHelper_O() {
   }

   public static ProfilePlay lifetime(ProfileVersion var0) {
      ProfilePlay var1 = var0.E.copy();

      for (ProfilePlay var3 : var0.c.values()) {
         var1.add(var3);
      }

      return var1;
   }

   public static ProfilePlay range(ProfileVersion var0, LocalDate var1, int var2) {
      ProfilePlay var3 = new ProfilePlay();

      for (ProfilePlay var5 : var0.c.subMap(var1.minusDays((long)var2 - 1L), true, var1, true).values()) {
         var3.add(var5);
      }

      return var3;
   }

   public static double[] series(ProfileVersion var0, ProfileMode var1, LocalDate var2, int var3) {
      double[] var4 = new double[var3];
      LocalDate var5 = var2.minusDays((long)var3 - 1L);

      for (Entry var7 : var0.c.subMap(var5, true, var2, true).entrySet()) {
         var4[(int)(((LocalDate)var7.getKey()).toEpochDay() - var5.toEpochDay())] = var1.of((ProfilePlay)var7.getValue());
      }

      return var4;
   }

   public static int streak(ProfileVersion var0, LocalDate var1) {
      LocalDate var2 = active(var0, var1) ? var1 : var1.minusDays(1L);

      int var3;
      for (var3 = 0; active(var0, var2); var2 = var2.minusDays(1L)) {
         var3++;
      }

      return var3;
   }

   public static int bestStreak(ProfileVersion var0) {
      int var1 = 0;
      int var2 = 0;
      LocalDate var3 = null;

      for (Entry var5 : var0.c.entrySet()) {
         if (!(((ProfilePlay)var5.getValue()).A < 60.0)) {
            var2 = var3 != null && ((LocalDate)var5.getKey()).equals(var3.plusDays(1L)) ? var2 + 1 : 1;
            var1 = Math.max(var1, var2);
            var3 = (LocalDate)var5.getKey();
         }
      }

      return var1;
   }

   public static boolean active(ProfileVersion var0, LocalDate var1) {
      ProfilePlay var2 = var0.c.get(var1);
      return var2 != null && var2.A >= 60.0;
   }

   public static int activeDays(ProfileVersion var0) {
      int var1 = 0;

      for (ProfilePlay var3 : var0.c.values()) {
         if (var3.A >= 60.0) {
            var1++;
         }
      }

      return var1;
   }

   @Nullable
   public static Entry<LocalDate, ProfilePlay> busiest(ProfileVersion var0, ProfileMode var1) {
      Entry var2 = null;

      for (Entry var4 : var0.c.entrySet()) {
         if (var1.of((ProfilePlay)var4.getValue()) > 0.0 && (var2 == null || var1.of((ProfilePlay)var4.getValue()) > var1.of((ProfilePlay)var2.getValue()))) {
            var2 = var4;
         }
      }

      return var2 != null && (var1 != ProfileMode.P || !(((ProfilePlay)var2.getValue()).A < 60.0)) ? var2 : null;
   }

   @Nullable
   public static ProfileVersion.Inner_q longest(List<ProfileVersion.Inner_q> var0, @Nullable ProfileVersion.Inner_q var1) {
      ProfileVersion.Inner_q var2 = var1 != null && var1.Q.A > 0.0 ? var1 : null;

      for (ProfileVersion.Inner_q var4 : var0) {
         if (var2 == null || var4.Q.A > var2.Q.A) {
            var2 = var4;
         }
      }

      return var2 != null && var2.Q.A >= 60.0 ? var2 : null;
   }

   @Nullable
   public static ProfileVersion.b favourite(ProfileVersion var0) {
      ProfileVersion.b var1 = null;

      for (ProfileVersion.b var3 : var0.b.values()) {
         if (var1 == null || var3.v > var1.v) {
            var1 = var3;
         }
      }

      return var1 != null && var1.v > 0.0 ? var1 : null;
   }

   public static int level(double var0) {
      return (int)Math.floor(Math.sqrt(Math.max(0.0, var0) / 60.0 / 15.0)) + 1;
   }

   public static double levelStart(int var0) {
      double var1 = (double)(var0 - 1);
      return var1 * var1 * 15.0 * 60.0;
   }

   public static double levelProgress(double var0) {
      int var2 = level(var0);
      double var3 = levelStart(var2);
      double var5 = levelStart(var2 + 1);
      return (var0 - var3) / (var5 - var3);
   }

   @Nullable
   public static ProfileHelper_O.k archetype(ProfilePlay var0) {
      ProfileHelper_O.k var1 = null;
      double var2 = 0.12;

      for (ProfileHelper_O.k var7 : ProfileHelper_O.k.values()) {
         double var8 = var7.score(var0);
         if (var8 > var2) {
            var2 = var8;
            var1 = var7;
         }
      }

      return var0.A < 600.0 ? null : var1;
   }

   public static enum k {
      e("Fighter", "swords", "hits and takedowns"),
      A("Miner", "pickaxe", "blocks mined"),
      H("Builder", "hammer", "blocks placed"),
      p("Explorer", "compass", "blocks travelled"),
      F;

      public final String M;
      public final String G;
      public final String C;

      private k() {
         this("", "", "");
      }

      private k(String var3, String var4, String var5) {
         this.M = var3;
         this.G = var4;
         this.C = var5;
      }

      public double rate(ProfilePlay var1) {
         double var2 = Math.max(var1.A / 3600.0, 0.25);

         return switch (this) {
            case e -> ((double)var1.n + 6.0 * (double)var1.allKills()) / var2;
            case A -> (double)var1.E / var2;
            case H -> (double)var1.t / var2;
            case p -> var1.distance() / var2;
            case F -> (double)var1.L / var2;
         };
      }

      double reference() {
         return switch (this) {
            case e -> 90.0;
            case A -> 260.0;
            case H -> 200.0;
            case p -> 3200.0;
            case F -> 12.0;
         };
      }

      public double score(ProfilePlay var1) {
         return 1.0 - Math.exp(-this.rate(var1) / this.reference());
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[20];
         int var4 = 0;
         String var3 = "\u0013\u0011%:a^d\u001c\u0014$<n\u0006\u0002\n%+n^\u0005<4\u0004\u001cX\r\u0013\u0011%:a^d\u0001\u0011+:oI\u0005<\u0014$<x\u0007\u0001\u0014)2kU!\r\u001c\u00189*kJ!\u0002]9<dY\u00073(\u0003\u0015Nh\u0016\t\"\u0012)0kA-\u0005\u0018\u0006\u0019\u001c'4o_\b4%\u001a\u0015E\u007f\u0001#\u0007\u0012\u0012')k^7\u0012\u0019\u0014>**L*\u0015]>8aH \u001e\n$*\u000774\r\u0011^h\u0016\u00073\b#5nH6\u000e\u001c\u00189*kJ!\\\u001e#+iA!\u0010\u0013\u0011%:a^d\u0005\u000f+/oA(\u0014\u0019\u00077\u0014-1~H6";
         int var5 = "\u0013\u0011%:a^d\u001c\u0014$<n\u0006\u0002\n%+n^\u0005<4\u0004\u001cX\r\u0013\u0011%:a^d\u0001\u0011+:oI\u0005<\u0014$<x\u0007\u0001\u0014)2kU!\r\u001c\u00189*kJ!\u0002]9<dY\u00073(\u0003\u0015Nh\u0016\t\"\u0012)0kA-\u0005\u0018\u0006\u0019\u001c'4o_\b4%\u001a\u0015E\u007f\u0001#\u0007\u0012\u0012')k^7\u0012\u0019\u0014>**L*\u0015]>8aH \u001e\n$*\u000774\r\u0011^h\u0016\u00073\b#5nH6\u000e\u001c\u00189*kJ!\\\u001e#+iA!\u0010\u0013\u0011%:a^d\u0005\u000f+/oA(\u0014\u0019\u00077\u0014-1~H6"
            .length();
         char var2 = '\f';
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
                        case 0 -> 113;
                        case 1 -> 125;
                        case 2 -> 74;
                        case 3 -> 89;
                        case 4 -> 10;
                        case 5 -> 45;
                        default -> 68;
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

                     var3 = "4\u0005:5e_!\u0003\u0006\"2\t\u0010Ka";
                     var5 = "4\u0005:5e_!\u0003\u0006\"2\t\u0010Ka".length();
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
}
