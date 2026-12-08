package dev.purxiy.friends;

import com.mojang.authlib.GameProfile;
import dev.purxiy.core.module.ModuleRegistry;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1132;
import net.minecraft.class_11891;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_742;
import net.minecraft.class_9296;
import net.minecraft.class_9334;
import javax.annotation.Nullable;

public final class FriendsFriends2 {
   private static final FriendsHelper_O BOOK = new FriendsHelper_O();
   private static final long SAVE_SOON = 2000L;
   private static final long SAVE_SEEN = 60000L;
   private static final long RETRY = 60000L;
   private static FriendsFriends.o me = new FriendsFriends.o();
   private static Map<dev.purxiy.friends.FriendsHelper_K, FriendsFriends2.i> presence = Map.of();
   private static final Map<String, Long> failedAt = new HashMap<>();
   private static final Map<String, FriendsFriends2.i> devPresence = new HashMap<>();
   private static int asking;
   private static boolean dirty;
   private static boolean seenDirty;
   private static long dirtyAt;
   private static long seenSavedAt;
   private static int ticks;

   private FriendsFriends2() {
   }

   public static void init() {
      FriendsFriends.i saved = FriendsFriends.load(file());

      for (int i = saved.friends().size() - 1; i >= 0; i--) {
         BOOK.add(saved.friends().get(i));
      }

      me = saved.me();
      ClientTickEvents.END_CLIENT_TICK.register(FriendsFriends2::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> client.execute(() -> {
            presence = Map.of();
            save();
         }));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)client -> save());
      if (!BOOK.isEmpty()) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Friends: {} on the list", BOOK.size());
      }
   }

   static Path folder() {
      return FabricLoader.getInstance().getConfigDir().resolve("purxiy").resolve("friends");
   }

   private static Path file() {
      return folder().resolve("friends.json");
   }

   public static List<dev.purxiy.friends.FriendsHelper_K> list() {
      return BOOK.all();
   }

   public static int count() {
      return BOOK.size();
   }

   public static int generation() {
      return BOOK.generation();
   }

   public static boolean is(class_1297 entity) {
      if (BOOK.isEmpty()) {
         return false;
      } else if (entity instanceof class_1657 player) {
         GameProfile profile = player.method_7334();
         return BOOK.matches(profile.id(), profile.name());
      } else if (!(entity instanceof class_11891 mannequin)) {
         return false;
      } else {
         GameProfile profile = profile(mannequin);
         return profile != null && BOOK.matches(profile.id(), profile.name());
      }
   }

   public static boolean is(@Nullable UUID id, @Nullable String name) {
      return BOOK.matches(id, name);
   }

   @Nullable
   public static dev.purxiy.friends.FriendsHelper_K find(@Nullable UUID id, @Nullable String name) {
      return BOOK.find(id, name);
   }

   public static FriendsFriends2.i presence(dev.purxiy.friends.FriendsHelper_K friend) {
      FriendsFriends2.i fake = devPresence.isEmpty() ? null : devPresence.get(dev.purxiy.friends.FriendsHelper_K.key(friend.name));
      return fake != null ? fake : presence.getOrDefault(friend, FriendsFriends2.i.AWAY);
   }

   public static int here() {
      int n = 0;

      for (dev.purxiy.friends.FriendsHelper_K friend : BOOK.all()) {
         if (presence(friend).state() != FriendsFriends2.f.OFFLINE) {
            n++;
         }
      }

      return n;
   }

   public static FriendsFriends.o me() {
      return me;
   }

   public static List<GameProfile> strangers(int max) {
      class_310 mc = class_310.method_1551();
      class_634 connection = mc.method_1562();
      if (connection != null && mc.field_1724 != null) {
         ArrayList<GameProfile> out = new ArrayList<>();

         for (class_742 player : mc.field_1687.method_18456()) {
            if (out.size() >= max) {
               break;
            }

            GameProfile profile = player.method_7334();
            if (player != mc.field_1724 && real(profile) && !BOOK.matches(profile.id(), profile.name())) {
               out.add(profile);
            }
         }

         for (class_640 info : connection.method_45732()) {
            if (out.size() >= max) {
               break;
            }

            GameProfile profile = info.method_2966();
            if (!profile.id().equals(mc.field_1724.method_5667())
               && real(profile)
               && !BOOK.matches(profile.id(), profile.name())
               && out.stream().noneMatch(p -> p.id().equals(profile.id()))) {
               out.add(profile);
            }
         }

         return out;
      } else {
         return List.of();
      }
   }

   private static boolean real(GameProfile profile) {
      return FriendsTypeAUsernameFirst.minecraft(profile.name());
   }

   public static FriendsFriends2.k addPlayer(String typed) {
      String name = FriendsTypeAUsernameFirst.clean(typed, false);
      String problem = FriendsTypeAUsernameFirst.minecraftProblem(name);
      if (problem != null) {
         return new FriendsFriends2.k(null, problem, false);
      } else if (self(name)) {
         return new FriendsFriends2.k(null, "That is you", false);
      } else {
         dev.purxiy.friends.FriendsHelper_K existing = BOOK.named(dev.purxiy.friends.FriendsHelper_K.i.PLAYER, name);
         if (existing == null) {
            existing = BOOK.find(null, name);
         }

         if (existing != null) {
            return new FriendsFriends2.k(existing, null, true);
         } else {
            dev.purxiy.friends.FriendsHelper_K friend = new dev.purxiy.friends.FriendsHelper_K(FriendsFriends.newId(), dev.purxiy.friends.FriendsHelper_K.i.PLAYER, name, System.currentTimeMillis());
            BOOK.add(friend);
            changed();
            ask(friend);
            return new FriendsFriends2.k(friend, null, false);
         }
      }
   }

   public static FriendsFriends2.k addPlayer(GameProfile profile) {
      dev.purxiy.friends.FriendsHelper_K existing = BOOK.find(profile.id(), profile.name());
      if (existing != null) {
         return new FriendsFriends2.k(existing, null, true);
      } else {
         dev.purxiy.friends.FriendsHelper_K friend = new dev.purxiy.friends.FriendsHelper_K(FriendsFriends.newId(), dev.purxiy.friends.FriendsHelper_K.i.PLAYER, profile.name(), System.currentTimeMillis());
         BOOK.add(friend);
         if (profile.id().version() == 4) {
            BOOK.found(friend, profile.name(), profile.id());
         } else {
            ask(friend);
         }

         friend.seen = System.currentTimeMillis();
         friend.place = place(class_310.method_1551());
         changed();
         return new FriendsFriends2.k(friend, null, false);
      }
   }

   public static FriendsFriends2.k addPurxiy(String username, List<dev.purxiy.friends.FriendsHelper_K.s> accounts) {
      dev.purxiy.friends.FriendsHelper_K existing = BOOK.named(dev.purxiy.friends.FriendsHelper_K.i.PURXIY, username);
      if (existing != null) {
         BOOK.accounts(existing, accounts);
         changed();
         return new FriendsFriends2.k(existing, null, true);
      } else {
         dev.purxiy.friends.FriendsHelper_K friend = new dev.purxiy.friends.FriendsHelper_K(FriendsFriends.newId(), dev.purxiy.friends.FriendsHelper_K.i.PURXIY, username, System.currentTimeMillis());
         BOOK.add(friend);
         BOOK.accounts(friend, accounts);
         changed();
         return new FriendsFriends2.k(friend, null, false);
      }
   }

   public static int remove(dev.purxiy.friends.FriendsHelper_K friend) {
      int index = BOOK.remove(friend);
      if (index >= 0) {
         changed();
      }

      return index;
   }

   public static void restore(dev.purxiy.friends.FriendsHelper_K friend, int index) {
      if (BOOK.byId(friend.id) == null) {
         BOOK.insert(index, friend);
         changed();
      }
   }

   public static boolean self(String name) {
      return class_310.method_1551().method_1548().method_1676().equalsIgnoreCase(name);
   }

   static void accounts(dev.purxiy.friends.FriendsHelper_K friend, List<dev.purxiy.friends.FriendsHelper_K.s> accounts) {
      BOOK.accounts(friend, accounts);
      changed();
   }

   static void gone(dev.purxiy.friends.FriendsHelper_K friend) {
      if (!friend.gone) {
         friend.gone = true;
         changed();
      }
   }

   static void meChanged() {
      changed();
   }

   private static void changed() {
      dirty = true;
      dirtyAt = System.currentTimeMillis();
   }

   public static void save() {
      if (dirty || seenDirty) {
         dirty = false;
         seenDirty = false;
         seenSavedAt = System.currentTimeMillis();

         try {
            FriendsFriends.save(file(), FriendsFriends.write(BOOK.all(), me));
         } catch (IOException var1) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not save the friends list", var1);
         }
      }
   }

   static String token() throws IOException {
      return FriendsFriends.token(folder().resolve("identity.key"));
   }

   public static String secret() throws IOException {
      return dev.purxiy.loader.fabric.FabricInterface.token();
   }

   public static void accountUsername(String username) {
      if (!username.equals(me.username)) {
         me.username = username;
         me.reported = null;
         changed();
      }
   }

   public static boolean middleClick(class_310 mc) {
      if (ModuleRegistry.PROFILE.middleClick.enabled() && mc.field_1724 != null && mc.field_1765 instanceof class_3966 hit) {
         GameProfile var10000;
         label28: {
            if (hit.method_17782() instanceof class_1657 player && player != mc.field_1724) {
               var10000 = player.method_7334();
               break label28;
            }

            var10000 = null;
         }

         GameProfile profile = var10000;
         if (profile != null && FriendsTypeAUsernameFirst.minecraft(profile.name())) {
            dev.purxiy.friends.FriendsHelper_K friend = BOOK.find(profile.id(), profile.name());
            if (friend != null) {
               remove(friend);
               dev.purxiy.hud.NotificationToast.push("Friends", "Removed " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.label()), "user-minus", false);
            } else {
               addPlayer(profile);
               dev.purxiy.hud.NotificationToast.push("Friends", "Added " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(profile.name()), "user-plus", true);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void tick(class_310 mc) {
      if (++ticks % 10 == 0) {
         long now = System.currentTimeMillis();
         lookups(now);
         presence = presence(mc, now);
         FriendsUsername.tick(mc, now);
         if (dirty && now - dirtyAt > 2000L || seenDirty && now - seenSavedAt > 60000L) {
            save();
         }
      }
   }

   private static void lookups(long now) {
      if (asking < 2) {
         for (dev.purxiy.friends.FriendsHelper_K friend : BOOK.all()) {
            if (friend.kind == dev.purxiy.friends.FriendsHelper_K.i.PLAYER && friend.lookup != dev.purxiy.friends.FriendsHelper_K.e.FOUND && friend.lookup != dev.purxiy.friends.FriendsHelper_K.e.UNKNOWN) {
               Long failed = failedAt.get(friend.id);
               if ((failed == null || now - failed >= 60000L) && (failed != null || friend.lookup != dev.purxiy.friends.FriendsHelper_K.e.FAILED)) {
                  ask(friend);
                  if (asking >= 2) {
                     return;
                  }
               }
            }
         }
      }
   }

   private static void ask(dev.purxiy.friends.FriendsHelper_K friend) {
      String asked = friend.name;
      asking++;
      failedAt.put(friend.id, Long.MAX_VALUE);
      FriendsAccept.ask(asked).whenComplete((answer, error) -> class_310.method_1551().execute(() -> {
            asking--;
            if (BOOK.byId(friend.id) != null && friend.name.equals(asked)) {
               if (error == null && answer != null && answer.lookup() != dev.purxiy.friends.FriendsHelper_K.e.FAILED) {
                  failedAt.remove(friend.id);
                  if (answer.lookup() == dev.purxiy.friends.FriendsHelper_K.e.FOUND && answer.uuid() != null && answer.name() != null) {
                     BOOK.found(friend, answer.name(), answer.uuid());
                     dev.purxiy.friends.FriendsHelper_K dropped = BOOK.merge(friend);
                     if (dropped != null) {
                        dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Friends: {} and {} are the same account, kept one", asked, dropped.name);
                     }
                  } else {
                     friend.lookup = dev.purxiy.friends.FriendsHelper_K.e.UNKNOWN;
                  }

                  changed();
               } else {
                  friend.lookup = dev.purxiy.friends.FriendsHelper_K.e.FAILED;
                  failedAt.put(friend.id, System.currentTimeMillis());
               }
            } else {
               failedAt.remove(friend.id);
            }
         }));
   }

   private static Map<dev.purxiy.friends.FriendsHelper_K, FriendsFriends2.i> presence(class_310 mc, long now) {
      class_634 connection = mc.method_1562();
      if (!BOOK.isEmpty() && mc.field_1687 != null && mc.field_1724 != null && connection != null) {
         Map<dev.purxiy.friends.FriendsHelper_K, FriendsFriends2.i> next = new IdentityHashMap<>();
         String place = place(mc);
         UUID self = mc.field_1724.method_5667();

         for (class_640 info : connection.method_2880()) {
            GameProfile profile = info.method_2966();
            if (!profile.id().equals(self)) {
               dev.purxiy.friends.FriendsHelper_K friend = BOOK.find(profile.id(), profile.name());
               if (friend != null) {
                  learn(friend, profile);
                  next.put(friend, new FriendsFriends2.i(FriendsFriends2.f.ONLINE, 0.0F, info));
                  seen(friend, now, place);
               }
            }
         }

         for (class_742 player : mc.field_1687.method_18456()) {
            if (player != mc.field_1724) {
               GameProfile profile = player.method_7334();
               dev.purxiy.friends.FriendsHelper_K friend = BOOK.find(profile.id(), profile.name());
               if (friend != null) {
                  FriendsFriends2.i listed = next.get(friend);
                  next.put(
                     friend, new FriendsFriends2.i(FriendsFriends2.f.NEARBY, mc.field_1724.method_5739(player), listed != null ? listed.info() : connection.method_2871(profile.id()))
                  );
                  seen(friend, now, place);
               }
            }
         }

         return next;
      } else {
         return Map.of();
      }
   }

   private static void learn(dev.purxiy.friends.FriendsHelper_K friend, GameProfile profile) {
      if (profile.id().version() == 4) {
         if (friend.kind == dev.purxiy.friends.FriendsHelper_K.i.PLAYER && friend.uuid == null && friend.name.equalsIgnoreCase(profile.name())) {
            BOOK.found(friend, profile.name(), profile.id());
            failedAt.remove(friend.id);
            changed();
         } else if (BOOK.renamed(friend, profile.id(), profile.name())) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Friends: {} renamed to {}", friend.id, profile.name());
            changed();
         }
      }
   }

   private static void seen(dev.purxiy.friends.FriendsHelper_K friend, long now, String place) {
      if (now - friend.seen > 5000L || !place.equals(friend.place)) {
         friend.seen = now;
         friend.place = place;
         seenDirty = true;
      }
   }

   static String place(class_310 mc) {
      class_1132 server = mc.method_1576();
      class_642 remote = mc.method_1558();
      if (server != null) {
         return server.method_27728().method_150();
      } else if (remote == null) {
         return "Minecraft";
      } else {
         boolean named = remote.field_3752 != null && !remote.field_3752.isBlank() && !remote.field_3752.equals("Minecraft Server");
         return named ? remote.field_3752 : remote.field_3761;
      }
   }

   @Nullable
   private static GameProfile profile(class_11891 mannequin) {
      class_9296 profile = (class_9296)mannequin.method_58694(class_9334.field_49617);
      if (profile == null) {
         return null;
      } else {
         Optional<String> name = profile.method_73317();
         return name.<GameProfile>map(n -> new GameProfile(profile.method_73313().id(), n)).orElse(null);
      }
   }

   public static void dev(String argument) {
      String[] parts = argument.split(";");
      String var2 = parts[0];
      switch (var2) {
         case "add":
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Friends: add {} -> {}", parts[1], addPlayer(parts[1]));
            break;
         case "remove":
            dev.purxiy.friends.FriendsHelper_K friendx = BOOK.named(dev.purxiy.friends.FriendsHelper_K.i.PLAYER, parts[1]);
            if (friendx == null) {
               friendx = BOOK.named(dev.purxiy.friends.FriendsHelper_K.i.PURXIY, FriendsTypeAUsernameFirst.clean(parts[1], true));
            }

            if (friendx != null) {
               remove(friendx);
            }
            break;
         case "clear":
            BOOK.clear();
            changed();
            break;
         case "list":
            for (dev.purxiy.friends.FriendsHelper_K friendxx : BOOK.all()) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                  .info(
                     "Friends: {} {} lookup {} accounts {} seen {} at {} -> {}",
                     new Object[]{
                        friendxx.kind, friendxx.label(), friendxx.lookup, friendxx.accounts, friendxx.seen, friendxx.place, presence(friendxx).state()
                     }
                  );
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Friends: {} in all, me {}", BOOK.size(), me.username);
            break;
         case "seen":
            dev.purxiy.friends.FriendsHelper_K friend = BOOK.named(dev.purxiy.friends.FriendsHelper_K.i.PLAYER, parts[1]);
            if (friend != null) {
               friend.seen = System.currentTimeMillis() - (long)(Double.parseDouble(parts[2]) * 60000.0);
               friend.place = parts.length > 3 ? parts[3] : null;
               changed();
            }
            break;
         case "presence":
            if (parts[1].equals("clear")) {
               devPresence.clear();
            } else {
               FriendsFriends2.f state = FriendsFriends2.f.valueOf(parts[2].toUpperCase(Locale.ROOT));
               devPresence.put(dev.purxiy.friends.FriendsHelper_K.key(parts[1]), new FriendsFriends2.i(state, parts.length > 3 ? Float.parseFloat(parts[3]) : 0.0F, null));
            }
            break;
         case "save":
            save();
            break;
         case "middle":
            try {
               Method pick = class_310.class.getDeclaredMethod("pickBlock");
               pick.setAccessible(true);
               pick.invoke(class_310.method_1551());
            } catch (ReflectiveOperationException var6) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Friends: no pick to make: {}", var6.toString());
            }
            break;
         default:
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Unknown friends step {}", argument);
      }
   }

   public static enum f {
      NEARBY,
      ONLINE,
      OFFLINE;
   }

   public static record i(FriendsFriends2.f state, float distance, @Nullable class_640 info) {
      static final FriendsFriends2.i AWAY = new FriendsFriends2.i(FriendsFriends2.f.OFFLINE, 0.0F, null);
   }

   public static record k(@Nullable dev.purxiy.friends.FriendsHelper_K friend, @Nullable String problem, boolean existed) {
   }
}
