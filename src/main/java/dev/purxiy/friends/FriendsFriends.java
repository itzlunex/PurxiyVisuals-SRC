package dev.purxiy.friends;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;

public final class FriendsFriends {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int VERSION = 1;

   private FriendsFriends() {
   }

   public static FriendsFriends.i read(String json) {
      List<FriendsHelper_K> friends = new ArrayList<>();
      FriendsFriends.o me = new FriendsFriends.o();
      JsonObject root = JsonParser.parseString(json).getAsJsonObject();
      JsonElement var5 = root.get("friends");
      if (var5 instanceof JsonArray) {
         for (JsonElement element : (JsonArray)var5) {
            try {
               FriendsHelper_K friend = friend(element.getAsJsonObject());
               if (friend != null) {
                  friends.add(friend);
               }
            } catch (RuntimeException var8) {
            }
         }
      }

      if (root.get("me") instanceof JsonObject mine) {
         me.username = string(mine, "username");
         me.reported = string(mine, "reported");
      }

      return new FriendsFriends.i(friends, me);
   }

   @Nullable
   private static FriendsHelper_K friend(JsonObject json) {
      String name = string(json, "name");
      if (name == null) {
         return null;
      } else {
         FriendsHelper_K.i kind = "purxiy".equals(string(json, "kind")) ? FriendsHelper_K.i.PURXIY : FriendsHelper_K.i.PLAYER;
         String id = string(json, "id");
         long added = json.has("added") ? json.get("added").getAsLong() : System.currentTimeMillis();
         FriendsHelper_K friend = new FriendsHelper_K(id == null ? newId() : id, kind, name, added);
         friend.uuid = uuid(string(json, "uuid"));
         JsonElement var8 = json.get("accounts");
         if (var8 instanceof JsonArray) {
            for (JsonElement element : (JsonArray)var8) {
               JsonObject account = element.getAsJsonObject();
               UUID uuid = uuid(string(account, "uuid"));
               String accountName = string(account, "name");
               if (uuid != null && accountName != null) {
                  friend.accounts.add(new FriendsHelper_K.s(uuid, accountName));
               }
            }
         }

         if (kind == FriendsHelper_K.i.PLAYER) {
            friend.lookup = friend.uuid != null ? FriendsHelper_K.e.FOUND : (json.has("unknown") && json.get("unknown").getAsBoolean() ? FriendsHelper_K.e.UNKNOWN : FriendsHelper_K.e.PENDING);
         } else {
            friend.lookup = FriendsHelper_K.e.FOUND;
            friend.gone = json.has("gone") && json.get("gone").getAsBoolean();
         }

         friend.seen = json.has("seen") ? json.get("seen").getAsLong() : 0L;
         friend.place = string(json, "place");
         return friend;
      }
   }

   public static String write(List<FriendsHelper_K> friends, FriendsFriends.o me) {
      JsonObject root = new JsonObject();
      root.addProperty("version", 1);
      JsonArray list = new JsonArray();

      for (FriendsHelper_K friend : friends) {
         list.add(json(friend));
      }

      root.add("friends", list);
      JsonObject mine = new JsonObject();
      if (me.username != null) {
         mine.addProperty("username", me.username);
      }

      if (me.reported != null) {
         mine.addProperty("reported", me.reported);
      }

      root.add("me", mine);
      return GSON.toJson(root);
   }

   private static JsonObject json(FriendsHelper_K friend) {
      JsonObject json = new JsonObject();
      json.addProperty("id", friend.id);
      json.addProperty("kind", friend.kind == FriendsHelper_K.i.PURXIY ? "purxiy" : "player");
      json.addProperty("name", friend.name);
      if (friend.uuid != null) {
         json.addProperty("uuid", friend.uuid.toString());
      }

      if (!friend.accounts.isEmpty()) {
         JsonArray accounts = new JsonArray();

         for (FriendsHelper_K.s account : friend.accounts) {
            JsonObject a = new JsonObject();
            a.addProperty("uuid", account.uuid().toString());
            a.addProperty("name", account.name());
            accounts.add(a);
         }

         json.add("accounts", accounts);
      }

      if (friend.lookup == FriendsHelper_K.e.UNKNOWN) {
         json.addProperty("unknown", true);
      }

      if (friend.gone) {
         json.addProperty("gone", true);
      }

      json.addProperty("added", friend.added);
      if (friend.seen > 0L) {
         json.addProperty("seen", friend.seen);
      }

      if (friend.place != null) {
         json.addProperty("place", friend.place);
      }

      return json;
   }

   public static FriendsFriends.i load(Path file) {
      if (!Files.isRegularFile(file)) {
         return new FriendsFriends.i(new ArrayList<>(), new FriendsFriends.o());
      } else {
         try {
            return read(Files.readString(file, StandardCharsets.UTF_8));
         } catch (RuntimeException | IOException var4) {
            try {
               Files.copy(file, file.resolveSibling("friends.unreadable.json"), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException var3) {
            }

            return new FriendsFriends.i(new ArrayList<>(), new FriendsFriends.o());
         }
      }
   }

   public static void save(Path file, String text) throws IOException {
      Files.createDirectories(file.getParent());
      Path temp = file.resolveSibling(file.getFileName() + ".tmp");
      Files.writeString(temp, text, StandardCharsets.UTF_8);

      try {
         Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var4) {
         Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   public static String token(Path file) throws IOException {
      if (Files.isRegularFile(file)) {
         String stored = Files.readString(file, StandardCharsets.US_ASCII).strip();
         if (stored.matches("[\\w-]{32,128}")) {
            return stored;
         }
      }

      byte[] bytes = new byte[32];
      new SecureRandom().nextBytes(bytes);
      String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
      save(file, token);
      return token;
   }

   static String newId() {
      byte[] bytes = new byte[6];
      new SecureRandom().nextBytes(bytes);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
   }

   @Nullable
   private static String string(JsonObject json, String key) {
      JsonElement value = json.get(key);
      return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
   }

   @Nullable
   private static UUID uuid(@Nullable String text) {
      if (text == null) {
         return null;
      } else {
         try {
            return UUID.fromString(text);
         } catch (IllegalArgumentException var2) {
            return null;
         }
      }
   }

   public static record i(List<FriendsHelper_K> friends, FriendsFriends.o me) {
   }

   public static final class o {
      @Nullable
      public String username;
      @Nullable
      public String reported;
   }
}
