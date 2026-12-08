package dev.purxiy.friends;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;

public final class FriendsHelper_O {
   private final List<FriendsHelper_K> friends = new ArrayList<>();
   private volatile Map<UUID, FriendsHelper_K> byId = Map.of();
   private volatile Map<String, FriendsHelper_K> byName = Map.of();
   private int generation;

   public List<FriendsHelper_K> all() {
      return Collections.unmodifiableList(this.friends);
   }

   public int size() {
      return this.friends.size();
   }

   public boolean isEmpty() {
      return this.friends.isEmpty();
   }

   public int generation() {
      return this.generation;
   }

   @Nullable
   public FriendsHelper_K find(@Nullable UUID id, @Nullable String name) {
      if (id != null) {
         FriendsHelper_K friend = this.byId.get(id);
         if (friend != null) {
            return friend;
         }
      }

      if (name != null && !name.isEmpty()) {
         FriendsHelper_K friend = this.byName.get(FriendsHelper_K.key(name));
         if (friend == null) {
            return null;
         } else {
            UUID known = friend.accountOf(name);
            return known != null && id != null && id.version() == 4 && !known.equals(id) ? null : friend;
         }
      } else {
         return null;
      }
   }

   public boolean matches(@Nullable UUID id, @Nullable String name) {
      return this.find(id, name) != null;
   }

   @Nullable
   public FriendsHelper_K named(FriendsHelper_K.i kind, String name) {
      for (FriendsHelper_K friend : this.friends) {
         if (friend.kind == kind && friend.name.equalsIgnoreCase(name)) {
            return friend;
         }
      }

      return null;
   }

   @Nullable
   public FriendsHelper_K byId(String id) {
      for (FriendsHelper_K friend : this.friends) {
         if (friend.id.equals(id)) {
            return friend;
         }
      }

      return null;
   }

   public void add(FriendsHelper_K friend) {
      this.insert(0, friend);
   }

   public void insert(int index, FriendsHelper_K friend) {
      if (!this.friends.contains(friend)) {
         this.friends.add(Math.max(0, Math.min(index, this.friends.size())), friend);
         this.changed();
      }
   }

   public int remove(FriendsHelper_K friend) {
      int index = this.friends.indexOf(friend);
      if (index >= 0) {
         this.friends.remove(index);
         this.changed();
      }

      return index;
   }

   public void clear() {
      this.friends.clear();
      this.changed();
   }

   public void changed() {
      Map<UUID, FriendsHelper_K> ids = new HashMap<>();
      Map<String, FriendsHelper_K> names = new HashMap<>();

      for (int i = this.friends.size() - 1; i >= 0; i--) {
         FriendsHelper_K friend = this.friends.get(i);
         if (friend.kind == FriendsHelper_K.i.PLAYER) {
            names.put(FriendsHelper_K.key(friend.name), friend);
            if (friend.uuid != null) {
               ids.put(friend.uuid, friend);
            }
         } else {
            for (FriendsHelper_K.s account : friend.accounts) {
               names.put(FriendsHelper_K.key(account.name()), friend);
               ids.put(account.uuid(), friend);
            }
         }
      }

      this.byId = Map.copyOf(ids);
      this.byName = Map.copyOf(names);
      this.generation++;
   }

   public void found(FriendsHelper_K friend, String name, UUID uuid) {
      friend.name = name;
      friend.uuid = uuid;
      friend.lookup = FriendsHelper_K.e.FOUND;
      this.changed();
   }

   public boolean renamed(FriendsHelper_K friend, UUID uuid, String name) {
      if (friend.kind == FriendsHelper_K.i.PLAYER) {
         if (uuid.equals(friend.uuid) && !friend.name.equals(name)) {
            friend.name = name;
            this.changed();
            return true;
         } else {
            return false;
         }
      } else {
         for (int i = 0; i < friend.accounts.size(); i++) {
            FriendsHelper_K.s account = friend.accounts.get(i);
            if (account.uuid().equals(uuid) && !account.name().equals(name)) {
               friend.accounts.set(i, new FriendsHelper_K.s(uuid, name));
               this.changed();
               return true;
            }
         }

         return false;
      }
   }

   public void accounts(FriendsHelper_K friend, List<FriendsHelper_K.s> accounts) {
      friend.accounts.clear();
      friend.accounts.addAll(accounts);
      friend.gone = false;
      this.changed();
   }

   @Nullable
   public FriendsHelper_K merge(FriendsHelper_K fresh) {
      if (fresh.kind == FriendsHelper_K.i.PLAYER && fresh.uuid != null) {
         for (FriendsHelper_K other : this.friends) {
            if (other != fresh && other.kind == FriendsHelper_K.i.PLAYER && fresh.uuid.equals(other.uuid)) {
               FriendsHelper_K kept = other.added <= fresh.added ? other : fresh;
               FriendsHelper_K dropped = kept == other ? fresh : other;
               kept.name = fresh.name;
               kept.lookup = FriendsHelper_K.e.FOUND;
               kept.seen = Math.max(kept.seen, dropped.seen);
               if (kept.place == null) {
                  kept.place = dropped.place;
               }

               this.remove(dropped);
               return dropped;
            }
         }

         return null;
      } else {
         return null;
      }
   }
}
