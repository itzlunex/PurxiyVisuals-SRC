package dev.purxiy.loader.security;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

public final class ModuleSpec {
   public static final int API_VERSION = 1;
   private final String id;
   private final String build;
   private final String entrypoint;
   private final List<String> packages;
   private final Instant expiresAt;

   public ModuleSpec(String var1, String var2, String var3, List<String> var4, Instant var5) {
      this.id = Objects.requireNonNull(var1, "id");
      this.build = Objects.requireNonNull(var2, "build");
      this.entrypoint = Objects.requireNonNull(var3, "entrypoint");
      this.packages = List.copyOf(Objects.requireNonNull(var4, "packages"));
      this.expiresAt = Objects.requireNonNull(var5, "expiresAt");
   }

   public boolean owns(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (String var3 : this.packages) {
            if (var1.startsWith(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public String id() {
      return this.id;
   }

   public String build() {
      return this.build;
   }

   public String entrypoint() {
      return this.entrypoint;
   }

   public List<String> packages() {
      return this.packages;
   }

   public Instant expiresAt() {
      return this.expiresAt;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ModuleSpec var2)
            ? false
            : this.id.equals(var2.id)
               && this.build.equals(var2.build)
               && this.entrypoint.equals(var2.entrypoint)
               && this.packages.equals(var2.packages)
               && this.expiresAt.equals(var2.expiresAt);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.id, this.build, this.entrypoint, this.packages, this.expiresAt);
   }

   @Override
   public String toString() {
      return "ModuleSpec[id=" + this.id + ", build=" + this.build + ", entrypoint=" + this.entrypoint + "]";
   }
}
