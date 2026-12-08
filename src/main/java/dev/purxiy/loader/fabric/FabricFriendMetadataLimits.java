package dev.purxiy.loader.fabric;

import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import net.minecraft.class_310;

public final class FabricFriendMetadataLimits {
   private static Set<UUID> friendIds = Set.of();
   private static Set<String> friendNames = Set.of();
   private static UnaryOperator<String> names;
   private static long friendsGeneration;
   private static long namesGeneration;
   private static boolean friendsOwned;

   private FabricFriendMetadataLimits() {
   }

   public static boolean friend(UUID id, String name) {
      owner();
      return id != null && friendIds.contains(id) || name != null && friendNames.contains(name.toLowerCase(Locale.ROOT));
   }

   public static String shown(String value) {
      owner();
      UnaryOperator<String> policy = names;
      return policy == null ? value : Objects.requireNonNull(policy.apply(value));
   }

   public static AutoCloseable friendSnapshot(Set<UUID> ids, Set<String> players) {
      owner();
      if (friendsOwned) {
         throw new IllegalStateException("Friend metadata already owned");
      } else if (ids.size() <= 2048 && players.size() <= 2048 && !players.stream().anyMatch(value -> value == null || value.length() > 64)) {
         friendIds = Set.copyOf(ids);
         friendNames = players.stream().map(value -> value.toLowerCase(Locale.ROOT)).collect(Collectors.toUnmodifiableSet());
         friendsOwned = true;
         long generation = ++friendsGeneration;
         return () -> {
            owner();
            if (generation == friendsGeneration) {
               friendIds = Set.of();
               friendNames = Set.of();
               friendsOwned = false;
               friendsGeneration++;
            }
         };
      } else {
         throw new IllegalArgumentException("Friend metadata limits");
      }
   }

   public static AutoCloseable namePolicy(UnaryOperator<String> policy) {
      owner();
      if (names != null) {
         throw new IllegalStateException("Name policy already owned");
      } else {
         names = Objects.requireNonNull(policy);
         long generation = ++namesGeneration;
         return () -> {
            owner();
            if (generation == namesGeneration) {
               names = null;
               namesGeneration++;
            }
         };
      }
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Player metadata requires owner thread");
      }
   }
}
