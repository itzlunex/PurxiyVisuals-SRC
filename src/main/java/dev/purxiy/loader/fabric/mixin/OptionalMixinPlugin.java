package dev.purxiy.loader.fabric.mixin;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class OptionalMixinPlugin implements IMixinConfigPlugin {
   private static final Map<String, String> OPTIONAL_TARGETS = Map.of(
      "dev.purxiy.loader.fabric.mixin.PlaceSodiumCloneMixin",
      "net/caffeinemc/mods/sodium/client/world/cloned/ClonedChunkSection",
      "dev.purxiy.loader.fabric.mixin.PlaceSodiumSectionMixin",
      "net/caffeinemc/mods/sodium/client/render/chunk/RenderSection",
      "dev.purxiy.loader.fabric.mixin.PorscheNaturalBlurMixin",
      "net/natural/motionblur/ShaderManager"
   );

   @Override
   public void onLoad(String mixinPackage) {
   }

   @Override
   public String getRefMapperConfig() {
      return null;
   }

   @Override
   public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
      String requiredClass = OPTIONAL_TARGETS.get(mixinClassName);
      if (requiredClass == null) {
         return true;
      } else {
         return OptionalMixinPlugin.class.getClassLoader().getResource(requiredClass + ".class") != null;
      }
   }

   @Override
   public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
   }

   @Override
   public List<String> getMixins() {
      return null;
   }

   @Override
   public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
   }

   @Override
   public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
   }
}
