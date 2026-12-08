package dev.purxiy.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.net.BoundedBody;
import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscribers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;

public final class ConfigUnknown {
   @Nullable
   static final String HOSTED = hosted();
   private static final List<String> LOCAL = List.of("http://127.0.0.1:8787", "http://127.0.0.1:5173", "http://[::1]:5173");
   private static final Duration TIMEOUT = Duration.ofSeconds(15L);
   private static final String AGENT = "Purxiy/" + version();
   private static final HttpClient HTTP = HttpClient.newBuilder()
      .version(Version.HTTP_1_1)
      .connectTimeout(Duration.ofMillis(2500L))
      .followRedirects(Redirect.NEVER)
      .build();
   @Nullable
   private static volatile String base = configured();
   private static volatile long probedAt;
   @Nullable
   private static volatile Boolean online;
   private static volatile boolean shareCodes;
   private static volatile boolean checking;
   private static volatile long checkedAt;
   @Nullable
   private static volatile String client;

   private ConfigUnknown() {
   }

   @Nullable
   private static String configured() {
      return dev.purxiy.loader.fabric.FabricInterface.origin().toString();
   }

   @Nullable
   private static String hosted() {
      return dev.purxiy.loader.fabric.FabricInterface.origin().toString();
   }

   private static String version() {
      try {
         return FabricLoader.getInstance().getModContainer("purxiy").map(mod -> mod.getMetadata().getVersion().getFriendlyString()).orElse("unknown");
      } catch (NullPointerException | IllegalStateException var1) {
         return "unavailable";
      }
   }

   private static boolean trustedOrigin(String value) {
      try {
         URI uri = URI.create(value);
         return "https".equals(uri.getScheme())
            && uri.getHost() != null
            && uri.getUserInfo() == null
            && uri.getRawQuery() == null
            && uri.getRawFragment() == null
            && (uri.getPath().isEmpty() || uri.getPath().equals("/"));
      } catch (IllegalArgumentException var2) {
         return false;
      }
   }

   @Nullable
   public static String site() {
      String known = base;
      return known != null ? known : configured();
   }

   private static String strip(String url) {
      return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
   }

   static boolean local() {
      return false;
   }

   private static CompletableFuture<String> base() {
      String known = base;
      return known != null ? CompletableFuture.completedFuture(known) : CompletableFuture.failedFuture(new IOException("No pinned production server origin"));
   }

   private static CompletableFuture<String> probe(int index) {
      if (index >= LOCAL.size()) {
         probedAt = System.currentTimeMillis();
         online = false;
         return CompletableFuture.failedFuture(new IOException("No Purxiy server on this PC"));
      } else {
         String candidate = LOCAL.get(index);
         HttpRequest request = HttpRequest.newBuilder(URI.create(candidate + "/api/configs/status")).timeout(Duration.ofSeconds(2L)).GET().build();
         return HTTP.sendAsync(request, textBody(4096)).handle((response, error) -> {
            if (error == null && response.statusCode() == 200 && response.body().contains("\"slots\"")) {
               base = candidate;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Configs: found the Purxiy server at {}", candidate);
               return CompletableFuture.completedFuture(candidate);
            } else {
               return probe(index + 1);
            }
         }).thenCompose(next -> (CompletionStage<String>)next);
      }
   }

   private static void lost() {
      if (configured() == null) {
         base = null;
      }
   }

   @Nullable
   private static String client() {
      String known = client;
      if (known == null) {
         try {
            client = known = dev.purxiy.friends.FriendsFriends2.secret();
         } catch (RuntimeException | IOException var2) {
            return null;
         }
      }

      return known;
   }

   public static CompletableFuture<JsonObject> call(String method, String path, @Nullable JsonObject body, @Nullable String token) {
      return base().thenCompose(root -> {
         Builder request = HttpRequest.newBuilder(URI.create(root + path)).timeout(TIMEOUT).header("Accept", "application/json").header("User-Agent", AGENT);
         if (token != null) {
            request.header("Authorization", "Bearer " + token);
         }

         if (path.startsWith("/api/configs")) {
            String me = client();
            if (me != null) {
               request.header("X-Purxiy-Client", me);
            }
         }

         if (body != null) {
            request.header("Content-Type", "application/json; charset=utf-8");
            request.method(method, BodyPublishers.ofString(body.toString(), StandardCharsets.UTF_8));
         } else {
            request.method(method, !method.equals("GET") && !method.equals("DELETE") ? BodyPublishers.ofString("{}") : BodyPublishers.noBody());
         }

         return send(request.build());
      });
   }

