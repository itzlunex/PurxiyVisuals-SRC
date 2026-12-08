package dev.purxiy.stats;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import javax.annotation.Nullable;

public final class StatsHelper_Y {
   @Nullable
   private static Supplier<class_8685> lookup;
   @Nullable
   private static UUID lookupFor;

   private StatsHelper_Y() {
   }

   @Nullable
   public static class_8685 skin() {
      class_8685 skin = plain();
      return skin == null ? null : MixinListener_YR.dress(skin);
   }

   @Nullable
   private static class_8685 plain() {
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 != null) {
         return mc.field_1724.method_52814();
      } else {
         UUID id = mc.method_1548().method_44717();
         if (lookup == null || !id.equals(lookupFor)) {
            lookup = mc.method_1582().method_73544(mc.method_53462(), false);
            lookupFor = id;
         }

         return lookup.get();
      }
   }

   @Nullable
   static GpuTextureView view(@Nullable class_2960 id) {
      if (id == null) {
         return null;
      } else {
         try {
            class_1044 texture = class_310.method_1551().method_1531().method_4619(id);
            return texture.method_71659();
         } catch (IllegalStateException var2) {
            return null;
         }
      }
   }

   static class_12137 pixels() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
   }

   static class_12137 capeSampler(class_8685 skin) {
      return dev.purxiy.loader.fabric.bridge.MixinListener_P.capeSampler(skin);
   }

   public static boolean face(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float size, float radius, int tint) {
      if (dev.purxiy.core.module.ModuleRegistry.PROFILE.photoPortrait() && dev.purxiy.core.image.ImageLoader.draw(c, x, y, size, radius, tint)) {
         return true;
      } else {
         class_8685 skin = plain();
         GpuTextureView view = skin == null ? null : view(skin.comp_1626().comp_3627());
         if (view == null) {
            return false;
         } else {
            class_12137 sampler = pixels();
            c.image(view, sampler, false, x, y, size, size, 0.125F, 0.125F, 0.25F, 0.25F, radius, tint);
            c.image(view, sampler, false, x, y, size, size, 0.625F, 0.125F, 0.75F, 0.25F, radius, tint);
            return true;
         }
      }
   }
}
