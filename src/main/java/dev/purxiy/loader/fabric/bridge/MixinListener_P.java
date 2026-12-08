package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_630;
import net.minecraft.class_8685;
import org.joml.Matrix4f;

public final class MixinListener_P {
   public static final int HEAD = 0;
   public static final int BODY = 1;
   public static final int RIGHT_ARM = 2;
   public static final int LEFT_ARM = 3;
   public static final int RIGHT_LEG = 4;
   public static final int LEFT_LEG = 5;
   public static final float[][] PIVOT = new float[][]{
      {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {-5.0F, 2.0F, 0.0F}, {5.0F, 2.0F, 0.0F}, {-1.9F, 12.0F, 0.0F}, {1.9F, 12.0F, 0.0F}
   };
   private static final MixinListener_Y1.x<MixinListener_P.a> sculpted = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<Supplier<class_8685>> profile = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<MixinListener_P.x> models = MixinListener_Y1.x.create();
   private static UUID lookupFor;
   private static Supplier<class_8685> lookup;

   private MixinListener_P() {
   }

   public static AutoCloseable sculpted(MixinListener_P.a skin) {
      return sculpted.subscribe(0, skin);
   }

   public static AutoCloseable profile(Supplier<class_8685> skin) {
      return profile.subscribe(0, skin);
   }

   public static AutoCloseable model(MixinListener_P.x model) {
      return models.subscribe(0, model);
   }

   public static MixinListener_P.e layers(class_8685 skin) {
      return models.invoke(model -> model.body(skin), null);
   }

   public static int triangles(ByteBuffer out, MixinListener_P.e body, int part, Matrix4f pose) {
      return models.invoke(model -> model.triangles(out, body, part, pose), 0);
   }

   public static void build(Matrix4f pose, int part) {
      models.invoke(model -> {
         model.build(pose, part);
         return null;
      }, null);
   }

   public static float yourHeight() {
      return models.invoke(MixinListener_P.x::height, 1.0F);
   }

   public static float bodyWidth() {
      return models.invoke(MixinListener_P.x::width, 1.0F);
   }

   public static float armSpread() {
      return models.invoke(MixinListener_P.x::armSpread, 1.0F);
   }

   public static class_8685 skin() {
      return MixinListener_YR.dress(ownSkin());
   }

   public static GpuTextureView view(class_2960 id) {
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

   public static class_12137 pixels() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
   }

   public static class_12137 capeSampler(class_8685 skin) {
      return MixinListener_YR.wears(skin) ? MixinListener_YR.sampler() : pixels();
   }

   public static float[] bounds(class_630 part) {
      return sculpted.invoke(value -> value.bounds(part), null);
   }

   public static int accent() {
      return sculpted.invoke(MixinListener_P.a::accent, 0);
   }

   public static class_8685 profile() {
      return profile.invoke(Supplier::get, null);
   }

   public static class_8685 ownSkin() {
      class_310 client = class_310.method_1551();
      if (client.field_1724 != null) {
         return client.field_1724.method_52814();
      } else {
         UUID account = client.method_1548().method_44717();
         if (lookup == null || !account.equals(lookupFor)) {
            lookup = client.method_1582().method_73544(client.method_53462(), false);
            lookupFor = account;
         }

         return lookup.get();
      }
   }

   public interface a {
      float[] bounds(class_630 var1);

      int accent();
   }

   public static record e(class_8685 skin, boolean fullModel, boolean rigidHead, float[][] pivots, float[] headBounds) {
      public e(class_8685 skin, boolean fullModel, boolean rigidHead, float[][] pivots, float[] headBounds) {
         pivots = copy(pivots);
         headBounds = headBounds == null ? null : (float[])headBounds.clone();
         this.skin = skin;
         this.fullModel = fullModel;
         this.rigidHead = rigidHead;
         this.pivots = pivots;
         this.headBounds = headBounds;
      }

      public float[][] pivots() {
         return copy(this.pivots);
      }

      public float[] headBounds() {
         return this.headBounds == null ? null : (float[])this.headBounds.clone();
      }

      private static float[][] copy(float[][] value) {
         return Arrays.stream(value).map(rec$ -> (float[])((float[])rec$).clone()).toArray(float[][]::new);
      }
   }

   public interface x {
      MixinListener_P.e body(class_8685 var1);

      int triangles(ByteBuffer var1, MixinListener_P.e var2, int var3, Matrix4f var4);

      void build(Matrix4f var1, int var2);

      float height();

      float width();

      float armSpread();
   }
}
