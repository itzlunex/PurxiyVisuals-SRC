package dev.purxiy.friends;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.annotation.Nullable;

public final class FriendsHelper_K {
   public final String id;
   public final FriendsHelper_K.i kind;
   public final long added;
   String name;
   @Nullable
   UUID uuid;
   final List<FriendsHelper_K.s> accounts = new ArrayList<>();
   FriendsHelper_K.e lookup = FriendsHelper_K.e.PENDING;
   boolean gone;
   long seen;
   @Nullable
   String place;

   FriendsHelper_K(String id, FriendsHelper_K.i kind, String name, long added) {
      this.id = id;
      this.kind = kind;
      this.name = name;
      this.added = added;
   }

   public String name() {
      return this.name;
   }

   public String label() {
      return this.kind == FriendsHelper_K.i.PURXIY ? "@" + this.name : this.name;
   }

   @Nullable
   public UUID uuid() {
      return this.uuid;
   }

   public List<FriendsHelper_K.s> accounts() {
      return List.copyOf(this.accounts);
   }

   public FriendsHelper_K.e lookup() {
      return this.lookup;
   }

   public boolean gone() {
      return this.gone;
   }

   public long seen() {
      return this.seen;
   }

   @Nullable
   public String place() {
      return this.place;
   }

   @Nullable
   UUID accountOf(String minecraftName) {
      if (this.kind == FriendsHelper_K.i.PLAYER) {
         return this.name.equalsIgnoreCase(minecraftName) ? this.uuid : null;
      } else {
         for (FriendsHelper_K.s account : this.accounts) {
            if (account.name().equalsIgnoreCase(minecraftName)) {
               return account.uuid();
            }
         }

         return null;
      }
   }

   @Nullable
   public String minecraftName() {
      if (this.kind == FriendsHelper_K.i.PLAYER) {
         return this.name;
      } else {
         return this.accounts.isEmpty() ? null : this.accounts.getFirst().name();
      }
   }

   @Nullable
   public UUID minecraftId() {
      if (this.kind == FriendsHelper_K.i.PLAYER) {
         return this.uuid;
      } else {
         return this.accounts.isEmpty() ? null : this.accounts.getFirst().uuid();
      }
   }

   static String key(String name) {
      return name.toLowerCase(Locale.ROOT);
   }

   @Override
   public String toString() {
      return this.label() + (this.uuid != null ? " (" + this.uuid + ")" : "");
   }

   public static enum e {
      PENDING,
      FOUND,
      UNKNOWN,
      FAILED;
   }

   public static enum i {
      PLAYER,
      PURXIY;
   }

   public static record s(UUID uuid, String name) {
   }
}
