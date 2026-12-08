package dev.purxiy.friends;

import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class FriendsTypeAUsernameFirst {
   private static final Pattern MINECRAFT = Pattern.compile("[.*]?[A-Za-z0-9_]{2,16}");
   private static final Pattern USERNAME = Pattern.compile("[A-Za-z0-9_]{3,16}");

   private FriendsTypeAUsernameFirst() {
   }

   public static String clean(String typed, boolean username) {
      String clean = typed.strip();
      if (username && clean.startsWith("@")) {
         clean = clean.substring(1).strip();
      }

      return clean;
   }

   public static boolean minecraft(String name) {
      return name.length() <= 16 && MINECRAFT.matcher(name).matches();
   }

   public static boolean username(String name) {
      return USERNAME.matcher(name).matches();
   }

   @Nullable
   public static String minecraftProblem(String name) {
      if (name.isEmpty()) {
         return "Type a Minecraft name first";
      } else if (name.length() > 16) {
         return "Minecraft names are at most 16 characters";
      } else {
         return minecraft(name) ? null : "Minecraft names are letters, digits and _ only";
      }
   }

   @Nullable
   public static String usernameProblem(String name) {
      if (name.isEmpty()) {
         return "Type a username first";
      } else if (name.length() >= 3 && name.length() <= 16) {
         return username(name) ? null : "Usernames are letters, digits and _ only";
      } else {
         return "Usernames are 3 to 16 characters";
      }
   }
}
