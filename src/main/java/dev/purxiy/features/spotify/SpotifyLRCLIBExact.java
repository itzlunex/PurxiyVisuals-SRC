package dev.purxiy.features.spotify;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;

final class SpotifyLRCLIBExact {
   static final double x = 2.5;
   static final double h = 5.43;
   private static final long s;
   private static final String[] a;
   private static final String[] b;

   private SpotifyLRCLIBExact() {
   }

   static List<SpotifyLRCLIBExact.Inner_x> sources(SpotifyPurxiyLyrics.Inner_x var0) {
      long var3x = 0L;
      long var1 = 110187168240893L;
      long var3 = var1 ^ 59929904416189L;
      long var5 = var1 ^ 33536160342859L;
      long var7 = var1 ^ 134978330557827L;
      long var11 = var1 ^ 34999415316413L;
      String var13 = SpotifyPurxiyLyrics.encode(SpotifyPurxiyLyrics.cleanTitle(var0.title()));
      String var14 = SpotifyPurxiyLyrics.encode(SpotifyPurxiyLyrics.primaryArtist(var0.artist()));
      String var28;
      if (var0.durationMs() > 0L) {
         double var10000 = (double)var0.durationMs() / 1000.0;
         var28 = "&duration=" + var10000;
      } else {
         var28 = "";
      }

      String var15 = var28;
      var28 = SpotifyPurxiyLyrics.encode(var0.title());
      String var31 = SpotifyPurxiyLyrics.encode(var0.artist());
      int var36 = -217707270 + -25704;
      int var43 = 217707270 + 27522;
      var43 = -217707270 + -25698;
      String var16 = "https://lrclib.net/api/get?track_name=" + var28 + "&artist_name=" + var31;
      if (!var0.album().isBlank()) {
         var31 = SpotifyPurxiyLyrics.encode(var0.album());
         var36 = -217707270 + -25711;
         var43 = 217707270 + 20305;
         var16 = var16 + "&album_name=" + var31;
      }

      var28 = SpotifyPurxiyLyrics.encode(var0.title());
      var31 = SpotifyPurxiyLyrics.encode(var0.artist());
      var36 = -217707270 + -25713;
      var43 = -217707270 + -26602;
      var43 = -217707270 + -25671;
      String var17 = "title=" + var28 + "&artist=" + var31;
      if (!var0.album().isBlank()) {
         var31 = SpotifyPurxiyLyrics.encode(var0.album());
         var36 = -217707270 + -25693;
         var43 = 217707270 + 14323;
         var17 = var17 + "&album=" + var31;
      }

      SpotifyLRCLIBExact.Inner_x var40 = new SpotifyLRCLIBExact.Inner_x("LRCLIB exact", var16 + var15, true, true, false, var2 -> {
         long _l_var3x = var5 ^ 31819935607260L;
         boolean var5x = false;
         return var2 == null ? SpotifyHelper_GQ.f : SpotifyPurxiyLyrics.fromRecord(h(_l_var3x, var2));
      });
      ArrayList var18 = new ArrayList<>(
         List.of(
            var40,
            new SpotifyLRCLIBExact.Inner_x(
               "LyricsPlus",
               "https://lyricsplus.binimum.org/v2/lyrics/get?" + var17 + var15,
               false,
               true,
               true,
               var1x -> lyricsPlus(var1x, var0),
               var1x -> lyricsPlus(var1x, var0, Double.MAX_VALUE)
            )
         )
      );
      var36 = -217707270 + -25663;
      var43 = 217707270 + 7943;
      var43 = -217707270 + -25700;
      String var19 = "title=" + var13 + "&artist=" + var14;
      if (!var19.equals(var17)) {
         var43 = -217707270 + -25708;
         var18.add(
            new SpotifyLRCLIBExact.Inner_x(
               "LyricsPlus search",
               "https://lyricsplus.binimum.org/v2/lyrics/get?" + var19 + var15,
               false,
               false,
               true,
               var1x -> lyricsPlus(var1x, var0),
               var1x -> lyricsPlus(var1x, var0, Double.MAX_VALUE)
            )
         );
      }

      var43 = -217707270 + -25683;
      SpotifyLRCLIBExact.Inner_x var35 = new SpotifyLRCLIBExact.Inner_x("LRCLIB search", "https://lrclib.net/api/search?track_name=" + var13 + "&artist_name=" + var14, false, false, false, var3a -> {
         long var10001x = var3 ^ 74254643268707L;
         int var4 = (int)((var3 ^ 74254643268707L) >>> 48);
         int var5x = (int)((var3 ^ 74254643268707L) << 16 >>> 32);
         int var6 = (int)(var10001x << 48 >>> 48);
         return C((char)var4, var5x, var3a, var0, var6);
      });
      SpotifyLRCLIBExact.Inner_x var42 = new SpotifyLRCLIBExact.Inner_x("LRCLIB text search", "https://lrclib.net/api/search?q=" + var13 + "+" + var14, false, false, false, var3b -> {
         long var10001x = var7 ^ 17361641501789L;
         int var4 = (int)((var7 ^ 17361641501789L) >>> 48);
         int var5x = (int)((var7 ^ 17361641501789L) << 16 >>> 32);
         int var6 = (int)(var10001x << 48 >>> 48);
         return C((char)var4, var5x, var3b, var0, var6);
      });
      SpotifyLRCLIBExact.Inner_x var53 = new SpotifyLRCLIBExact.Inner_x("LrcAPI", "https://api.lrc.cx/jsonapi?title=" + var13 + "&artist=" + var14, false, false, false, var1x -> lrcApi(var1x, var0));
      SpotifyLRCLIBExact.Inner_x var66 = null;
      String var89 = SpotifyPurxiyLyrics.encode(var0.title());
      String var97 = SpotifyPurxiyLyrics.encode(var0.artist());
      String var104 = SpotifyPurxiyLyrics.encode(var0.album());
      String var111;
      if (var0.durationMs() > 0L) {
         long var110 = Math.round((double)var0.durationMs() / 1000.0);
         var111 = "&d=" + var110;
      } else {
         var111 = "";
      }

      String var24 = var111;
      String var25 = var104;
      String var26 = var97;
      String var27 = var89;
      int var121 = 217707270 + 18875;
      int var125 = (int)var1;
      var66 = new SpotifyLRCLIBExact.Inner_x(
         "Better Lyrics", "https://api.betterlyrics.org/getLyrics?s=" + var27 + "&a=" + var26 + "&al=" + var25 + var24, false, false, false, var2 -> {
            long _l_var3x = var11 ^ 32592202978602L;
            boolean var5x = false;
            SpotifyHelper_GQ var10000x;
            if (var2 == null) {
               var10000x = SpotifyHelper_GQ.f;
            } else {
               JsonObject var6 = h(_l_var3x, var2);
               int var10001x = 481420110 + 21470;
               int var10002x = -481420110 + -((char)-28595);
               int var10003x = (int)var11;
               var10000x = SpotifyBegin.parse(SpotifyPurxiyLyrics.string(var6, "ttml"));
            }

            return var10000x;
         }
      );
      var121 = (int)var1;
      String var100 = var14.replace("+", "%20");
      var121 = 217707270 + 20495;
      var125 = (int)var1;
      String var108 = var13.replace("+", "%20");
      var121 = (int)var1;
      var18.addAll(List.of(var35, var42, var53, var66, new SpotifyLRCLIBExact.Inner_x("lyrics.ovh", "https://api.lyrics.ovh/v1/" + var100 + "/" + var108, false, false, false, el -> SpotifyLRCLIBExact.V(2L, el))));
      return List.copyOf(var18);
   }

