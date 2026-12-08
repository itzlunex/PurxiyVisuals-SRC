package dev.purxiy.features.profile;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1747;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import javax.annotation.Nullable;

final class ProfileStats {
   private static final String[] a;
   private static final String[] b;

   private ProfileStats() {
   }

   static ProfileStats.i scan(Path var0, UUID var1) {
      long var2 = 117044824363602L;
      long var4 = var2 ^ 63933630350241L;
      ProfilePlay var6 = new ProfilePlay();
      int var7 = 0;
      if (!Files.isDirectory(var0)) {
         return new ProfileStats.i(var6, 0);
      } else {
         try (DirectoryStream var8 = Files.newDirectoryStream(var0, var0x -> Files.isDirectory(var0x))) {
            for (Path var10 : (DirectoryStream<Path>)var8) {
               int var15 = -1624350510 + -((char)-22784);
               int var17 = -1624350510 + -30437;
               int var19 = (int)var2;
               Path var10000 = var10.resolve("stats");
               String var16 = String.valueOf(var1);
               var17 = -1624350510 + -((char)-22772);
               var19 = 1624350510 + (char)-18692;
               Path var11 = var10000.resolve(var16 + ".json");
               if (Files.isRegularFile(var11) && w(var11, var4, var6)) {
                  var7++;
               }
            }
         } catch (Exception var14) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Profile: could not look through {} for statistics", var0, var14);
         }

         return new ProfileStats.i(var6, var7);
      }
   }

   private static boolean w(Path var0, long var1, ProfilePlay var3) {
      long var4 = var1 ^ 38135983480161L;
      long var6 = var1 ^ 31737434747899L;
      boolean var8 = false;

      try {
         boolean var24;
         try (BufferedReader var9 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            JsonObject var10000 = JsonParser.parseReader(var9).getAsJsonObject();
            int var25 = 712889730 + 25847;
            int var28 = 712889730 + 10899;
            int var42 = (int)var1;
            JsonObject var10 = var10000.getAsJsonObject("stats");
            if (var10 == null) {
               boolean var21 = false;
               return false;
            }

            ProfilePlay var11 = new ProfilePlay();
            var28 = 712889730 + 25832;
            var42 = 712889730 + (char)-26989;
            JsonObject var12 = D(var10, var4, "minecraft:custom");
            if (var12 != null) {
               var42 = 712889730 + 25840;
               var11.A = var11.A + f(var12, "play_time", var6) / 20.0;
               double var26 = var11.j;
               var42 = 712889730 + 25842;
               double var30 = f(var12, "walk_one_cm", var6);
               double var31 = var30 + f(var12, "crouch_one_cm", var6);
               double var32 = var31 + f(var12, "walk_on_water_one_cm", var6);
               double var33 = var32 + f(var12, "walk_under_water_one_cm", var6);
               var11.j = var26 + (var33 + f(var12, "climb_one_cm", var6)) / 100.0;
               var42 = 712889730 + 25850;
               var11.B = var11.B + f(var12, "sprint_one_cm", var6) / 100.0;
               var42 = 712889730 + 25831;
               var11.u = var11.u + f(var12, "swim_one_cm", var6) / 100.0;
               var42 = 712889730 + 25824;
               var11.J = var11.J + f(var12, "aviate_one_cm", var6) / 100.0;
               double var27 = var11.y;
               var42 = 712889730 + 25848;
               double var34 = f(var12, "boat_one_cm", var6);
               double var35 = var34 + f(var12, "horse_one_cm", var6);
               double var36 = var35 + f(var12, "minecart_one_cm", var6);
               double var37 = var36 + f(var12, "pig_one_cm", var6);
               double var38 = var37 + f(var12, "strider_one_cm", var6);
               double var39 = var38 + f(var12, "happy_ghast_one_cm", var6);
               var11.y = var27 + (var39 + f(var12, "nautilus_one_cm", var6)) / 100.0;
               var42 = 712889730 + 25852;
               var11.d = var11.d + f(var12, "fly_one_cm", var6) / 100.0;
               var42 = 712889730 + 25851;
               var11.Y = var11.Y + (int)f(var12, "mob_kills", var6);
               var42 = 712889730 + 25827;
               var11.k = var11.k + (int)f(var12, "player_kills", var6);
               var42 = 712889730 + 25846;
               var11.g = var11.g + (int)f(var12, "deaths", var6);
            }

            var28 = 712889730 + 25825;
            var42 = 712889730 + (char)-22338;
            JsonObject var13 = D(var10, var4, "minecraft:mined");
            if (var13 != null) {
               for (Entry var15 : var13.entrySet()) {
                  var11.E = var11.E + ((JsonElement)var15.getValue()).getAsInt();
                  if (false) {
                     break;
                  }
               }
            }

            label81: {
               var28 = 712889730 + 25828;
               var42 = -712889730 + -27371;
               JsonObject var22 = D(var10, var4, "minecraft:used");
               if (var22 != null) {
                  for (Entry var16 : var22.entrySet()) {
                     class_2960 var17 = class_2960.method_12829((String)var16.getKey());
                     if (false) {
                        break label81;
                     }

                     if (var17 != null && class_7923.field_41178.method_63535(var17) instanceof class_1747) {
                        var11.t = var11.t + ((JsonElement)var16.getValue()).getAsInt();
                     }

                     if (false) {
                        break;
                     }
                  }
               }

               var3.add(var11);
            }

            var24 = true;
         }

         return var24;
      } catch (Exception var20) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Profile: skipping unreadable statistics {} ({})", var0, var20.getMessage());
         return false;
      }
   }

   @Nullable
   private static JsonObject D(JsonObject var0, long var1, String var3) {
      JsonElement var5 = var0.get(var3);
      boolean var4 = false;
      JsonElement var10000 = var5;
      boolean var10001 = var4;
      if (var1 >= 0L) {
         if (!var4) {
            if (var5 == null) {
               return null;
            }

            var10000 = var5;
         }

         var10001 = var4;
      }

      if (var10001) {
         return var10000.getAsJsonObject();
      } else {
         return var10000.isJsonObject() ? var5.getAsJsonObject() : null;
      }
   }

   private static double f(JsonObject var0, String var1, long var2) {
      JsonElement var5 = var0.get("minecraft:" + var1);
      boolean var4 = false;
      JsonElement var10000 = var5;
      if (!var4) {
         if (var5 == null) {
            return 0.0;
         }

         var10000 = var5;
      }

      return var10000.isJsonPrimitive() ? Math.max(0.0, var5.getAsDouble()) : 0.0;
   }
   static {
      String[] var5 = new String[29];
      int var3 = 0;
      String var2 = "\u000f\u009dØ\u009e\u0097\u0091é\u0091\\d\u0016õ&\u0092ð}D÷`(1³X\f<Ù-¼±9¶á\u0096\fsj\u0005²Dæ\rÐ\t\u000e|\u0012\u001cb\u0090P\u0099\u008c1\b)øtÆy8èIÏi±òH\u0083(÷Ùn\u009cG\u0001¦N\u00ad·\f=Ôåå\u001c\u0090ëçÕ\u0010®«¨\u0014¨\u0010\u0096Gé®\u0095#\u000bß\u0083Â]Ôó\u0081\u0085kÖ¿\rì\b1Cõê/K\u0098BäÐt\n\u007f(\u008d/CoÇ«f)\u0005§xD\u008a\u0084\u00063H#¿sO\u0012NÜ\u0010\u00ad7¥\u0016t\u008fTÃúÜD`Ój¨\u000bç\u001c\u007f~Ïkâ\u0096\u0007´2\t?¶\u0089\u0000Fìc©Y\r\u0082\\ó\u0097\u001eóþ÷¢Õ£\"\u009c\u0014\u00adc\u008cA\u001dp¸Ïdàj\u0006ô\u0097Ñ\u008f\u0011\u0006º(\né6\"sO\u0085ÏPô\u001f/1\u001dßò\"©¤òÚ\u009c\u001fÕ¤O\u009f^\u001cCO\u0013\u0081¸Êv~vßD&\u0095XÅ·\u00ad¾\u0099\u0004f¼ÑÀ¢0\t\u0095z½\n7Æ3È°ò0¾\u000bÂ\u000fÇ2\u009al¡\u0007\u009b¦í\u0088!7»\u0006¬\r.\u0012-\u0090§\u000b\u0090ÛoP\u001a\u0092«\fED{\u001buvù\u0085E\u0016\u008bb\u000f»\u0088\u0015;Pþ¶ú\u0012\u0006\u0093\u0015¿É2\u0005a¬xÖN\u000e,/çÏ\u000esn(SYî\u0017RZ\u000bV\u009ar¬g\u000b÷\u009a¥5f\fT\u0017Q\u0018ApOÈ©)\u0094Î\u000eËâÚÄ1\u0088}\u009b[e\u0087bkT";
      int var4 = "\u000f\u009dØ\u009e\u0097\u0091é\u0091\\d\u0016õ&\u0092ð}D÷`(1³X\f<Ù-¼±9¶á\u0096\fsj\u0005²Dæ\rÐ\t\u000e|\u0012\u001cb\u0090P\u0099\u008c1\b)øtÆy8èIÏi±òH\u0083(÷Ùn\u009cG\u0001¦N\u00ad·\f=Ôåå\u001c\u0090ëçÕ\u0010®«¨\u0014¨\u0010\u0096Gé®\u0095#\u000bß\u0083Â]Ôó\u0081\u0085kÖ¿\rì\b1Cõê/K\u0098BäÐt\n\u007f(\u008d/CoÇ«f)\u0005§xD\u008a\u0084\u00063H#¿sO\u0012NÜ\u0010\u00ad7¥\u0016t\u008fTÃúÜD`Ój¨\u000bç\u001c\u007f~Ïkâ\u0096\u0007´2\t?¶\u0089\u0000Fìc©Y\r\u0082\\ó\u0097\u001eóþ÷¢Õ£\"\u009c\u0014\u00adc\u008cA\u001dp¸Ïdàj\u0006ô\u0097Ñ\u008f\u0011\u0006º(\né6\"sO\u0085ÏPô\u001f/1\u001dßò\"©¤òÚ\u009c\u001fÕ¤O\u009f^\u001cCO\u0013\u0081¸Êv~vßD&\u0095XÅ·\u00ad¾\u0099\u0004f¼ÑÀ¢0\t\u0095z½\n7Æ3È°ò0¾\u000bÂ\u000fÇ2\u009al¡\u0007\u009b¦í\u0088!7»\u0006¬\r.\u0012-\u0090§\u000b\u0090ÛoP\u001a\u0092«\fED{\u001buvù\u0085E\u0016\u008bb\u000f»\u0088\u0015;Pþ¶ú\u0012\u0006\u0093\u0015¿É2\u0005a¬xÖN\u000e,/çÏ\u000esn(SYî\u0017RZ\u000bV\u009ar¬g\u000b÷\u009a¥5f\fT\u0017Q\u0018ApOÈ©)\u0094Î\u000eËâÚÄ1\u0088}\u009b[e\u0087bkT"
         .length();
      char var1 = 23;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 55;
                     case 1 -> 66;
                     case 2 -> 42;
                     case 3 -> 67;
                     case 4 -> 119;
                     case 5 -> 89;
                     default -> 47;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[29];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "LFëâ\u008fÖ^\u009cUÏ8ÃJ\u0016'ò\u000fÆ_ÂÙØ\u009cë\u001d^\u001d\u001av\u008e¥\u0014";
                  var4 = "LFëâ\u008fÖ^\u009cUÏ8ÃJ\u0016'ò\u000fÆ_ÂÙØ\u009cë\u001d^\u001d\u001av\u008e¥\u0014".length();
                  var1 = 16;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record i(ProfilePlay X, int x) {
      public ProfilePlay totals() {
         return this.X;
      }

      public int worlds() {
         return this.x;
      }
   }
}
