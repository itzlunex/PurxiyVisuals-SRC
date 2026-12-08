package dev.purxiy.friends;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.gfx.GfxAlphaDepth;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_9296;
import javax.annotation.Nullable;

public final class FriendsHelper_M {
   private static final Map<String, class_9296> PROFILES = new HashMap<>();

   private FriendsHelper_M() {
   }

   public static boolean draw(GfxAlphaDepth c, FriendsHelper_K friend, float x, float y, float size, float radius, int tint) {
      GpuTextureView view = view(friend);
      if (view == null) {
         return false;
      } else {
         face(c, view, x, y, size, radius, tint);
         return true;
      }
   }

   public static boolean draw(GfxAlphaDepth c, GameProfile profile, float x, float y, float size, float radius, int tint) {
      class_634 connection = class_310.method_1551().method_1562();
      class_640 info = connection == null ? null : connection.method_2871(profile.id());
      GpuTextureView view = info == null ? null : texture(info.method_52810().comp_1626().comp_3627());
      if (view == null) {
         return false;
      } else {
         face(c, view, x, y, size, radius, tint);
         return true;
      }
   }

   private static void face(GfxAlphaDepth c, GpuTextureView view, float x, float y, float size, float radius, int tint) {
      class_12137 sampler = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      c.image(view, sampler, false, x, y, size, size, 0.125F, 0.125F, 0.25F, 0.25F, radius, tint);
      c.image(view, sampler, false, x, y, size, size, 0.625F, 0.125F, 0.75F, 0.25F, radius, tint);
   }

   public static boolean ready(FriendsHelper_K friend) {
      if (FriendsFriends2.presence(friend).info() != null) {
         return true;
      } else {
         class_9296 profile = profile(friend);
         return profile != null && class_310.method_1551().method_73362().method_74320(profile).isDone();
      }
   }

   @Nullable
   private static GpuTextureView view(FriendsHelper_K friend) {
      class_640 info = FriendsFriends2.presence(friend).info();
      if (info != null) {
         GpuTextureView view = texture(info.method_52810().comp_1626().comp_3627());
         if (view != null) {
            return view;
         }
      }

      class_9296 profile = profile(friend);
      return profile == null ? null : class_310.method_1551().method_73362().method_73495(profile).method_74051();
   }

   @Nullable
   private static class_9296 profile(FriendsHelper_K friend) {
      UUID id = friend.minecraftId();
      if (id == null) {
         return null;
      } else {
         String key = id.toString();
         class_9296 profile = PROFILES.get(key);
         if (profile == null) {
            if (PROFILES.size() > 256) {
               PROFILES.clear();
            }

            profile = class_9296.method_73312(id);
            PROFILES.put(key, profile);
         }

         return profile;
      }
   }

   @Nullable
   private static GpuTextureView texture(@Nullable class_2960 id) {
      if (id == null) {
         return null;
      } else {
         try {
            return class_310.method_1551().method_1531().method_4619(id).method_71659();
         } catch (IllegalStateException var2) {
            return null;
         }
      }
   }
}