   private static JsonObject h(long var0, JsonElement var2) {
      boolean var3 = false;
      if (!var2.isJsonObject()) {
         int var10 = 1780192740 + (char)-13228;
         int var13 = -1780192740 + -((char)-23716);
         int var14 = (int)var0;
         throw new IllegalArgumentException("Expected a lyrics object");
      } else {
         JsonObject var4 = var2.getAsJsonObject();
         JsonElement var5 = var4.get("error");
         if (var5 != null) {
            JsonElement var10000 = var5;
            if (true) {
               if (var5.isJsonNull()) {
                  return var4;
               }

               var10000 = var5;
            }

            String var6 = var10000.toString();
            if (!var6.equals("false")) {
               throw new IllegalArgumentException("Provider returned an error");
            }
         }

         return var4;
      }
   }

   private static SpotifyHelper_GQ C(@Nullable char var0, int var1, JsonElement var2, SpotifyPurxiyLyrics.Inner_x var3, int var4) {
      long var5 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      if (var2 == null) {
         return SpotifyHelper_GQ.f;
      } else if (!var2.isJsonArray()) {
         throw new IllegalArgumentException(a(-1240708620 - -((char)-10385), -1240708620 - -((char)-7261), (int)var5));
      } else {
         JsonObject var8 = SpotifyPurxiyLyrics.bestMatch(var2.getAsJsonArray(), var3);
         return var8 == null ? SpotifyHelper_GQ.f : SpotifyPurxiyLyrics.fromRecord(var8);
      }
   }

