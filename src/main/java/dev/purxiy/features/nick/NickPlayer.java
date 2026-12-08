package dev.purxiy.features.nick;

import com.mojang.authlib.GameProfile;
import dev.purxiy.core.setting.SettingFrom;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5224;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_9296;
import net.minecraft.class_5225.class_5231;
import javax.annotation.Nullable;

public final class NickPlayer {
   static final String c;
   static final String k;
   private static final String Z;
   private static final Pattern V;
   private static final int E;
   private static volatile boolean U;
   private static volatile NickPlayer.Inner_b L;
   private static volatile boolean g;
   private static volatile int t;
   private static final Map<UUID, NickPlayer.q> f;
   private static final Set<UUID> x;
   private static final Map<String, Integer> I;
   private static int C;
   private static int w;
   private static NickHiderModule d;
   private static final Map<MixinListener_F.x, dev.purxiy.features.nick.NickHelper_Q> D;
   private static final String[] a;
   private static final String[] b;
   private static final long[] e;
   private static final Integer[] h;

   private NickPlayer() {
   }

   public static void init() {
      throw new IllegalStateException("Use scoped nickname lifecycle");
   }

   static void setEnabled(boolean var0) {
      U = var0;
      g = true;
      t++;
   }

   public static boolean active() {
      long var0 = 2180480202901L;
      long var2 = var0 ^ 6161332088517L;
      return U && M(var2).T != null;
   }

   @Nullable
   static NickISO885914 table() {
      long var0 = 54111650306114L;
      long var2 = var0 ^ 58651990298130L;
      return U ? M(var2).T : null;
   }

   public static int generation() {
      long var0 = 111550995174688L;
      long var2 = var0 ^ 106744429462384L;
      if (U) {
         M(var2);
      }

      return t;
   }

   public static void meet(@Nullable GameProfile var0) {
      long var1 = 99281366819549L;
      long var3 = var1 ^ 8890750498407L;
      long var5 = var1 ^ 46565993858992L;
      long var7 = var1 ^ 120666290711051L;
      class_310 var9 = class_310.method_1551();
      if (var0 != null && var9 != null && isRealPlayer(var0) && !C(var9, var0, var7)) {
         R(var0, var3);
         if (W(var5)) {
            g = true;
         }
      }
   }

   public static void playersChanged() {
      long var0 = 95899028624770L;
      long var2 = var0 ^ 43063365267695L;
      if (W(var2)) {
         g = true;
      }
   }

   private static boolean W(long var0) {
      boolean var2 = false;
      boolean var10000 = U;
      boolean var10001 = false;
      if (var0 > 0L) {
         if (true) {
            if (!U) {
               return false;
            }

            var10000 = d.l.enabled();
         }

         var10001 = false;
      }

      return var10001 ? var10000 : var10000;
   }

   public static List<String> knownNames() {
      TreeSet var0 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      class_310 var1 = class_310.method_1551();
      class_634 var2 = var1.method_1562();
      if (var2 != null) {
         for (class_640 var4 : var2.method_2880()) {
            if (isRealPlayer(var4.method_2966())) {
               var0.add(var4.method_2966().name());
            }
         }
      }

      for (NickPlayer.q var6 : f.values()) {
         var0.add(var6.name());
      }

      return new ArrayList<>(var0);
   }

   public static boolean hideSkin(@Nullable GameProfile var0) {
      long var1 = 9264280662075L;
      long var3 = var1 ^ 99481863556150L;
      return var0 != null && l(var0.id(), var3, var0.name());
   }

   public static boolean hideSkin(class_9296 var0) {
      long var1 = 68080275390864L;
      long var3 = var1 ^ 123129257688477L;
      GameProfile var5 = var0.method_73313();
      return l(var5.id(), var3, var0.method_73317().orElse(var5.name()));
   }

