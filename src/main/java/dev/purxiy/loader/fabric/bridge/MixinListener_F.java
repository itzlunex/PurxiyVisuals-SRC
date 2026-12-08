package dev.purxiy.loader.fabric.bridge;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5223;
import net.minecraft.class_5224;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_9296;
import net.minecraft.class_5225.class_5231;
import net.minecraft.class_5348.class_5245;
import net.minecraft.class_5348.class_5246;

public final class MixinListener_F {
   private static final ReentrantReadWriteLock lifetime = new ReentrantReadWriteLock();
   private static MixinListener_F.z handler;
   private static int epoch;
   private static long sequence;

   private MixinListener_F() {
   }

   public static AutoCloseable install(MixinListener_F.z next) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Nick owner thread required");
      } else {
         WriteLock lock = lifetime.writeLock();
         lock.lock();

         AutoCloseable var4;
         try {
            if (handler != null) {
               throw new IllegalStateException("Nick contract already owned");
            }

            handler = Objects.requireNonNull(next);
            epoch += 1000003;
            long identity = ++sequence;
            var4 = () -> {
               if (!class_310.method_1551().method_18854()) {
                  throw new IllegalStateException("Nick owner thread required");
               } else {
                  WriteLock close = lifetime.writeLock();
                  close.lock();

                  try {
                     if (sequence == identity) {
                        handler = null;
                        epoch += 1000003;
                     }
                  } finally {
                     close.unlock();
                  }
               }
            };
         } finally {
            lock.unlock();
         }

         return var4;
      }
   }

   private static <T> T call(Function<MixinListener_F.z, T> action, Supplier<T> absent) {
      ReadLock lock = lifetime.readLock();
      lock.lock();

      Object failure;
      try {
         failure = handler == null ? absent.get() : action.apply(handler);
      } catch (LinkageError | AssertionError | Exception var7) {
         throw new IllegalStateException("Nickname presentation failed");
      } finally {
         lock.unlock();
      }

      return (T)failure;
   }

   public static boolean active() {
      return call(MixinListener_F.z::active, () -> false);
   }

   public static int generation() {
      return call(value -> epoch + value.generation(), () -> epoch);
   }

   public static void meet(GameProfile profile) {
      call(value -> {
         value.meet(profile);
         return null;
      }, () -> null);
   }

   public static void playersChanged() {
      call(value -> {
         value.playersChanged();
         return null;
      }, () -> null);
   }

   public static List<String> knownNames() {
      return call(value -> List.copyOf(value.knownNames()), List::of);
   }

   public static boolean hideSkin(GameProfile profile) {
      return call(value -> value.hideSkin(profile), () -> false);
   }

   public static boolean hideSkin(class_9296 profile) {
      return call(value -> value.hideSkin(profile), () -> false);
   }

   public static class_5481 sequence(class_5481 original) {
      return (class_5481)(!(original instanceof MixinListener_F.u) && active() ? new MixinListener_F.q(original) : original);
   }

   public static class_5348 text(class_5348 original) {
      return original instanceof MixinListener_F.u ? original : call(value -> new MixinListener_F.p(value.text(original)), () -> original);
   }

   public static float width(String text, class_5231 widths) {
      return call(value -> value.width(text, widths), () -> rawWidth(class_5348.method_29430(text), widths));
   }

   public static float width(class_5348 text, class_5231 widths) {
      return call(value -> value.width(text, widths), () -> rawWidth(text, widths));
   }

   private static float rawWidth(class_5348 text, class_5231 widths) {
      float[] width = new float[]{0.0F};
      class_5223.method_27476(text, class_2583.field_24360, (index, style, cp) -> {
         width[0] += widths.getWidth(cp, style);
         return true;
      });
      return width[0];
   }

   public static boolean iterate(String text, class_2583 style, class_5224 sink) {
      return call(value -> value.iterate(text, style, sink), () -> class_5223.method_27479(text, style, sink));
   }

   public static String plain(String text) {
      return call(value -> value.plain(text), () -> text);
   }

   public static class_5481 snapshot(class_5481 source) {
      ArrayList<MixinListener_F.y> glyphs = new ArrayList<>();
      source.accept((index, style, cp) -> {
         if (glyphs.size() >= 32768) {
            throw new IllegalArgumentException("Nickname text is too long");
         } else {
            glyphs.add(new MixinListener_F.y(index, style, cp));
            return true;
         }
      });
      return new MixinListener_F.g(List.copyOf(glyphs));
   }

   private static record g(List<MixinListener_F.y> glyphs) implements class_5481, MixinListener_F.u {
      public boolean accept(class_5224 sink) {
         for (MixinListener_F.y glyph : this.glyphs) {
            if (!sink.accept(glyph.index, glyph.style, glyph.cp)) {
               return false;
            }
         }

         return true;
      }
   }

   private static record p(class_5348 original) implements class_5348, MixinListener_F.u {
      public <T> Optional<T> method_27657(class_5245<T> visitor) {
         return this.original.method_27657(visitor);
      }

      public <T> Optional<T> method_27658(class_5246<T> visitor, class_2583 style) {
         return this.original.method_27658(visitor, style);
      }
   }

   private static record q(class_5481 original) implements class_5481, MixinListener_F.u {
      public boolean accept(class_5224 sink) {
         return MixinListener_F.call(value -> value.accept(this.original, sink), () -> this.original.accept(sink));
      }
   }

   public interface u {
   }

   public static final class x {
      private final String value;
      private final String suggestion;

      private x(String value, String suggestion) {
         this.value = value;
         this.suggestion = suggestion;
      }

      public String value() {
         return this.value;
      }

      public String suggestion() {
         return this.suggestion;
      }

      public static MixinListener_F.x of(String value, String suggestion) {
         return MixinListener_F.active() ? new MixinListener_F.x(value, suggestion) : null;
      }

      public class_5481 segment(class_5481 original, int offset) {
         return MixinListener_F.call(owner -> owner.segment(this, original, offset), () -> original);
      }

      public class_5481 segment(String text, int offset) {
         return this.segment(class_5481.method_30747(text, class_2583.field_24360), offset);
      }
   }

   private static record y(int index, class_2583 style, int cp) {
   }

   public interface z {
      boolean active();

      int generation();

      void meet(GameProfile var1);

      void playersChanged();

      List<String> knownNames();

      boolean hideSkin(GameProfile var1);

      boolean hideSkin(class_9296 var1);

      boolean accept(class_5481 var1, class_5224 var2);

      class_5348 text(class_5348 var1);

      float width(String var1, class_5231 var2);

      float width(class_5348 var1, class_5231 var2);

      boolean iterate(String var1, class_2583 var2, class_5224 var3);

      String plain(String var1);

      class_5481 segment(MixinListener_F.x var1, class_5481 var2, int var3);
   }
}
