package dev.purxiy.friends;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;
import javax.annotation.Nullable;

public final class FriendsUsername {
   private static final long REFRESH = 600000L;
   private static final long RETRY = 120000L;
   private static final Map<String, Long> refreshedAt = new HashMap<>();
   private static long offlineUntil;
   private static long reportedAt = -120000L;
   private static boolean busy;

   private FriendsUsername() {
   }

   public static boolean offline() {
      return System.currentTimeMillis() < offlineUntil;
   }

   public static CompletableFuture<FriendsUsername.y> lookup(String username) {
      return signed("GET", "/api/friends/users/" + username, null);
   }

   public static CompletableFuture<FriendsUsername.y> claim(String username) {
      JsonObject body = new JsonObject();
      body.addProperty("username", username);
      body.add("account", account(class_310.method_1551().method_1548()));
      return signed("PUT", "/api/friends/me", body).thenApply(result -> {
         if (result.status() == FriendsUsername.t.OK && result.username() != null) {
            FriendsFriends.o me = FriendsFriends2.me();
            me.username = result.username();
            me.reported = reported(class_310.method_1551().method_1548());
            FriendsFriends2.meChanged();
         }

         return (FriendsUsername.y)result;
      });
   }

   public static CompletableFuture<FriendsUsername.y> release() {
      return signed("DELETE", "/api/friends/me", null).thenApply(result -> {
         if (result.status() != FriendsUsername.t.OK && result.status() != FriendsUsername.t.NOT_FOUND) {
            return (FriendsUsername.y)result;
         } else {
            FriendsFriends.o me = FriendsFriends2.me();
            me.username = null;
            me.reported = null;
            FriendsFriends2.meChanged();
            return FriendsUsername.y.of(FriendsUsername.t.OK);
         }
      });
   }

   private static CompletableFuture<FriendsUsername.y> signed(String method, String path, @Nullable JsonObject body) {
      String token;
      try {
         token = FriendsFriends2.token();
      } catch (IOException var5) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Friends: no identity key: {}", var5.getMessage());
         return CompletableFuture.completedFuture(FriendsUsername.y.of(FriendsUsername.t.OFFLINE));
      }

      return dev.purxiy.config.ConfigUnknown.call(method, path, body, token).handle((json, error) -> {
         if (error != null) {
            return failed(error);
         } else {
            reached();
            return answer(json);
         }
      });
   }

   private static FriendsUsername.y answer(JsonObject json) {
      String username = json.has("username") && !json.get("username").isJsonNull() ? json.get("username").getAsString() : null;
      List<FriendsHelper_K.s> accounts = new ArrayList<>();
      JsonElement var4 = json.get("accounts");
      if (var4 instanceof JsonArray) {
         for (JsonElement element : (JsonArray)var4) {
            JsonObject account = element.getAsJsonObject();
            UUID uuid = FriendsAccept.parse(account.get("uuid").getAsString());
            String name = account.get("name").getAsString();
            if (uuid != null && dev.purxiy.friends.FriendsTypeAUsernameFirst.minecraft(name)) {
               accounts.add(new FriendsHelper_K.s(uuid, name));
            }
         }
      }

      return new FriendsUsername.y(FriendsUsername.t.OK, username, accounts);
   }

   private static FriendsUsername.y failed(Throwable error) {
      if (dev.purxiy.config.ConfigUnknown.unreachable(error)) {
         String code = dev.purxiy.config.ConfigUnknown.refusal(error);
         if ("slow_down".equals(code)) {
            return FriendsUsername.y.of(FriendsUsername.t.LIMITED);
         } else {
            offlineUntil = System.currentTimeMillis() + 120000L;
            return FriendsUsername.y.of(FriendsUsername.t.OFFLINE);
         }
      } else {
         String code = dev.purxiy.config.ConfigUnknown.refusal(error);
         String var2 = code == null ? "" : code;

         return FriendsUsername.y.of(switch (var2) {
            case "username_taken" -> FriendsUsername.t.TAKEN;
            case "link_required", "no_token" -> FriendsUsername.t.LOCKED;
            case "not_found", "no_username" -> FriendsUsername.t.NOT_FOUND;
            default -> FriendsUsername.t.INVALID;
         });
      }
   }

   private static void reached() {
      offlineUntil = 0L;
   }

   private static JsonObject account(class_320 user) {
      JsonObject account = new JsonObject();
      account.addProperty("uuid", user.method_44717().toString());
      account.addProperty("name", user.method_1676());
      return account;
   }

   private static String reported(class_320 user) {
      return user.method_44717() + ":" + user.method_1676();
   }

   static void tick(class_310 mc, long now) {
      if (!busy && now >= offlineUntil) {
         FriendsFriends.o me = FriendsFriends2.me();
         class_320 user = mc.method_1548();
         if (me.username != null && !reported(user).equals(me.reported) && now - reportedAt > 120000L) {
            reportedAt = now;
            busy = true;

            String token;
            try {
               token = FriendsFriends2.token();
            } catch (IOException var8) {
               busy = false;
               return;
            }

            String told = reported(user);
            dev.purxiy.config.ConfigUnknown.call("POST", "/api/friends/me/account", account(user), token).whenComplete((json, error) -> mc.execute(() -> {
                  busy = false;
                  if (error == null) {
                     reached();
                     me.reported = told;
                     FriendsFriends2.meChanged();
                  } else if (!dev.purxiy.config.ConfigUnknown.unreachable(error) && "no_username".equals(dev.purxiy.config.ConfigUnknown.refusal(error))) {
                     me.username = null;
                     me.reported = null;
                     FriendsFriends2.meChanged();
                  } else if (dev.purxiy.config.ConfigUnknown.unreachable(error)) {
                     offlineUntil = System.currentTimeMillis() + 120000L;
                  }
               }));
         } else {
            for (FriendsHelper_K friend : FriendsFriends2.list()) {
               if (friend.kind == FriendsHelper_K.i.PURXIY && now - refreshedAt.getOrDefault(friend.id, 0L) >= 600000L) {
                  refreshedAt.put(friend.id, now);
                  busy = true;
                  String asked = friend.name;
                  lookup(asked).whenComplete((result, error) -> mc.execute(() -> {
                        busy = false;
                        if (result != null && friend.name.equals(asked)) {
                           if (result.status() == FriendsUsername.t.OK) {
                              FriendsFriends2.accounts(friend, result.accounts());
                           } else if (result.status() == FriendsUsername.t.NOT_FOUND) {
                              FriendsFriends2.gone(friend);
                           }
                        }
                     }));
                  return;
               }
            }
         }
      }
   }

   public static void refreshSoon() {
      refreshedAt.replaceAll((id, at) -> Math.min(at, System.currentTimeMillis() - 600000L + 3000L));
   }

   public static enum t {
      OK,
      TAKEN,
      INVALID,
      NOT_FOUND,
      LIMITED,
      LOCKED,
      OFFLINE;
   }

   public static record y(FriendsUsername.t status, @Nullable String username, List<FriendsHelper_K.s> accounts) {
      static FriendsUsername.y of(FriendsUsername.t status) {
         return new FriendsUsername.y(status, null, List.of());
      }
   }
}