   private static boolean l(@Nullable UUID var0, @Nullable long var1, String var3) {
      long var4 = var1 ^ 95066109913693L;
      boolean var6 = false;
      if (!U) {
         return false;
      } else {
         NickPlayer.Inner_b var7 = M(var4);
         NickPlayer.Inner_b var10000 = var7;
         boolean var10001 = false;
         if (var1 >= 1L) {
            if (true) {
               boolean var8 = var7.isSelf(var0, var3);
               if (var1 < 0L) {
                  return var8;
               }

               if (var8) {
                  return var7.o;
               }

               var10000 = var7;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (!var10000.E) {
               return false;
            }

            var10000 = var7;
         }

         return var10000.isOther(var0, var3);
      }
   }

   private static NickPlayer.Inner_b M(long var0) {
      long var2;
      boolean var4;
      NickPlayer.Inner_b var5;
      label41: {
         var2 = var0 ^ 123424114598542L;
         var5 = L;
         var4 = false;
         boolean var10000 = g;
         if (!var4) {
            if (g) {
               break label41;
            }

            if (var4) {
               return var5;
            }

            var10000 = var5.stale();
         }

         if (!var10000) {
            return var5;
         }
      }

      class_310 var6 = class_310.method_1551();
      class_310 var8 = var6;
      boolean var10001 = var4;
      if (var0 >= 1L) {
         if (!var4) {
            if (var6 == null) {
               return var5;
            }

            var8 = var6;
         }

         var10001 = var4;
      }

      if (!var10001) {
         if (!var8.method_18854()) {
            return var5;
         }

         var8 = var6;
      }

      return P(var2, var8);
   }

   static void tick(class_310 var0) {
      long var1 = 134844722688170L;
      long var3 = var1 ^ 139375337170682L;
      int var5 = U ? M(var3).L : 0;
      if (var5 != w) {
         w = var5;
         var0.field_1705.method_1743().method_1817();
      }
   }

   private static NickPlayer.Inner_b P(long var0, class_310 var2) {
      long var3 = var0 ^ 35387669154741L;
      long var5 = var0 ^ 42316108685412L;
      long var7 = var0 ^ 69115253926495L;
      long var9 = (var0 ^ 99034610968165L) >>> 16;
      int var11 = (int)((var0 ^ 99034610968165L) << 48 >>> 48);
      boolean var14 = false;
      g = false;
      if (true) {
         if (U) {
            NickHiderModule var15 = d;
            class_746 var16 = var2.field_1724;
            class_634 var17 = var2.method_1562();
            HashSet var18 = new HashSet();
            HashSet var19 = new HashSet();
            var18.add(var2.method_1548().method_44717());
            var19.add(var2.method_1548().method_1676());
            if (var17 != null) {
               GameProfile var20 = var17.method_2879();
               var18.add(var20.id());
               var19.add(var20.name());
            }

            if (var16 != null) {
               var18.add(var16.method_7334().id());
               var19.add(var16.method_7334().name());
            }

            if (var17 != null) {
               for (class_640 var21 : var17.method_2880()) {
                  if (!var18.contains(var21.method_2966().id()) && isRealPlayer(var21.method_2966())) {
                     R(var21.method_2966(), var5);
                  }
               }
            }

            if (var2.field_1687 != null) {
               for (class_742 var31 : var2.field_1687.method_18456()) {
                  if (!var18.contains(var31.method_5667()) && isRealPlayer(var31.method_7334())) {
                     R(var31.method_7334(), var5);
                  }
               }
            }

            NickISO885914.Inner_r var30 = new NickISO885914.Inner_r();
            int var32 = 0;

            for (SettingFrom.c var23 : var15.S.get()) {
               String var24 = var23.from().strip();
               NickISO885913 var25 = NickISO885913.parse(var23.to());
               if (var24.length() >= 2 && !var25.isEmpty() && !var25.S.isBlank()) {
                  var30.add(var24, NickISO885914.v.of(var24, var25, 3));
                  var30.add(var25.S, NickISO885914.v.of(var25.S, null, 4));
                  var32++;
               }

               if (false) {
                  break;
               }
            }

            if (var15.g.enabled()) {
               Object var10001 = var15.E.get();
               char var10003 = (char)var11;
               String var54 = (String)var10001;
               int var56 = -935577660 - -4658;
               NickISO885913 var33 = l(var9, var10003, var54, "Purxiy");

               for (String var41 : (java.util.Collection<String>)var19) {
                  if (var41 != null && var41.length() >= 2) {
                     var30.add(var41, NickISO885914.v.of(var41, var33, 2));
                     var32++;
                  }

                  if (false) {
                     break;
                  }
               }

               for (String var26 : var15.R.get().split(a(-935577660 - -4656, 935577660 - 18050, (int)var0))) {
                  String var27 = var26.strip();
                  if (var27.length() >= 2) {
                     var30.add(var27, NickISO885914.v.of(var27, var33, 2));
                     var32++;
                  }

                  if (false) {
                     break;
                  }
               }

               for (UUID var43 : (java.util.Collection<UUID>)var18) {
                  var32 += Y(var30, var7, var43);
               }

               var30.add(var33.S, NickISO885914.v.of(var33.S, null, 4));
            }

            label165: {
               Object var10000 = var15;
               if (true) {
                  if (!var15.l.enabled()) {
                     break label165;
                  }

                  var10000 = var15.A.get();
               }

               var10000 = (String)var10000;
               int var53 = -935577660 - -4666;
               int var55 = 935577660 - 1065;
               int var57 = (int)var0;
               String var12 = "Player";
               String var13 = (String)var10000;
               String var34 = l(var9, (char)var11, var13, var12).L.strip();

               for (Entry var44 : f.entrySet()) {
                  NickPlayer.q var47 = (NickPlayer.q)var44.getValue();
                  String var48 = var47.name();
                  var10000 = var18;
                  if (true) {
                     if (var18.contains(var44.getKey())) {
                        continue;
                     }

                     var10000 = var19;
                  }

                  if (!((java.util.Collection<?>)var10000).contains(var48) || false) {
                     NickISO885913 var49 = var47.standIn(var34);
                     var30.add(var48, NickISO885914.v.of(var48, var49, 0));
                     var30.add(var49.S, NickISO885914.v.of(var49.S, null, 4));
                     var32 += 1 + w(var30, (UUID)var44.getKey(), var47, var3);
                     if (false) {
                        break;
                     }
                  }
               }
            }

            HashSet var35 = new HashSet();

            for (String var45 : (java.util.Collection<String>)var19) {
               if (var45 != null) {
                  var35.add(var45.toLowerCase(Locale.ROOT));
               }
            }

            t++;
            L = new NickPlayer.Inner_b(var32 > 0 ? var30.build() : null, var15, var16, var17, var18, var35);
            return L;
         }

         L = NickPlayer.Inner_b.u;
      }

      return L;
   }

   private static void R(GameProfile var0, long var1) {
      long var10001 = var1 ^ 49841083614978L;
      int var3 = (int)((var1 ^ 49841083614978L) >>> 48);
      int var4 = (int)((var1 ^ 49841083614978L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      NickPlayer.q var7 = f.get(var0.id());
      boolean var6 = false;
      NickPlayer.q var10000 = var7;
      if (!var6) {
         if (var7 == null) {
            if (!var6) {
               int var10 = f.size();
               if (var1 > 0L) {
                  short var12 = 27445;
                  long var10002 = 429405915367441059L ^ var1;
                  if (var10 >= 4096) {
                     Iterator var8 = f.entrySet().iterator();
                     Entry var9 = (Entry)var8.next();
                     var8.remove();
                     x.remove(var9.getKey());
                     d(((NickPlayer.q)var9.getValue()).name(), (char)var3, (short)var4, var5);
                  }

                  f.put(var0.id(), new NickPlayer.q(var0.name(), C++));
                  x.add(var0.id());
               }

               I.merge(var0.name().toLowerCase(Locale.ROOT), 1, Integer::sum);
            }

            if (!var6) {
               return;
            }
         }

         var10000 = var7;
      }

      if (!var6) {
         String var11 = var10000.name();
         if (var1 > 0L) {
            if (var11.equals(var0.name())) {
               return;
            }

            f.put(var0.id(), new NickPlayer.q(var0.name(), var7.number()));
            var11 = var7.name();
         }

         d(var11, (char)var3, (short)var4, var5);
         I.merge(var0.name().toLowerCase(Locale.ROOT), 1, Integer::sum);
      }
   }

   private static void d(String var0, char var1, short var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      long var6 = var4 ^ 117292157876075L;
      I.computeIfPresent(var0.toLowerCase(Locale.ROOT), (var2x, var3x) -> {
         boolean var4x = false;
         Integer var10000 = var3x;
         if (var6 >= 1L) {
            int var5 = var3x;
            byte var10001 = 1;
            if (var6 >= 0L) {
               if (var5 <= 1) {
                  return null;
               }

               var5 = var3x;
               var10001 = 1;
            }

            var10000 = var5 - var10001;
         }

         return var10000;
      });
   }

   private static boolean C(class_310 var0, GameProfile var1, long var2) {
      UUID var5 = var1.id();
      boolean var4 = false;
      class_634 var6 = var0.method_1562();
      boolean var10000 = var5.equals(var0.method_1548().method_44717());
      if (!var4) {
         label28:
         if (!var10000) {
            if (var6 != null) {
               var10000 = var5.equals(var6.method_2879().id());
               if (var4) {
                  return var10000;
               }

               if (var10000) {
                  break label28;
               }
            }

            if (var0.field_1724 != null) {
               var10000 = var5.equals(var0.field_1724.method_5667());
               if (var4) {
                  return var10000;
               }

               if (var10000) {
                  break label28;
               }
            }

            return false;
         }

         var10000 = true;
      }

      return var10000;
   }

   private static NickISO885913 l(long var0, char var2, String var3, String var4) {
      String var9 = null;
      long var5 = var0 << 16 | (long)var2 << 48 >>> 48;
      NickISO885913 var8 = NickISO885913.parse(var3);
      boolean var7 = false;
      NickISO885913 var10000 = var8;
      if (!var7) {
         label22: {
            if (!var8.isEmpty()) {
               if (var7) {
                  return var8;
               }

               var9 = var8.S;
               if (var2 < 0) {
                  break label22;
               }

               if (!var8.S.isBlank()) {
                  return var8;
               }
            }

            var9 = var4;
         }

         var10000 = NickISO885913.parse(var9);
      }

      return var10000;
   }

   private static int Y(NickISO885914.Inner_r var0, @Nullable long var1, UUID var3) {
      long var4 = var1 ^ 34030961271274L;
      return w(var0, var3, null, var4);
   }

   private static int w(NickISO885914.Inner_r var0, @Nullable UUID var1, @Nullable NickPlayer.q var2, long var3) {
      NickPlayer.q var10000 = null;
      boolean var5 = false;
      if (var1 != null && (var1.getMostSignificantBits() != 0L || var1.getLeastSignificantBits() != 0L)) {
         String var8;
         label35: {
            label34: {
               if (var2 != null) {
                  var10000 = var2;
                  if (false) {
                     break label34;
                  }

                  if (var2.O != null) {
                     var10000 = var2;
                     break label34;
                  }
               }

               var8 = var1.toString();
               break label35;
            }

            var8 = var10000.O;
         }

         String var6 = var8;
         String var7 = var2 != null && var2.q != null ? var2.q : var6.replace("-", "");
         if (var2 != null) {
            var2.O = var6;
            var2.q = var7;
         }

         var0.add(var6, NickISO885914.v.of(var6, NickISO885913.plain("00000000-0000-0000-0000-000000000000"), 1));
         var0.add(var7, NickISO885914.v.of(var7, NickISO885913.plain("00000000-0000-0000-0000-000000000000".replace("-", "")), 1));
         return 2;
      } else {
         return 0;
      }
   }

   public static boolean isRealPlayer(@Nullable GameProfile var0) {
      return var0 != null && var0.id() != null && var0.id().version() != 2 && var0.name() != null && V.matcher(var0.name()).matches();
   }

   public static void devMeet(UUID var0, String var1) {
      if (!f.containsKey(var0)) {
         f.put(var0, new NickPlayer.q(var1, C++));
         x.add(var0);
         I.merge(var1.toLowerCase(Locale.ROOT), 1, Integer::sum);
      }

      g = true;
   }

   static void install(NickHiderModule var0) {
      d = var0;
   }

   static void release() {
      setEnabled(false);
      L = NickPlayer.Inner_b.u;
      f.clear();
      x.clear();
      I.clear();
      D.clear();
      d = null;
      class_310.method_1551().field_1705.method_1743().method_1817();
   }

   static MixinListener_F.z handler() {
      return new MixinListener_F.z() {
         @Override
         public boolean active() {
            return NickPlayer.active();
         }

         @Override
         public int generation() {
            return NickPlayer.generation();
         }

         @Override
         public void meet(GameProfile var1) {
            NickPlayer.meet(var1);
         }

         @Override
         public void playersChanged() {
            NickPlayer.playersChanged();
         }

         @Override
         public List<String> knownNames() {
            return NickPlayer.knownNames();
         }

         @Override
         public boolean hideSkin(GameProfile var1) {
            return NickPlayer.hideSkin(var1);
         }

         @Override
         public boolean hideSkin(class_9296 var1) {
            return NickPlayer.hideSkin(var1);
         }

         @Override
         public boolean accept(class_5481 var1, class_5224 var2) {
            return NickListener_S.sequence(var1).accept(var2);
         }

         @Override
         public class_5348 text(class_5348 var1) {
            return NickListener_S.exportText(var1);
         }

         @Override
         public float width(String var1, class_5231 var2) {
            return NickListener_S.width(var1, var2);
         }

         @Override
         public float width(class_5348 var1, class_5231 var2) {
            return NickListener_S.width(var1, var2);
         }

         @Override
         public boolean iterate(String var1, class_2583 var2, class_5224 var3) {
            return NickListener_S.iterate(var1, var2, var3);
         }

         @Override
         public String plain(String var1) {
            return NickListener_S.plain(var1);
         }

         @Override
         public class_5481 segment(MixinListener_F.x var1, class_5481 var2, int var3) {
            dev.purxiy.features.nick.NickHelper_Q var4 = NickPlayer.D.computeIfAbsent(var1, var0 -> dev.purxiy.features.nick.NickHelper_Q.of(var0.value(), var0.suggestion()));
            return var4 == null ? var2 : dev.purxiy.loader.fabric.bridge.MixinListener_F.snapshot(var4.segment(var2, var3));
         }
      };
   }
   static {
      long var13 = 58500003639308L;
      String[] var11 = new String[10];
      int var9 = 0;
      String var8 = "iÏúe\u0085BQ³l\u0093xìÁ|ÎÒ\u0091È$ä»à\u009cÔ\u0014\rmz{WTí@ÂnA\u0093\nW\u0004\u001b¢\u001bà\u0016ðúã`\u0000çÈ{\u008e\u0080\nÆy\u0090\r®¨å·Ó\u0011Jz\u0097ª8DÀ°\n\u009c¤\u0095^~\u001d|t;\u0003¿H\u008b\u0006áIÈã¤\u0016$È?àÞ\u0095=¸4Û\u007füfyÛ¼\u0014n»Y\u0091\u009f¡\"Ð}-I¯º$®½\\Q\u0081¹\u0006q\u009eêtúJ\u0006\u0089oæq\u0006À\u001dZ+.gðK`\u0083<\u0095Q»\u0087»JÁÑÉ\u009d9\u001aÿ\u0013!\u0094\u001b\u001eU<$ö\u0001'\u0019mÅ§+8\u009c\u0080\u001aöTMåP\u0085\u009eVgY=Ï\u009eÎ5Ó5«_LboF~";
      int var10 = "iÏúe\u0085BQ³l\u0093xìÁ|ÎÒ\u0091È$ä»à\u009cÔ\u0014\rmz{WTí@ÂnA\u0093\nW\u0004\u001b¢\u001bà\u0016ðúã`\u0000çÈ{\u008e\u0080\nÆy\u0090\r®¨å·Ó\u0011Jz\u0097ª8DÀ°\n\u009c¤\u0095^~\u001d|t;\u0003¿H\u008b\u0006áIÈã¤\u0016$È?àÞ\u0095=¸4Û\u007füfyÛ¼\u0014n»Y\u0091\u009f¡\"Ð}-I¯º$®½\\Q\u0081¹\u0006q\u009eêtúJ\u0006\u0089oæq\u0006À\u001dZ+.gðK`\u0083<\u0095Q»\u0087»JÁÑÉ\u009d9\u001aÿ\u0013!\u0094\u001b\u001eU<$ö\u0001'\u0019mÅ§+8\u009c\u0080\u001aöTMåP\u0085\u009eVgY=Ï\u009eÎ5Ó5«_LboF~"
         .length();
      char var7 = 6;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var40;
            label56: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var40 = var24;
               int _vf_len_1 = var10003;
               char[] var52;
               int var10004;
               if (var10003 <= 1) {
                  var52 = var24;
                  var10004 = var12;
               } else {
                  var40 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var52 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var52[var10004] = (char)(var52[var10004] ^ switch (var12 % 7) {
                     case 0 -> 92;
                     case 1 -> 82;
                     case 2 -> 116;
                     case 3 -> 117;
                     case 4 -> 1;
                     case 5 -> 78;
                     default -> 44;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var52 = var40;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var52 = var40;
                     var10004 = var12;
                  }
               }
            }

            String var59 = new String(var40).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var59;
                  if ((var16 += var7) >= var10) {
                     a = var11;
                     b = new String[10];
                     int var18 = -1745892063;
                     var10001 = -1745882228;
                     int var46 = (int)var13;
                     c = "Purxiy";
                     int var19 = -1745892061;
                     var10001 = -1745889133;
                     int var47 = (int)var13;
                     Z = "00000000-0000-0000-0000-000000000000";
                     int var20 = -1745892064;
                     var10001 = 1745892461;
                     int var48 = (int)var13;
                     k = "Player";
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "lAÇ\u0011\u008a\u009ev\u0015\u0095\fÕ\u0082 \u0091®Ò";
                     int var3 = "lAÇ\u0011\u008a\u009ev\u0015\u0095\fÕ\u0082 \u0091®Ò".length();
                     int var0 = 0;

                     do {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var1++;
                        long var61 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var60 = -1;
                        var4[var34] = var61;
                     } while (var0 < var3);

                     e = var4;
                     h = new Integer[2];
                     short var21 = 13299;
                     E = 4096;
                     int var22 = -1745852400 + -((char)-25877);
                     var10001 = 1745852400 + (char)-16746;
                     int var49 = (int)var13;
                     V = Pattern.compile("[.*!~+\\-]?[A-Za-z0-9_]{2,16}|[.*!~+\\-][A-Za-z0-9_][A-Za-z0-9_ ]{0,14}[A-Za-z0-9_]");
                     L = NickPlayer.Inner_b.u;
                     g = true;
                     f = new LinkedHashMap<>();
                     x = ConcurrentHashMap.newKeySet();
                     I = new ConcurrentHashMap<>();
                     C = 1;
                     D = Collections.synchronizedMap(new WeakHashMap<>());
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var59;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "\u0000\u0011Ä\u0085?t$a\u0014Õ»3\u0091l¡AÍ¯0\u0013\u0011ñMÇ\u0090lô9\röEç\u009f\u001aùÐîãäõz´Ü";
                  var10 = "\u0000\u0011Ä\u0085?t$a\u0014Õ»3\u0091l¡AÍ¯0\u0013\u0011ñMÇ\u0090lô9\röEç\u009f\u001aùÐîãäõz´Ü".length();
                  var7 = 6;
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 32040) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 232;
            case 1 -> 79;
            case 2 -> 189;
            case 3 -> 142;
            case 4 -> 84;
            case 5 -> 149;
            case 6 -> 242;
            case 7 -> 10;
            case 8 -> 48;
            case 9 -> 40;
            case 10 -> 137;
            case 11 -> 210;
            case 12 -> 107;
            case 13 -> 217;
            case 14 -> 49;
            case 15 -> 213;
            case 16 -> 94;
            case 17 -> 236;
            case 18 -> 118;
            case 19 -> 207;
            case 20 -> 31;
            case 21 -> 154;
            case 22 -> 131;
            case 23 -> 241;
            case 24 -> 22;
            case 25 -> 121;
            case 26 -> 204;
            case 27 -> 124;
            case 28 -> 159;
            case 29 -> 76;
            case 30 -> 156;
            case 31 -> 175;
            case 32 -> 23;
            case 33 -> 202;
            case 34 -> 42;
            case 35 -> 101;
            case 36 -> 59;
            case 37 -> 128;
            case 38 -> 222;
            case 39 -> 36;
            case 40 -> 56;
            case 41 -> 152;
            case 42 -> 171;
            case 43 -> 168;
            case 44 -> 150;
            case 45 -> 228;
            case 46 -> 184;
            case 47 -> 13;
            case 48 -> 181;
            case 49 -> 166;
            case 50 -> 147;
            case 51 -> 52;
            case 52 -> 29;
            case 53 -> 239;
            case 54 -> 155;
            case 55 -> 4;
            case 56 -> 172;
            case 57 -> 81;
            case 58 -> 58;
            case 59 -> 219;
            case 60 -> 2;
            case 61 -> 72;
            case 62 -> 218;
            case 63 -> 248;
            case 64 -> 139;
            case 65 -> 167;
            case 66 -> 201;
            case 67 -> 244;
            case 68 -> 27;
            case 69 -> 21;
            case 70 -> 177;
            case 71 -> 143;
            case 72 -> 198;
            case 73 -> 231;
            case 74 -> 44;
            case 75 -> 206;
            case 76 -> 71;
            case 77 -> 9;
            case 78 -> 116;
            case 79 -> 132;
            case 80 -> 75;
            case 81 -> 33;
            case 82 -> 32;
            case 83 -> 68;
            case 84 -> 165;
            case 85 -> 223;
            case 86 -> 141;
            case 87 -> 46;
            case 88 -> 15;
            case 89 -> 190;
            case 90 -> 250;
            case 91 -> 8;
            case 92 -> 193;
            case 93 -> 212;
            case 94 -> 226;
            case 95 -> 30;
            case 96 -> 255;
            case 97 -> 208;
            case 98 -> 54;
            case 99 -> 77;
            case 100 -> 135;
            case 101 -> 66;
            case 102 -> 91;
            case 103 -> 211;
            case 104 -> 158;
            case 105 -> 245;
            case 106 -> 220;
            case 107 -> 93;
            case 108 -> 19;
            case 109 -> 11;
            case 110 -> 138;
            case 111 -> 109;
            case 112 -> 106;
            case 113 -> 103;
            case 114 -> 235;
            case 115 -> 104;
            case 116 -> 69;
            case 117 -> 157;
            case 118 -> 70;
            case 119 -> 14;
            case 120 -> 249;
            case 121 -> 78;
            case 122 -> 110;
            case 123 -> 64;
            case 124 -> 35;
            case 125 -> 136;
            case 126 -> 105;
            case 127 -> 96;
            case 128 -> 80;
            case 129 -> 12;
            case 130 -> 254;
            case 131 -> 192;
            case 132 -> 164;
            case 133 -> 95;
            case 134 -> 229;
            case 135 -> 134;
            case 136 -> 37;
            case 137 -> 133;
            case 138 -> 41;
            case 139 -> 180;
            case 140 -> 203;
            case 141 -> 26;
            case 142 -> 153;
            case 143 -> 25;
            case 144 -> 86;
            case 145 -> 186;
            case 146 -> 3;
            case 147 -> 148;
            case 148 -> 119;
            case 149 -> 237;
            case 150 -> 51;
            case 151 -> 62;
            case 152 -> 123;
            case 153 -> 17;
            case 154 -> 83;
            case 155 -> 196;
            case 156 -> 120;
            case 157 -> 230;
            case 158 -> 160;
            case 159 -> 63;
            case 160 -> 216;
            case 161 -> 252;
            case 162 -> 169;
            case 163 -> 178;
            case 164 -> 238;
            case 165 -> 145;
            case 166 -> 129;
            case 167 -> 233;
            case 168 -> 253;
            case 169 -> 43;
            case 170 -> 5;
            case 171 -> 163;
            case 172 -> 127;
            case 173 -> 112;
            case 174 -> 173;
            case 175 -> 45;
            case 176 -> 47;
            case 177 -> 28;
            case 178 -> 246;
            case 179 -> 140;
            case 180 -> 197;
            case 181 -> 98;
            case 182 -> 170;
            case 183 -> 89;
            case 184 -> 221;
            case 185 -> 55;
            case 186 -> 113;
            case 187 -> 20;
            case 188 -> 24;
            case 189 -> 126;
            case 190 -> 187;
            case 191 -> 16;
            case 192 -> 161;
            case 193 -> 224;
            case 194 -> 53;
            case 195 -> 85;
            case 196 -> 195;
            case 197 -> 205;
            case 198 -> 162;
            case 199 -> 82;
            case 200 -> 117;
            case 201 -> 50;
            case 202 -> 234;
            case 203 -> 74;
            case 204 -> 122;
            case 205 -> 7;
            case 206 -> 99;
            case 207 -> 92;
            case 208 -> 200;
            case 209 -> 67;
            case 210 -> 225;
            case 211 -> 215;
            case 212 -> 240;
            case 213 -> 251;
            case 214 -> 18;
            case 215 -> 176;
            case 216 -> 199;
            case 217 -> 182;
            case 218 -> 227;
            case 219 -> 151;
            case 220 -> 108;
            case 221 -> 34;
            case 222 -> 57;
            case 223 -> 191;
            case 224 -> 179;
            case 225 -> 130;
            case 226 -> 0;
            case 227 -> 102;
            case 228 -> 146;
            case 229 -> 185;
            case 230 -> 88;
            case 231 -> 39;
            case 232 -> 6;
            case 233 -> 97;
            case 234 -> 38;
            case 235 -> 87;
            case 236 -> 194;
            case 237 -> 243;
            case 238 -> 115;
            case 239 -> 214;
            case 240 -> 1;
            case 241 -> 209;
            case 242 -> 183;
            case 243 -> 61;
            case 244 -> 114;
            case 245 -> 100;
            case 246 -> 60;
            case 247 -> 174;
            case 248 -> 90;
            case 249 -> 144;
            case 250 -> 111;
            case 251 -> 188;
            case 252 -> 247;
            case 253 -> 125;
            case 254 -> 73;
            default -> 65;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15660;
      if (h[var3] == null) {
         h[var3] = (int)(e[var3] ^ var1);
      }

      return h[var3];
   }

   private static final class Inner_b {
      static final NickPlayer.Inner_b u;
      @Nullable
      NickISO885914 T = null;
      boolean o = false;
      boolean E = false;
      int L = 0;
      @Nullable
      private Object[] b = null;
      @Nullable
      private Object F = null;
      @Nullable
      private Object I = null;
      private Set<UUID> X = Set.of();
      private Set<String> D = Set.of();
      private static final long[] a;
      private static final Integer[] c;

      private Inner_b() {
      }

      Inner_b(@Nullable NickISO885914 var1, NickHiderModule var2, @Nullable Object var3, @Nullable Object var4, Set<UUID> var5, Set<String> var6) {
         super();

         long var7 = 2714688887183L;
         long var10001 = var7 ^ 38232011338324L;
         int var9 = (int)((var7 ^ 38232011338324L) >>> 48);
         int var10 = (int)((var7 ^ 38232011338324L) << 16 >>> 32);
         int var11 = (int)(var10001 << 48 >>> 48);

         this.T = var1;
         this.b = O((char)var9, var2, var10, (char)var11);
         this.o = var2.o.enabled();
         this.E = var2.W.enabled();
         this.L = Objects.hash(true, var2.g.get(), var2.E.get(), var2.R.get(), var2.l.get(), var2.A.get(), var2.S.get());
         this.F = var3;
         this.I = var4;
         this.X = var5;
         this.D = var6;
      }

      private static Object[] O(char var0, NickHiderModule var1, int var2, char var3) {
         long var4 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
         Object[] var10000 = new Object[a(16652, 7171207663269810524L ^ var4)];
         var10000[0] = var1.g.get();
         var10000[1] = var1.E.get();
         var10000[2] = var1.R.get();
         var10000[3] = var1.o.get();
         var10000[4] = var1.l.get();
         var10000[5] = var1.A.get();
         var10000[a(8487, 7680266182879703412L ^ var4)] = var1.W.get();
         var10000[a(10453, 8438935586496772231L ^ var4)] = var1.S.get();
         return var10000;
      }

      boolean stale() {
         if (this.b == null) {
            return NickPlayer.U;
         } else {
            class_310 var1 = class_310.method_1551();
            if (var1 != null && var1.field_1724 == this.F && var1.method_1562() == this.I) {
               NickHiderModule var2 = NickPlayer.d;
               Object[] var3 = this.b;
               return var2.g.get() != var3[0]
                  || var2.E.get() != var3[1]
                  || var2.R.get() != var3[2]
                  || var2.o.get() != var3[3]
                  || var2.l.get() != var3[4]
                  || var2.A.get() != var3[5]
                  || var2.W.get() != var3[6]
                  || var2.S.get() != var3[7];
            } else {
               return true;
            }
         }
      }

      boolean isSelf(@Nullable UUID var1, @Nullable String var2) {
         return var1 != null && this.X.contains(var1) || var2 != null && this.D.contains(var2.toLowerCase(Locale.ROOT));
      }

      boolean isOther(@Nullable UUID var1, @Nullable String var2) {
         return var1 != null && NickPlayer.x.contains(var1) || var2 != null && NickPlayer.I.containsKey(var2.toLowerCase(Locale.ROOT));
      }

      static {
         long var0 = 66932031986647L;
         long[] var6 = new long[3];
         int var3 = 0;
         String var4 = "[ä9Q\r\u0012\b\u008cíÆtÔ\u009ce\u0081~\u0000|\u00993UYaX";
         int var5 = "[ä9Q\r\u0012\b\u008cíÆtÔ\u009ce\u0081~\u0000|\u00993UYaX".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
            long var10004 = (
                  ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L
               )
               ^ var0;
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         c = new Integer[3];
         u = new NickPlayer.Inner_b();
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 15241;
         if (c[var3] == null) {
            c[var3] = (int)(a[var3] ^ var1);
         }

         return c[var3];
      }
   }

   private static final class q {
      final String d;
      final int u;
      @Nullable
      private String g;
      @Nullable
      private NickISO885913 h;
      @Nullable
      private String O;
      @Nullable
      private String q;

      q(String var1, int var2) {
         this.d = var1;
         this.u = var2;
      }

      String name() {
         return this.d;
      }

      int number() {
         return this.u;
      }

      NickISO885913 standIn(String var1) {
         if (this.h == null || !var1.equals(this.g)) {
            this.h = NickISO885913.parse(var1 + " " + this.u);
            this.g = var1;
         }

         return this.h;
      }
   }
}
