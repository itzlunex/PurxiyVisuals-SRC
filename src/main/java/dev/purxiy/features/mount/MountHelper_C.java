package dev.purxiy.features.mount;

public sealed interface MountHelper_C permits MountHelper_C.n, MountHelper_C.q, MountHelper_C.j, MountHelper_C.h, MountHelper_C.o, MountHelper_C.y, MountHelper_C.v, MountHelper_C.b, MountHelper_C.u, MountHelper_C.z {
   public static record b(MountISO885916.Inner_q s) implements MountHelper_C {
      public MountISO885916.Inner_q mode() {
         return this.s;
      }
   }

   public static record h() implements MountHelper_C {
   }

   public static record j() implements MountHelper_C {
   }

   public static record n() implements MountHelper_C {
   }

   public static record o() implements MountHelper_C {
   }

   public static record q() implements MountHelper_C {
   }

   public static record u(float H) implements MountHelper_C {
      public float level() {
         return this.H;
      }
   }

   public static record v(boolean V) implements MountHelper_C {
      public boolean on() {
         return this.V;
      }
   }

   public static record y(long H) implements MountHelper_C {
      public long positionMs() {
         return this.H;
      }
   }

   public static record z(boolean e) implements MountHelper_C {
      public boolean muted() {
         return this.e;
      }
   }
}