   static CompletableFuture<JsonObject> photo(String code, byte[] jpeg, String token) {
      return base()
         .thenCompose(
            root -> send(
                  HttpRequest.newBuilder(URI.create(root + "/api/configs/" + code + "/photo"))
                     .timeout(Duration.ofSeconds(40L))
                     .header("Content-Type", "image/jpeg")
                     .header("Authorization", "Bearer " + token)
                     .header("User-Agent", AGENT)
                     .PUT(BodyPublishers.ofByteArray(jpeg))
                     .build()
               )
         );
   }

   static CompletableFuture<byte[]> bytes(String path) {
      return base()
         .thenCompose(
            root -> HTTP.sendAsync(HttpRequest.newBuilder(URI.create(root + path)).timeout(Duration.ofSeconds(30L)).GET().build(), BoundedBody.handler(8388608))
                  .handle((response, error) -> {
                     if (error != null) {
                        lost();
                        throw new CompletionException(error);
                     } else if (response.statusCode() != 200) {
                        throw new ConfigUnknown.v(response.statusCode(), "status");
                     } else {
                        return response.body();
                     }
                  })
         );
   }

   private static CompletableFuture<JsonObject> send(HttpRequest request) {
      return HTTP.sendAsync(request, textBody(1048576))
         .handle(
            (response, error) -> stale(error)
                  ? HTTP.sendAsync(request, textBody(1048576))
                  : (error != null ? CompletableFuture.failedFuture(error) : CompletableFuture.completedFuture((HttpResponse<String>)response))
         )
         .thenCompose(next -> (CompletionStage<HttpResponse<String>>)next)
         .handle((response, error) -> {
            if (error != null) {
               lost();
               online = false;
               throw new CompletionException(error);
            } else {
               online = true;

               JsonObject json;
               try {
                  JsonElement parsed = JsonParser.parseString(response.body());
                  json = parsed.isJsonObject() ? parsed.getAsJsonObject() : new JsonObject();
               } catch (RuntimeException var4) {
                  json = new JsonObject();
               }

               if (response.statusCode() >= 200 && response.statusCode() < 300) {
                  return json;
               } else {
                  String code = json.has("error") ? json.get("error").getAsString() : "status";
                  throw new ConfigUnknown.v(response.statusCode(), code);
               }
            }
         });
   }

   private static BodyHandler<String> textBody(int limit) {
      return info -> BodySubscribers.mapping(BoundedBody.handler(limit).apply(info), bytes -> new String(bytes, StandardCharsets.UTF_8));
   }

   private static boolean stale(@Nullable Throwable error) {
      Throwable cause = error instanceof CompletionException && error.getCause() != null ? error.getCause() : error;
      return cause instanceof IOException && !(cause instanceof HttpTimeoutException) && !(cause instanceof ConnectException);
   }

   public static boolean unreachable(Throwable error) {
      if ((error instanceof CompletionException && error.getCause() != null ? error.getCause() : error) instanceof ConfigUnknown.v refused
         && refused.status != 429
         && refused.status < 500) {
         return false;
      }

      return true;
   }

   @Nullable
   public static String refusal(Throwable error) {
      return (error instanceof CompletionException && error.getCause() != null ? error.getCause() : error) instanceof ConfigUnknown.v refused ? refused.code : null;
   }

   static long missedAt() {
      return base == null ? probedAt : 0L;
   }

   static void checkStatus(boolean force) {
      long now = System.currentTimeMillis();
      if (!checking && (force || now - checkedAt >= 20000L)) {
         checking = true;
         checkedAt = now;
         call("GET", "/api/configs/status", null, null).whenComplete((json, error) -> {
            boolean var10000;
            label20: {
               online = error == null;
               if (error == null) {
                  JsonElement patt0$temp = json.get("shareCodes");
                  if (patt0$temp instanceof JsonElement && patt0$temp.isJsonPrimitive() && patt0$temp.getAsBoolean()) {
                     var10000 = true;
                     break label20;
                  }
               }

               var10000 = false;
            }

            shareCodes = var10000;
            checkedAt = System.currentTimeMillis();
            checking = false;
         });
      }
   }

   static boolean online() {
      Boolean known = online;
      return known != null && known;
   }

   static boolean unknown() {
      return online == null;
   }

   static boolean shareCodes() {
      return online() && shareCodes;
   }

   static final class v extends RuntimeException {
      final int status;
      final String code;

      v(int status, String code) {
         super(status + " " + code);
         this.status = status;
         this.code = code;
      }
   }
}