   static SpotifyHelper_GQ lrcApi(@Nullable JsonElement var0, SpotifyPurxiyLyrics.Inner_x var1) {
      long var2 = 71843860746685L;
      long var10001 = var2 ^ 88410924616862L;
      int var4 = (int)((var2 ^ 88410924616862L) >>> 48);
      int var5 = (int)((var2 ^ 88410924616862L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      if (var0 == null) {
         return SpotifyHelper_GQ.f;
      } else if (!var0.isJsonArray()) {
         int var23 = 1942850610 - (char)-8642;
         int var34 = 1942850610 - (char)-3517;
         int var39 = (int)var2;
         throw new IllegalArgumentException("Expected LrcAPI results");
      } else {
         JsonArray var7 = new JsonArray();

         for (JsonElement var9 : var0.getAsJsonArray()) {
            if (var9.isJsonObject()) {
               JsonObject var10 = var9.getAsJsonObject();
               JsonObject var11 = new JsonObject();
               int var12 = 1942850610 - (char)-8620;
               var11.addProperty("trackName", SpotifyPurxiyLyrics.string(var10, "title"));
               int var13 = 1942850610 - (char)-8633;
               var11.addProperty("artistName", SpotifyPurxiyLyrics.string(var10, "artist"));
               int var14 = 1942850610 - (char)-8646;
               var11.addProperty("albumName", SpotifyPurxiyLyrics.string(var10, "album"));
               int var15 = 1942850610 - (char)-8647;
               if (var10.has("duration")) {
                  int var16 = 1942850610 - (char)-8560;
                  var11.add("duration", var10.get("duration"));
               }

               int var17 = 1942850610 - (char)-8653;
               var11.addProperty("syncedLyrics", SpotifyPurxiyLyrics.string(var10, "lrc"));
               var7.add(var11);
            }
         }

         return C((char)var4, var5, var7, var1, var6);
      }
   }

   static SpotifyHelper_GQ lyricsPlus(@Nullable JsonElement var0, SpotifyPurxiyLyrics.Inner_x var1) {
      return lyricsPlus(var0, var1, 2.5);
   }

   static SpotifyHelper_GQ lyricsPlus(@Nullable JsonElement var0, SpotifyPurxiyLyrics.Inner_x var1, double var2) {
      long var4 = 110334050624822L;
      long var6 = var4 ^ 2333508942684L;
      if (var0 == null) {
         return SpotifyHelper_GQ.f;
      } else {
         JsonObject var8 = h(var6, var0);
         String var9 = SpotifyPurxiyLyrics.string(var8, "type");
         if (!var9.equalsIgnoreCase("Word")) {
            if (!var9.equalsIgnoreCase("Line")) {
               return SpotifyHelper_GQ.f;
            }
         }

         if (var8.has("lyrics")) {
            if (var8.get("lyrics").isJsonArray()) {
               JsonObject var10000;
               label128: {
                  if (var8.has("metadata")) {
                     if (var8.get("metadata").isJsonObject()) {
                        var10000 = var8.getAsJsonObject("metadata");
                        break label128;
                     }
                  }

                  var10000 = new JsonObject();
               }

               JsonObject var10 = var10000;
               JsonObject var11 = new JsonObject();
               var11.addProperty("trackName", SpotifyPurxiyLyrics.string(var10, "title"));
               var11.addProperty("artistName", SpotifyPurxiyLyrics.string(var10, "artist"));
               var11.addProperty("albumName", SpotifyPurxiyLyrics.string(var10, "album"));
               long var12 = SpotifyBegin.time(SpotifyPurxiyLyrics.string(var10, "totalDuration"));
               if (var12 > 0L) {
                  double var14 = (double)var12 / 1000.0;
                  double var16 = var14 - 5.43;
                  double var18 = (double)var1.durationMs() / 1000.0;
                  var11.addProperty("duration", var18 > 0.0 && Math.abs(var16 - var18) < Math.abs(var14 - var18) ? var16 : var14);
               }

               ArrayList var41 = new ArrayList();

               for (JsonElement var44 : var8.getAsJsonArray("lyrics")) {
                  if (var44.isJsonObject()) {
                     JsonObject var17 = var44.getAsJsonObject();
                     double var47 = SpotifyPurxiyLyrics.number(var17, "time");
                     String var20 = SpotifyPurxiyLyrics.string(var17, "text");
                     if (!(var47 < 0.0) && !(var47 > 8.64E7) && !var20.isBlank()) {
                        double var21 = SpotifyPurxiyLyrics.number(var17, "duration");
                        long var23 = var21 > 0.0 ? (long)(var47 + var21) : -1L;
                        ArrayList var25 = new ArrayList();
                        StringBuilder var26 = new StringBuilder();
                        long var27 = (long)var47;
                        if (var17.has("syllabus")) {
                           if (var17.get("syllabus").isJsonArray()) {

                              for (JsonElement var30 : var17.getAsJsonArray("syllabus")) {
                                 if (var30.isJsonObject()) {
                                    JsonObject var31 = var30.getAsJsonObject();
                                    double var32 = SpotifyPurxiyLyrics.number(var31, "time");
                                    String var34 = SpotifyPurxiyLyrics.string(var31, "text");
                                    if (!(var32 < 0.0) && !(var32 > 8.64E7) && !var34.isEmpty()) {
                                       long var35 = Math.max(var27, (long)var32);
                                       double var37 = SpotifyPurxiyLyrics.number(var31, "duration");
                                       long var39 = var37 > 0.0 ? (long)(var32 + var37) : -1L;
                                       var25.add(new SpotifyHelper_GQ.x(var35, var34, var39 > var35 ? var39 : -1L));
                                       var27 = var35;
                                       var26.append(var34);
                                       var23 = Math.max(var23, var39);
                                    }
                                 }
                              }
                           }
                        }

                        if (!var26.toString().strip().equals(var20.strip())) {
                           var25.clear();
                        }

                        var41.add(new SpotifyHelper_GQ.m((long)var47, var20, List.copyOf(var25), var23));
                     }
                  }
               }

               var41.sort(Comparator.comparingLong(SpotifyHelper_GQ.m::startMs));

               for (int var42 = 0; var42 + 1 < var41.size(); var42++) {
                  SpotifyHelper_GQ.m var45 = (SpotifyHelper_GQ.m)var41.get(var42);
                  if (var45.hasEnd() && Math.abs(var45.endMs() - ((SpotifyHelper_GQ.m)var41.get(var42 + 1)).startMs()) <= 60L && !var45.wordTimed()) {
                     var41.set(var42, new SpotifyHelper_GQ.m(var45.startMs(), var45.text(), var45.words(), -1L));
                  }
               }

               var11.addProperty("syncedLyrics", SpotifyPurxiyLyrics.toLrc(new SpotifyHelper_GQ(SpotifyHelper_GQ.k.k, var41, "")));
               JsonArray var43 = new JsonArray();
               var43.add(var11);
               JsonObject var46 = SpotifyPurxiyLyrics.bestMatch(var43, var1, var2);
               return var46 == null ? SpotifyHelper_GQ.f : SpotifyPurxiyLyrics.fromRecord(var46);
            }
         }

         return SpotifyHelper_GQ.f;
      }
   }

   private static SpotifyHelper_GQ V(@Nullable long var0, JsonElement var2) {
      long var3 = var0 ^ 10890447961526L;
      boolean var5 = false;
      if (var2 == null) {
         return SpotifyHelper_GQ.f;
      } else {
         JsonObject var10000 = h(var3, var2);
         String var6 = SpotifyPurxiyLyrics.string(var10000, "lyrics").strip();
         if (var6.isEmpty()) {
            return SpotifyHelper_GQ.f;
         } else {
            SpotifyHelper_GQ var7 = dev.purxiy.features.spotify.SpotifyISO885917.parse(var6);
            return var7.synced() ? var7 : SpotifyHelper_GQ.unsynced(var6);
         }
      }
   }
   static {
      String[] var9 = new String[68];
      int var7 = 0;
      String var6 = "æ'Ñ¼\rDé^loÝ\u0003J\u0099§\u0084f\u0095\u0094¾RwìÅàz0\u001bÖ¤Ò£\u0004KÐÞé!Ó\u000ew\u0099ÙàsÊ2ÿ°\u0011©Á3Ý\u0016ú\\ÕHv\u008d1°¼ÀÝ-Â\u0091\u0015P\u0006ÇÐBµ©\u0001\tY¾¬Z\r\u009d¼ÝH\rvTT\fV\u0091ðÏ¨\u0099|£L\u0003Zª\u0088\u0005qm¼W¶)\u0000N\r\u0091\u0096á\u009aê\u0002ù\u0010ÑóÃ\u0090Ï\u0080üH\u0093ÉÒ\u009fq\u008eìýÉoþà§9<{Sð£\u0002â*\n\u009eÜö\u001cé$\u0014\u009b\u009fG\u0005\r[\u0092-¯\nÞìppï®Ø Ã\u008a\u0005Ç\u0090ËT\u0084\u0018Í}8o¤Ç\u0084â\u008eÉ\u0007¦*=þ\u000fô\u001cRRØ\u0085¨\u0011\u0004«Üþh\n^\u008d@ù\fàß\r&\u0002\fò#ÄâDL²býøy\u0098\b\u001f>o,\u0006\u009b\u008a×\büÙ7AÆ\u0093>Ú\u0012Q\u000f°gÊüceÚ24¯\u0098Îë\u0095O4\f\u0088%~C·\u0094\t\u0087aÓ¡ó\t/£Ö2'D?æ8\u0017þj^\u008dh\u009b\u001di½\u00953ª\u008cp5\u0083¨ãäW\u0097Á\u0097\u0003\u0018»®\u001a\u0004¯©m`æWÂô\n\r·\u008a\u0004`.×þÍ\u0002®\u0002tç\u000f\f\u0006W£x\u008e.\u009a\tÉÚ\n\u001d¼¡LZV\b;ëá\u0015Ê\u0011¶\u008c\bÂ÷5\u0016\u0098ÖQ\u0003\f0MiNU5U³êUÐ#\u0006º\u008arÖy}\u001eê,ÜE8\u0082\u0017JüÑ\u0010\u0017ªÇæ ®\u0097\u0017Þ¶\u000b\u000ejR¼a\u009c\u0007ö\bêAõR\u009eñ5\u0096-\u009a|^×ü)×ó«Ñ4»N:2ÁQxaçÔ8@Õë©\u001fàþ\u000eÐî\\Ýé\u008cY²¦ßcûGw\u0002\bàøq÷\u0010ê@\u0084\u0005\u0099×\u0094{b\u0006)¼ªz´ï\u0004¾\u009a\\ \n¬]\u001aF¢h\u000fû\u008b\u0089-#·i®\u001a\u0006\u000b\u00160mG, Èÿ\u009fè³V\u009e2\u0017\u009c0p\u0015lw\u0090ü\u001d°å\u0016Þõ¿\u009dz:øG4àl\u0003\u0087Ã3\f\\¸\u0019ê\t\u0089ß\u001bÙ±Áu\u0004\u00068^h\u0006¯\tgÛÍ0\u0011Õ)\u0011ÈÃ¹]ÂsÖG\n>Gø1W\u0003·\nh\nÑ¿\u001fpÔ©³*kq\u0005\u00ad¾'-Å&\u000e²Ì\u000e®\u0012\u009d\u0094â6\f(püà(\u008e\u0000\u0089\fñ!\u0098\u001bn\"¬°»z4»h\u0088¢[\u008b\u008a\u0004\u009e:Aå\r\u009c\u001a\u0001r\bÐï °Pà!¡\u0004\u0096KY-\b¬í\u0019VÈÔS>\u001a\u0089«<-°v^\u0018\u0097¥\u0004Z?£ð¼]r4«a\u001bLl ¤\u0006\u00906\u009d+RÅ\u0006\u009cf¶KáÎ\u0004\bJ\u0097¨\r§\u0017\u0096\u008dó®í!\u0017\u008f\u000f\u0010A\r¦ÄXsàpVÈ©Ð)\u008cO\u0004Là\u0017s\tÄö\u001fS{¼rù\u0091)\r×¬¢¢\u0087\u001c&ßb\r¢\u0010 Ü^\u0018\u0091\u0018àê§õßM7§yc4ß«ÀaÕ\u0097\u0012Ù ëf\u00038Cª\u0007ºDÅu\u0092zÎ\b\u009d\u001b5\u000bPÒåô\u0004\u0091àá(";
      int var8 = "æ'Ñ¼\rDé^loÝ\u0003J\u0099§\u0084f\u0095\u0094¾RwìÅàz0\u001bÖ¤Ò£\u0004KÐÞé!Ó\u000ew\u0099ÙàsÊ2ÿ°\u0011©Á3Ý\u0016ú\\ÕHv\u008d1°¼ÀÝ-Â\u0091\u0015P\u0006ÇÐBµ©\u0001\tY¾¬Z\r\u009d¼ÝH\rvTT\fV\u0091ðÏ¨\u0099|£L\u0003Zª\u0088\u0005qm¼W¶)\u0000N\r\u0091\u0096á\u009aê\u0002ù\u0010ÑóÃ\u0090Ï\u0080üH\u0093ÉÒ\u009fq\u008eìýÉoþà§9<{Sð£\u0002â*\n\u009eÜö\u001cé$\u0014\u009b\u009fG\u0005\r[\u0092-¯\nÞìppï®Ø Ã\u008a\u0005Ç\u0090ËT\u0084\u0018Í}8o¤Ç\u0084â\u008eÉ\u0007¦*=þ\u000fô\u001cRRØ\u0085¨\u0011\u0004«Üþh\n^\u008d@ù\fàß\r&\u0002\fò#ÄâDL²býøy\u0098\b\u001f>o,\u0006\u009b\u008a×\büÙ7AÆ\u0093>Ú\u0012Q\u000f°gÊüceÚ24¯\u0098Îë\u0095O4\f\u0088%~C·\u0094\t\u0087aÓ¡ó\t/£Ö2'D?æ8\u0017þj^\u008dh\u009b\u001di½\u00953ª\u008cp5\u0083¨ãäW\u0097Á\u0097\u0003\u0018»®\u001a\u0004¯©m`æWÂô\n\r·\u008a\u0004`.×þÍ\u0002®\u0002tç\u000f\f\u0006W£x\u008e.\u009a\tÉÚ\n\u001d¼¡LZV\b;ëá\u0015Ê\u0011¶\u008c\bÂ÷5\u0016\u0098ÖQ\u0003\f0MiNU5U³êUÐ#\u0006º\u008arÖy}\u001eê,ÜE8\u0082\u0017JüÑ\u0010\u0017ªÇæ ®\u0097\u0017Þ¶\u000b\u000ejR¼a\u009c\u0007ö\bêAõR\u009eñ5\u0096-\u009a|^×ü)×ó«Ñ4»N:2ÁQxaçÔ8@Õë©\u001fàþ\u000eÐî\\Ýé\u008cY²¦ßcûGw\u0002\bàøq÷\u0010ê@\u0084\u0005\u0099×\u0094{b\u0006)¼ªz´ï\u0004¾\u009a\\ \n¬]\u001aF¢h\u000fû\u008b\u0089-#·i®\u001a\u0006\u000b\u00160mG, Èÿ\u009fè³V\u009e2\u0017\u009c0p\u0015lw\u0090ü\u001d°å\u0016Þõ¿\u009dz:øG4àl\u0003\u0087Ã3\f\\¸\u0019ê\t\u0089ß\u001bÙ±Áu\u0004\u00068^h\u0006¯\tgÛÍ0\u0011Õ)\u0011ÈÃ¹]ÂsÖG\n>Gø1W\u0003·\nh\nÑ¿\u001fpÔ©³*kq\u0005\u00ad¾'-Å&\u000e²Ì\u000e®\u0012\u009d\u0094â6\f(püà(\u008e\u0000\u0089\fñ!\u0098\u001bn\"¬°»z4»h\u0088¢[\u008b\u008a\u0004\u009e:Aå\r\u009c\u001a\u0001r\bÐï °Pà!¡\u0004\u0096KY-\b¬í\u0019VÈÔS>\u001a\u0089«<-°v^\u0018\u0097¥\u0004Z?£ð¼]r4«a\u001bLl ¤\u0006\u00906\u009d+RÅ\u0006\u009cf¶KáÎ\u0004\bJ\u0097¨\r§\u0017\u0096\u008dó®í!\u0017\u008f\u000f\u0010A\r¦ÄXsàpVÈ©Ð)\u008cO\u0004Là\u0017s\tÄö\u001fS{¼rù\u0091)\r×¬¢¢\u0087\u001c&ßb\r¢\u0010 Ü^\u0018\u0091\u0018àê§õßM7§yc4ß«ÀaÕ\u0097\u0012Ù ëf\u00038Cª\u0007ºDÅu\u0092zÎ\b\u009d\u001b5\u000bPÒåô\u0004\u0091àá("
         .length();
      char var5 = ' ';
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var10 = 0;
               var25 = var15;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var15;
                  var10004 = var10;
               } else {
                  var25 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var10) {
                     break label47;
                  }

                  var34 = var15;
                  var10004 = var10;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var10 % 7) {
                     case 0 -> 3;
                     case 1 -> 124;
                     case 2 -> 124;
                     case 3 -> 93;
                     case 4 -> 49;
                     case 5 -> 60;
                     default -> 92;
                  });
                  var10++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var25;
                  } else {
                     if (_vf_len_1 <= var10) {
                        break;
                     }

                     var34 = var25;
                     var10004 = var10;
                  }
               }
            }

            String var41 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var41;
                  if ((var12 += var5) >= var8) {
                     a = var9;
                     b = new String[68];
                     long var2 = 91147375251375L;
                     long var31 = 91147375251347L ^ var2;
                     byte var22 = -1;
                     long var0 = var31;
                     s = var0;
                     break label52;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var41;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label52;
                  }

                  var6 = "h>×+À\r=Ì+r\u008eP\u009bÌ\u0010P\u001e\u009c©";
                  var8 = "h>×+À\r=Ì+r\u008eP\u009bÌ\u0010P\u001e\u009c©".length();
                  var5 = 5;
                  var12 = -1;
            }

            var10000 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 15455) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 228;
            case 1 -> 151;
            case 2 -> 207;
            case 3 -> 165;
            case 4 -> 251;
            case 5 -> 71;
            case 6 -> 138;
            case 7 -> 173;
            case 8 -> 29;
            case 9 -> 190;
            case 10 -> 227;
            case 11 -> 73;
            case 12 -> 237;
            case 13 -> 16;
            case 14 -> 191;
            case 15 -> 3;
            case 16 -> 122;
            case 17 -> 13;
            case 18 -> 131;
            case 19 -> 23;
            case 20 -> 219;
            case 21 -> 54;
            case 22 -> 67;
            case 23 -> 167;
            case 24 -> 248;
            case 25 -> 230;
            case 26 -> 145;
            case 27 -> 218;
            case 28 -> 194;
            case 29 -> 91;
            case 30 -> 184;
            case 31 -> 158;
            case 32 -> 193;
            case 33 -> 18;
            case 34 -> 209;
            case 35 -> 82;
            case 36 -> 169;
            case 37 -> 249;
            case 38 -> 118;
            case 39 -> 11;
            case 40 -> 204;
            case 41 -> 246;
            case 42 -> 199;
            case 43 -> 5;
            case 44 -> 87;
            case 45 -> 10;
            case 46 -> 76;
            case 47 -> 236;
            case 48 -> 211;
            case 49 -> 180;
            case 50 -> 212;
            case 51 -> 41;
            case 52 -> 100;
            case 53 -> 134;
            case 54 -> 192;
            case 55 -> 229;
            case 56 -> 62;
            case 57 -> 12;
            case 58 -> 74;
            case 59 -> 202;
            case 60 -> 44;
            case 61 -> 72;
            case 62 -> 147;
            case 63 -> 80;
            case 64 -> 179;
            case 65 -> 244;
            case 66 -> 235;
            case 67 -> 46;
            case 68 -> 39;
            case 69 -> 28;
            case 70 -> 206;
            case 71 -> 127;
            case 72 -> 144;
            case 73 -> 40;
            case 74 -> 220;
            case 75 -> 6;
            case 76 -> 201;
            case 77 -> 196;
            case 78 -> 22;
            case 79 -> 95;
            case 80 -> 34;
            case 81 -> 119;
            case 82 -> 123;
            case 83 -> 253;
            case 84 -> 208;
            case 85 -> 168;
            case 86 -> 126;
            case 87 -> 70;
            case 88 -> 215;
            case 89 -> 157;
            case 90 -> 210;
            case 91 -> 113;
            case 92 -> 225;
            case 93 -> 85;
            case 94 -> 252;
            case 95 -> 49;
            case 96 -> 175;
            case 97 -> 51;
            case 98 -> 9;
            case 99 -> 66;
            case 100 -> 161;
            case 101 -> 178;
            case 102 -> 242;
            case 103 -> 77;
            case 104 -> 226;
            case 105 -> 64;
            case 106 -> 37;
            case 107 -> 121;
            case 108 -> 81;
            case 109 -> 57;
            case 110 -> 176;
            case 111 -> 38;
            case 112 -> 60;
            case 113 -> 152;
            case 114 -> 61;
            case 115 -> 19;
            case 116 -> 86;
            case 117 -> 181;
            case 118 -> 7;
            case 119 -> 234;
            case 120 -> 238;
            case 121 -> 103;
            case 122 -> 195;
            case 123 -> 88;
            case 124 -> 128;
            case 125 -> 213;
            case 126 -> 163;
            case 127 -> 52;
            case 128 -> 241;
            case 129 -> 162;
            case 130 -> 116;
            case 131 -> 114;
            case 132 -> 78;
            case 133 -> 182;
            case 134 -> 224;
            case 135 -> 92;
            case 136 -> 203;
            case 137 -> 120;
            case 138 -> 69;
            case 139 -> 63;
            case 140 -> 216;
            case 141 -> 115;
            case 142 -> 117;
            case 143 -> 130;
            case 144 -> 217;
            case 145 -> 14;
            case 146 -> 32;
            case 147 -> 94;
            case 148 -> 25;
            case 149 -> 68;
            case 150 -> 159;
            case 151 -> 112;
            case 152 -> 96;
            case 153 -> 146;
            case 154 -> 141;
            case 155 -> 172;
            case 156 -> 174;
            case 157 -> 129;
            case 158 -> 93;
            case 159 -> 2;
            case 160 -> 98;
            case 161 -> 160;
            case 162 -> 45;
            case 163 -> 132;
            case 164 -> 0;
            case 165 -> 186;
            case 166 -> 33;
            case 167 -> 232;
            case 168 -> 177;
            case 169 -> 200;
            case 170 -> 166;
            case 171 -> 153;
            case 172 -> 21;
            case 173 -> 137;
            case 174 -> 75;
            case 175 -> 24;
            case 176 -> 250;
            case 177 -> 198;
            case 178 -> 185;
            case 179 -> 139;
            case 180 -> 110;
            case 181 -> 108;
            case 182 -> 247;
            case 183 -> 15;
            case 184 -> 223;
            case 185 -> 101;
            case 186 -> 188;
            case 187 -> 197;
            case 188 -> 99;
            case 189 -> 104;
            case 190 -> 222;
            case 191 -> 59;
            case 192 -> 183;
            case 193 -> 107;
            case 194 -> 30;
            case 195 -> 140;
            case 196 -> 255;
            case 197 -> 48;
            case 198 -> 83;
            case 199 -> 50;
            case 200 -> 156;
            case 201 -> 125;
            case 202 -> 142;
            case 203 -> 143;
            case 204 -> 124;
            case 205 -> 42;
            case 206 -> 31;
            case 207 -> 47;
            case 208 -> 150;
            case 209 -> 97;
            case 210 -> 43;
            case 211 -> 148;
            case 212 -> 105;
            case 213 -> 65;
            case 214 -> 221;
            case 215 -> 170;
            case 216 -> 189;
            case 217 -> 55;
            case 218 -> 89;
            case 219 -> 111;
            case 220 -> 27;
            case 221 -> 245;
            case 222 -> 17;
            case 223 -> 35;
            case 224 -> 187;
            case 225 -> 4;
            case 226 -> 155;
            case 227 -> 53;
            case 228 -> 79;
            case 229 -> 239;
            case 230 -> 149;
            case 231 -> 164;
            case 232 -> 109;
            case 233 -> 8;
            case 234 -> 102;
            case 235 -> 214;
            case 236 -> 106;
            case 237 -> 135;
            case 238 -> 233;
            case 239 -> 36;
            case 240 -> 1;
            case 241 -> 58;
            case 242 -> 171;
            case 243 -> 231;
            case 244 -> 243;
            case 245 -> 240;
            case 246 -> 205;
            case 247 -> 136;
            case 248 -> 254;
            case 249 -> 56;
            case 250 -> 84;
            case 251 -> 20;
            case 252 -> 133;
            case 253 -> 154;
            case 254 -> 90;
            default -> 26;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   static record Inner_x(String x, String J, boolean i, boolean O, boolean G, Function<JsonElement, SpotifyHelper_GQ> K, @Nullable Function<JsonElement, SpotifyHelper_GQ> g) {
      Inner_x(String var1, String var2, boolean var3, boolean var4, boolean var5, Function<JsonElement, SpotifyHelper_GQ> var6) {
         this(var1, var2, var3, var4, var5, var6, null);
      }

      public String name() {
         return this.x;
      }

      public String url() {
         return this.J;
      }

      public boolean exact() {
         return this.i;
      }

      public boolean first() {
         return this.O;
      }

      public boolean words() {
         return this.G;
      }

      public Function<JsonElement, SpotifyHelper_GQ> parse() {
         return this.K;
      }

      @Nullable
      public Function<JsonElement, SpotifyHelper_GQ> otherRecording() {
         return this.g;
      }
   }
}
