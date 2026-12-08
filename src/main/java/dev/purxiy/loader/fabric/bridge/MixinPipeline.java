package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.purxiy.loader.fabric.mixin.VisualPipelineAccess;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_10141;
import net.minecraft.class_10865;
import net.minecraft.class_10867;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5944;

public final class MixinPipeline {
   private MixinPipeline() {
   }

   public static void release(RenderPipeline pipeline) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Pipeline disposal requires render owner thread");
      } else {
         GpuDevice device = RenderSystem.getDevice();
         if (!(device instanceof class_10865)) {
            throw new IllegalStateException("Private visual pipeline cleanup requires the supported OpenGL backend");
         } else {
            class_10867 compiled = ((VisualPipelineAccess)device).purxiy$programs().remove(pipeline);
            if (compiled != null && compiled.comp_3802() != null && compiled.comp_3802() != class_5944.field_57864) {
               compiled.comp_3802().close();
            }
         }
      }
   }

   private static boolean includes(Set<class_2960> resources, class_2960 shader) {
      return resources.contains(shader.method_45136("shaders/" + shader.method_12832() + ".vsh"))
         || resources.contains(shader.method_45136("shaders/" + shader.method_12832() + ".fsh"));
   }

   public static void releaseShaders(Set<class_2960> removed, Set<class_2960> retained) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Shader disposal owner thread");
      } else {
         Map<?, class_10141> shaders = ((VisualPipelineAccess)RenderSystem.getDevice()).purxiy$shaders();
         Iterator<? extends Entry<?, class_10141>> entries = shaders.entrySet().iterator();

         while (entries.hasNext()) {
            class_10141 shader = entries.next().getValue();
            if (shader != class_10141.field_57880 && includes(removed, shader.method_62881()) && !includes(retained, shader.method_62881())) {
               entries.remove();
               shader.close();
            }
         }
      }
   }

   public static int cachedShaders(Set<class_2960> resources) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Shader inspection owner thread");
      } else {
         return (int)((VisualPipelineAccess)RenderSystem.getDevice())
            .purxiy$shaders()
            .values()
            .stream()
            .filter(shader -> shader != class_10141.field_57880 && includes(resources, shader.method_62881()))
            .count();
      }
   }
}
