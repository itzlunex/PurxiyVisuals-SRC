package dev.purxiy.friends;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

final class FriendsAccept {
   private static final String API = "https://api.mojang.com/users/profiles/minecraft/";
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NORMAL).build();

   private FriendsAccept() {
   }

   static CompletableFuture<FriendsAccept.j> ask(String name) {
      if (!name.startsWith(".") && !name.startsWith("*")) {
         HttpRequest request = HttpRequest.newBuilder(
               URI.create("https://api.mojang.com/users/profiles/minecraft/" + URLEncoder.encode(name, StandardCharsets.UTF_8))
            )
            .timeout(Duration.ofSeconds(10L))
            .header("Accept", "application/json")
            .GET()
            .build();
         return HTTP.sendAsync(request, BodyHandlers.ofString(StandardCharsets.UTF_8)).handle((response, error) -> {
            if (error != null) {
               return new FriendsAccept.j(FriendsHelper_K.e.FAILED, null, null);
            } else {
               int status = response.statusCode();
               if (status == 404 || status == 204) {
                  return new FriendsAccept.j(FriendsHelper_K.e.UNKNOWN, null, null);
               } else if (status != 200) {
                  return new FriendsAccept.j(FriendsHelper_K.e.FAILED, null, null);
               } else {
                  try {
                     JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
                     UUID uuid = parse(json.get("id").getAsString());
                     String found = json.get("name").getAsString();
                     return uuid == null ? new FriendsAccept.j(FriendsHelper_K.e.FAILED, null, null) : new FriendsAccept.j(FriendsHelper_K.e.FOUND, uuid, found);
                  } catch (RuntimeException var6) {
                     return new FriendsAccept.j(FriendsHelper_K.e.FAILED, null, null);
                  }
               }
            }
         });
      } else {
         return CompletableFuture.completedFuture(new FriendsAccept.j(FriendsHelper_K.e.UNKNOWN, null, null));
      }
   }

   @Nullable
   static UUID parse(String text) {
      String hex = text.replace("-", "");
      if (hex.length() != 32) {
         return null;
      } else {
         try {
            return new UUID(Long.parseUnsignedLong(hex.substring(0, 16), 16), Long.parseUnsignedLong(hex.substring(16), 16));
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   static record j(FriendsHelper_K.e lookup, @Nullable UUID uuid, @Nullable String name) {
   }
}
