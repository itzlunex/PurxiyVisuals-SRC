package dev.purxiy.features.spotify;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import java.util.Locale;
import javax.annotation.Nullable;

final class SpotifyRoInitialize {
   static final int q = 0;
   static final int p = 1;
   private static final int G;
   static final Memory f;
   static final Memory Y;
   private static final NativeLibrary T;
   private static final NativeLibrary n;
   private static final NativeLibrary x;
   private static final NativeLibrary M;
   private static final Function w;
   private static final Function O;
   private static final Function c;
   private static final Function X;
   private static final Function N;
   private static final Function F;
   private static final Function k;
   private static final Function d;
   private static final Function z;
   private static final ThreadLocal<Boolean> l;
   private static final String[] a;
   private static final String[] b;
   private static final long[] e;
   private static final Integer[] g;
   private static final long h;

   private SpotifyRoInitialize() {
   }

   static void initThread() throws SpotifyRoInitialize.Inner_b {
      if (!l.get()) {
         int var2 = w.invokeInt(new Object[]{1});
         if (var2 >= 0) {
            l.set(true);
         }

         if (var2 < 0 && var2 != -2147417850) {
            throw new SpotifyRoInitialize.Inner_b("RoInitialize", var2);
         }
      }
   }

   static Pointer activationFactory(String var0, Memory var1) throws SpotifyRoInitialize.Inner_b {
      long var2 = 83727890251605L;
      long var4 = var2 ^ 62357282451466L;
      Pointer var6 = hstring(var0);

      Pointer var8;
      try {
         PointerByReference var7 = new PointerByReference();
         int var10000 = O.invokeInt(new Object[]{var6, var1, var7});
         check(var10000, "RoGetActivationFactory " + var0);
         Pointer var10001 = var7.getValue();
         var8 = V(var4, var10001, "RoGetActivationFactory " + var0);
      } finally {
         deleteString(var6);
      }

      return var8;
   }

   static Pointer createInstance(Memory var0, Memory var1) throws SpotifyRoInitialize.Inner_b {
      long var2 = 17168897466082L;
      long var4 = var2 ^ 135298826916285L;
      PointerByReference var6 = new PointerByReference();
      int var10000 = F.invokeInt(new Object[]{var0, null, 23, var1, var6});
      check(var10000, "CoCreateInstance");
      Pointer var7 = var6.getValue();
      return V(var4, var7, "CoCreateInstance");
   }

   static int call(Pointer var0, int var1, Object... var2) {
      Pointer var3 = var0.getPointer(0L).getPointer((long)var1 * (long)Native.POINTER_SIZE);
      Object[] var4 = new Object[var2.length + 1];
      var4[0] = var0;
      System.arraycopy(var2, 0, var4, 1, var2.length);
      return Function.getFunction(var3, 63).invokeInt(var4);
   }

   static void check(int var0, String var1) throws SpotifyRoInitialize.Inner_b {
      if (var0 < 0) {
         throw new SpotifyRoInitialize.Inner_b(var1, var0);
      }
   }

   private static Pointer V(@Nullable long var0, Pointer var2, String var3) throws SpotifyRoInitialize.Inner_b {
      boolean var4 = false;
      if (var2 == null) {
         String var10002 = var3 + " returned null";
         short var5 = 13910;
         long var6 = 2284383319063334479L ^ var0;
         throw new SpotifyRoInitialize.Inner_b(var10002, -2147467261);
      } else {
         return var2;
      }
   }

   static void release(@Nullable Pointer var0) {
      if (var0 != null) {
         call(var0, 2);
      }
   }

   static Pointer queryInterface(Pointer var0, Memory var1) throws SpotifyRoInitialize.Inner_b {
      long var2 = 88427714463871L;
      long var4 = var2 ^ 40666529711904L;
      PointerByReference var6 = new PointerByReference();
      int var10000 = call(var0, 0, var1, var6);
      check(var10000, "QueryInterface");
      Pointer var7 = var6.getValue();
      return V(var4, var7, "QueryInterface");
   }

   @Nullable
   static Pointer getObject(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      PointerByReference var3 = new PointerByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static Pointer getRequired(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      long var3 = 140154888137758L;
      long var5 = var3 ^ 13093725709121L;
      return V(var5, getObject(var0, var1, var2), var2);
   }

   static int getInt(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      IntByReference var3 = new IntByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static long getLong(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      LongByReference var3 = new LongByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static boolean getBoolean(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      ByteByReference var3 = new ByteByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue() != 0;
   }

   static String getString(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      PointerByReference var3 = new PointerByReference();
      check(call(var0, var1, var3), var2);
      Pointer var4 = var3.getValue();

      String var5;
      try {
         var5 = string(var4);
      } finally {
         deleteString(var4);
      }

      return var5;
   }

   static int getReferenceInt(Pointer var0, int var1, String var2, int var3) throws SpotifyRoInitialize.Inner_b {
      Pointer var6 = getObject(var0, var1, var2);
      if (var6 == null) {
         return var3;
      } else {
         int var7;
         try {
            var7 = getInt(var6, 6, var2 + ".Value");
         } finally {
            release(var6);
         }

         return var7;
      }
   }

   static int getReferenceBoolean(Pointer var0, int var1, String var2) throws SpotifyRoInitialize.Inner_b {
      Pointer var5 = getObject(var0, var1, var2);
      if (var5 == null) {
         return -1;
      } else {
         int var6;
         try {
            var6 = getBoolean(var5, 6, var2 + ".Value") ? 1 : 0;
         } finally {
            release(var5);
         }

         return var6;
      }
   }

   @Nullable
   static Pointer awaitObject(Pointer var0, long var1, String var3) throws SpotifyRoInitialize.Inner_b {
      long var4 = 110354695409462L;
      long var10001 = var4 ^ 50879733598176L;
      int var6 = (int)((var4 ^ 50879733598176L) >>> 48);
      int var7 = (int)((var4 ^ 50879733598176L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);

      Pointer var10;
      try {
         e((short)var6, var0, var1, (short)var7, var3, var8);
         PointerByReference var9 = new PointerByReference();
         int var10000 = call(var0, 8, var9);
         check(var10000, var3 + " results");
         var10 = var9.getValue();
      } finally {
         release(var0);
      }

      return var10;
   }

   static boolean awaitBoolean(Pointer var0, long var1, String var3) throws SpotifyRoInitialize.Inner_b {
      long var4 = 23324362644592L;
      long var10001 = var4 ^ 104647016600742L;
      int var6 = (int)((var4 ^ 104647016600742L) >>> 48);
      int var7 = (int)((var4 ^ 104647016600742L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);

      boolean var10;
      try {
         e((short)var6, var0, var1, (short)var7, var3, var8);
         ByteByReference var9 = new ByteByReference();
         int var10000 = call(var0, 8, var9);
         check(var10000, var3 + " results");
         var10 = var9.getValue() != 0;
      } finally {
         release(var0);
      }

      return var10;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(short var0, Pointer var1, long var2, short var4, String var5, int var6) throws SpotifyRoInitialize.Inner_b {
      long var7 = (long)var0 << 48 | (long)var4 << 48 >>> 16 | (long)var6 << 32 >>> 32;
      Pointer var10 = queryInterface(var1, f);
      byte var9 = 0;

      Throwable var10000;
      label386: {
         long var11;
         IntByReference var13;
         int var14;
         try {
            var11 = System.nanoTime() + var2 * h;
            var13 = new IntByReference();
            var14 = 0;
         } catch (Throwable var51) {
            var10000 = var51;
            boolean var10001 = false;
            break label386;
         }

         int var15;
         label380:
         while (true) {
            while (true) {
               label376: {
                  try {
                     check(call(var10, a(31399, 7424697338533217594L ^ var7), var13), var5 + a(1474668570 + (char)-19057, -1474668570 + -28671, (int)var7));
                     var15 = var13.getValue();
                     if (var15 != 1) {
                        break label376;
                     }
                  } catch (Throwable var53) {
                     var10000 = var53;
                     boolean var55 = false;
                     break label386;
                  }

                  if (var0 >= 0) {
                     if (var9 == 0) {
                        release(var10);
                        return;
                     }
                     break label380;
                  }
                  break;
               }

               try {
                  int var54 = var15;
                  int var57 = var9;
                  if (var6 < 0) {
                     if (var9 == 0) {
                        if (var15 == 2) {
                           break label380;
                        }

                        var54 = var15;
                     }

                     var57 = var9;
                  }

                  if (var0 >= 0) {
                     if (var57 == 0) {
                        if (var54 == 3) {
                           break label380;
                        }

                        long var60;
                        var54 = (var60 = System.nanoTime() - var11) == 0L ? 0 : (var60 < 0L ? -1 : 1);
                     }

                     var57 = var9;
                  }

                  if (var4 >= 0) {
                     if (var57 == 0) {
                        if (var54 > 0) {
                           call(var10, a(2874, 8524630906533442722L ^ var7));
                           throw new SpotifyRoInitialize.Inner_b(var5 + a(1474668570 + (char)-19039, 1474668570 + 27684, (int)var7), a(26967, 97833145411507912L ^ var7));
                        }

                        var54 = var14;
                     }

                     var57 = a(2964, 4342193135200891912L ^ var7);
                  }

                  if (var54 < var57) {
                     Thread.onSpinWait();
                     if (var0 < 0) {
                        continue;
                     }

                     if (var9 == 0) {
                        break;
                     }
                  }

                  try {
                     Thread.sleep(1L);
                     break;
                  } catch (InterruptedException var48) {
                     Thread.currentThread().interrupt();
                     call(var10, a(7361, 6117364253571638107L ^ var7));
                     throw new SpotifyRoInitialize.Inner_b(var5 + a(1474668570 + (char)-19056, -1474668570 + -((char)-28156), (int)var7), a(2501, 6779717219203118676L ^ var7));
                  }
               } catch (Throwable var52) {
                  var10000 = var52;
                  boolean var56 = false;
                  break label386;
               }
            }

            try {
               var14++;
            } catch (Throwable var50) {
               var10000 = var50;
               boolean var58 = false;
               break label386;
            }
         }

         label345:
         try {
            IntByReference var16 = new IntByReference();
            call(var10, a(16277, 2651032707272359947L ^ var7), var16);
            throw new SpotifyRoInitialize.Inner_b(var5, var15 == 2 ? a(10531, 6027062027437823674L ^ var7) : var16.getValue());
         } catch (Throwable var49) {
            var10000 = var49;
            boolean var59 = false;
            break label345;
         }
      }

      Throwable var17 = var10000;
      release(var10);
      if (var17 instanceof RuntimeException) throw (RuntimeException) var17;
      if (var17 instanceof Error) throw (Error) var17;
      throw new RuntimeException(var17);
   }

   static Memory guid(String var0) {
      String var1 = var0.replace("-", "");
      Memory var2 = new Memory(16L);
      var2.setInt(0L, (int)Long.parseLong(var1.substring(0, 8), 16));
      var2.setShort(4L, (short)Integer.parseInt(var1.substring(8, 12), 16));
      var2.setShort(6L, (short)Integer.parseInt(var1.substring(12, 16), 16));

      for (int var3 = 0; var3 < 8; var3++) {
         var2.setByte((long)(8 + var3), (byte)Integer.parseInt(var1.substring(16 + var3 * 2, 18 + var3 * 2), 16));
      }

      return var2;
   }

   static Pointer hstring(String var0) throws SpotifyRoInitialize.Inner_b {
      char[] var3 = var0.toCharArray();
      Memory var4 = new Memory((long)(var3.length + 1) * 2L);
      var4.write(0L, var3, 0, var3.length);
      var4.setChar((long)var3.length * 2L, '\u0000');
      PointerByReference var5 = new PointerByReference();
      int var10000 = c.invokeInt(new Object[]{var4, var3.length, var5});
      check(var10000, "WindowsCreateString");
      return var5.getValue();
   }

   static String string(@Nullable Pointer var0) {
      if (var0 == null) {
         return "";
      } else {
         IntByReference var1 = new IntByReference();
         Pointer var2 = N.invokePointer(new Object[]{var0, var1});
         return var2 != null && var1.getValue() > 0 ? new String(var2.getCharArray(0L, var1.getValue())) : "";
      }
   }

   static void deleteString(@Nullable Pointer var0) {
      if (var0 != null) {
         X.invokeInt(new Object[]{var0});
      }
   }

   static String taskString(@Nullable Pointer var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1;
         try {
            var1 = var0.getWideString(0L);
         } finally {
            k.invoke(new Object[]{var0});
         }

         return var1;
      }
   }

   static long preciseFileTime() {
      LongByReference var0 = new LongByReference();
      d.invoke(new Object[]{var0});
      return var0.getValue();
   }

   static Pointer streamOver(Pointer var0) throws SpotifyRoInitialize.Inner_b {
      long var1 = 119048525137596L;
      long var3 = var1 ^ 27311185447395L;
      PointerByReference var5 = new PointerByReference();
      int var10000 = z.invokeInt(new Object[]{var0, Y, var5});
      check(var10000, "CreateStreamOverRandomAccessStream");
      Pointer var6 = var5.getValue();
      return V(var3, var6, "CreateStreamOverRandomAccessStream");
   }

   static void endThread() {
      if (l.get()) {
         T.getFunction("RoUninitialize", 63).invokeVoid(new Object[0]);
         l.remove();
      }
   }
   static {
      long var13 = 75984008238231L;
      String[] var11 = new String[32];
      int var9 = 0;
      String var8 = "¨9Ë\u0002¾\u0088È_\u0004¨Ø£d3¥_*¼m\u0010\u008aá4ÉÃ3+Ú¤ñ\u0082â{&Õp\f\u0092¯\u000f´}àåaIpÚ÷\u0016S18Ä×G\u008da¥\u00ad\u0094rá5\u0082\u0010\u009fêÁj^\"\u0013rÄ\u0090½Õ\u007f¥¦¾y~±4q¯\u0017kµE$Î°Ò\u0015Wó\u0001ê*\u0090ø\u001fN\u0016[\b`\u0002\u001cbÕÃÎnÚ~\n'Ó\u0090q\u0011#s\u0088ú\f\u0082¬\f|\u0083\u000f³î,ô\u001b´\bN\u0014\u0085È\u0007?¡á\r\u0092ý Y¢Zê¼¦\u0015cBb\u0019o\u00943·¡>+\u008dogriRP\u008c[m\u0084ÉÈ;á¨þÈ\u000eª¥F\u0018s!¸¤£\u0011ÞtEH\b©\u0086y\u009a\u0098uR¨\"\u0096\u0004\u0091Ø\u0084d×¥Ã& kQ5}\u001e9\u009bZ\ri°\u009c¸\u009cv¸\u009aÍHÿ\u0093©\u0081\u00053\u0080\u008cÇa\bWë\u0093ß c\u0010+\u001e*\u0003\u0093ÿúâ\u0093°\u0097\u0086^h½s\u0098#AÁ_NYçv\u0085)\u009aÇ\u001dßð\u0007=-úÜÚô<\u0006ÞÔ\\o¸>\u0010wi\u008bØ4\u0011Õ\u009e{yyó\u0004\u0004:4\u000e\\òË\u0018B\u0092.}þîuÍg·\u0017Ós(\u008cÕNÍ@\u00ad\u0089\u0095öÁ¥\u0086\u0002\u001f¨Ñ\"\\+å\u0006éìN\u0092¿â\u0013¼ÜI¾î\u001fÂ\u00adEöðhaJ\u0005p>Yï\u0007ª\u009f:\u0016íÈ{\f^h\u0097äð\u001cÝ\u008cá¸¢=\u000eµèúPèÕFw}\n,\u001b\u001d:\u000ez\u000e\\m0\u008fÐq®«\u007f#q¢\u0006¯!rÑ}é$Óëq~#\u009e\u008c2øP¢\u0007\u0005\u00152hM\u000e¹ãaóXh\b¾P?\u0098\u0093\u0018q\u000e\u007f-{\"\u009eq\u0090v¤±Ó\u001fCq0\u0081Sh=µ1î[£Ie\u0098\u0002\u001c!¨pÏ\u0015¿8¡ô";
      int var10 = "¨9Ë\u0002¾\u0088È_\u0004¨Ø£d3¥_*¼m\u0010\u008aá4ÉÃ3+Ú¤ñ\u0082â{&Õp\f\u0092¯\u000f´}àåaIpÚ÷\u0016S18Ä×G\u008da¥\u00ad\u0094rá5\u0082\u0010\u009fêÁj^\"\u0013rÄ\u0090½Õ\u007f¥¦¾y~±4q¯\u0017kµE$Î°Ò\u0015Wó\u0001ê*\u0090ø\u001fN\u0016[\b`\u0002\u001cbÕÃÎnÚ~\n'Ó\u0090q\u0011#s\u0088ú\f\u0082¬\f|\u0083\u000f³î,ô\u001b´\bN\u0014\u0085È\u0007?¡á\r\u0092ý Y¢Zê¼¦\u0015cBb\u0019o\u00943·¡>+\u008dogriRP\u008c[m\u0084ÉÈ;á¨þÈ\u000eª¥F\u0018s!¸¤£\u0011ÞtEH\b©\u0086y\u009a\u0098uR¨\"\u0096\u0004\u0091Ø\u0084d×¥Ã& kQ5}\u001e9\u009bZ\ri°\u009c¸\u009cv¸\u009aÍHÿ\u0093©\u0081\u00053\u0080\u008cÇa\bWë\u0093ß c\u0010+\u001e*\u0003\u0093ÿúâ\u0093°\u0097\u0086^h½s\u0098#AÁ_NYçv\u0085)\u009aÇ\u001dßð\u0007=-úÜÚô<\u0006ÞÔ\\o¸>\u0010wi\u008bØ4\u0011Õ\u009e{yyó\u0004\u0004:4\u000e\\òË\u0018B\u0092.}þîuÍg·\u0017Ós(\u008cÕNÍ@\u00ad\u0089\u0095öÁ¥\u0086\u0002\u001f¨Ñ\"\\+å\u0006éìN\u0092¿â\u0013¼ÜI¾î\u001fÂ\u00adEöðhaJ\u0005p>Yï\u0007ª\u009f:\u0016íÈ{\f^h\u0097äð\u001cÝ\u008cá¸¢=\u000eµèúPèÕFw}\n,\u001b\u001d:\u000ez\u000e\\m0\u008fÐq®«\u007f#q¢\u0006¯!rÑ}é$Óëq~#\u009e\u008c2øP¢\u0007\u0005\u00152hM\u000e¹ãaóXh\b¾P?\u0098\u0093\u0018q\u000e\u007f-{\"\u009eq\u0090v¤±Ó\u001fCq0\u0081Sh=µ1î[£Ie\u0098\u0002\u001c!¨pÏ\u0015¿8¡ô"
         .length();
      char var7 = 19;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var57;
            label65: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var12 = 0;
               var57 = var28;
               int _vf_len_1 = var10003;
               char[] var83;
               int var10004;
               if (var10003 <= 1) {
                  var83 = var28;
                  var10004 = var12;
               } else {
                  var57 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var83 = var28;
                  var10004 = var12;
               }

               while (true) {
                  var83[var10004] = (char)(var83[var10004] ^ switch (var12 % 7) {
                     case 0 -> 115;
                     case 1 -> 50;
                     case 2 -> 99;
                     case 3 -> 67;
                     case 4 -> 103;
                     case 5 -> 63;
                     default -> 2;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var83 = var57;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var83 = var57;
                     var10004 = var12;
                  }
               }
            }

            String var90 = new String(var57).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var90;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[32];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "5Î\u0003(\u007fbN<ß±d^.õèê#\u009a9õñ^\u009d\u009eª|/,P\u0007\u007f\u0013\u0080:\u009b¿\u008bÇ\u0099|6\\>ÿF\u0001è]é @TxL\u000f=ÊuµS[!\\B";
                     int var3 = "5Î\u0003(\u007fbN<ß±d^.õèê#\u009a9õñ^\u009d\u009eª|/,P\u0007\u007f\u0013\u0080:\u009b¿\u008bÇ\u0099|6\\>ÿF\u0001è]é @TxL\u000f=ÊuµS[!\\B"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var35 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var35 = var1++;
                        long var63 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var91 = -1;

                        while (true) {
                           long var103 = var63 ^ var13;
                           switch (var91) {
                              case 0:
                                 var19[var35] = var103;
                                 if (var0 >= var3) {
                                    e = var4;
                                    g = new Integer[10];
                                    short var20 = 32578;
                                    G = -2147417850;
                                    long var65 = 75984009074391L ^ var13;
                                    int var39 = -1;
                                    h = var65;
                                    int var21 = -1741789230 + -9685;
                                    var39 = -1741789230 - -4429;
                                    int var66 = (int)var13;
                                    f = guid("00000036-0000-0000-C000-000000000046");
                                    int var22 = -1741789230 + -9710;
                                    var39 = 1741789230 + 12326;
                                    int var67 = (int)var13;
                                    Y = guid("0000000C-0000-0000-C000-000000000046");
                                    int var23 = -1741789230 + -9699;
                                    var39 = -1741789230 + -16725;
                                    int var68 = (int)var13;
                                    T = NativeLibrary.getInstance("combase");
                                    int var24 = -1741789230 + -9693;
                                    var39 = 1741789230 + 13241;
                                    int var69 = (int)var13;
                                    n = NativeLibrary.getInstance("ole32");
                                    int var25 = -1741789230 + -9692;
                                    var39 = -1741789230 + -3356;
                                    int var70 = (int)var13;
                                    x = NativeLibrary.getInstance("kernel32");
                                    int var26 = -1741789230 + -9701;
                                    var39 = -1741789230 + -16417;
                                    int var71 = (int)var13;
                                    M = NativeLibrary.getInstance("shcore");
                                    var39 = -1741789230 + -9684;
                                    int var72 = -1741789230 + -25278;
                                    int var93 = (int)var13;
                                    w = T.getFunction("RoInitialize", 63);
                                    var39 = -1741789230 + -9687;
                                    int var73 = 1741789230 + 17236;
                                    int var94 = (int)var13;
                                    O = T.getFunction("RoGetActivationFactory", 63);
                                    var39 = -1741789230 + -9690;
                                    int var74 = 1741789230 + 22699;
                                    int var95 = (int)var13;
                                    c = T.getFunction("WindowsCreateString", 63);
                                    var39 = -1741789230 + -9686;
                                    int var75 = 1741789230 + 11051;
                                    int var96 = (int)var13;
                                    X = T.getFunction("WindowsDeleteString", 63);
                                    var39 = -1741789230 + -9697;
                                    int var76 = 1741789230 + 23047;
                                    int var97 = (int)var13;
                                    N = T.getFunction("WindowsGetStringRawBuffer", 63);
                                    var39 = -1741789230 + -9689;
                                    int var77 = -1741789230 + -6077;
                                    int var98 = (int)var13;
                                    F = n.getFunction("CoCreateInstance", 63);
                                    var39 = -1741789230 + -9698;
                                    int var78 = -1741789230 + -21620;
                                    int var99 = (int)var13;
                                    k = n.getFunction("CoTaskMemFree", 63);
                                    var39 = -1741789230 + -9691;
                                    int var79 = 1741789230 + 24627;
                                    int var100 = (int)var13;
                                    d = x.getFunction("GetSystemTimePreciseAsFileTime", 63);
                                    var39 = -1741789230 + -9709;
                                    int var80 = 1741789230 - 518;
                                    int var101 = (int)var13;
                                    z = M.getFunction("CreateStreamOverRandomAccessStream", 63);
                                    l = ThreadLocal.withInitial(() -> false);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var103;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "D\u0090\u0011\u0005¿ünÒg¾!®¤Ä\u0015\u0084";
                                 var3 = "D\u0090\u0011\u0005¿ünÒg¾!®¤Ä\u0015\u0084".length();
                                 var0 = 0;
                           }

                           int var37 = var0;
                           var0 += 8;
                           var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var35 = var1++;
                           var63 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var91 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var90;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "v\n\u008e¨L\u008fJ²\u0016Àï71)\u0017\rNó+®º¢Þ@Z(\u008cvêpëÁ\u0095\n\u0085'ß\u008a";
                  var10 = "v\n\u008e¨L\u008fJ²\u0016Àï71)\u0017\rNó+®º¢Þ@Z(\u008cvêpëÁ\u0095\n\u0085'ß\u008a".length();
                  var7 = 14;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -27281) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 162;
            case 1 -> 120;
            case 2 -> 239;
            case 3 -> 145;
            case 4 -> 80;
            case 5 -> 204;
            case 6 -> 103;
            case 7 -> 232;
            case 8 -> 199;
            case 9 -> 13;
            case 10 -> 55;
            case 11 -> 72;
            case 12 -> 243;
            case 13 -> 64;
            case 14 -> 254;
            case 15 -> 46;
            case 16 -> 98;
            case 17 -> 177;
            case 18 -> 21;
            case 19 -> 28;
            case 20 -> 130;
            case 21 -> 30;
            case 22 -> 255;
            case 23 -> 211;
            case 24 -> 5;
            case 25 -> 42;
            case 26 -> 88;
            case 27 -> 155;
            case 28 -> 87;
            case 29 -> 193;
            case 30 -> 85;
            case 31 -> 78;
            case 32 -> 163;
            case 33 -> 114;
            case 34 -> 165;
            case 35 -> 227;
            case 36 -> 210;
            case 37 -> 104;
            case 38 -> 135;
            case 39 -> 109;
            case 40 -> 4;
            case 41 -> 121;
            case 42 -> 10;
            case 43 -> 147;
            case 44 -> 97;
            case 45 -> 159;
            case 46 -> 228;
            case 47 -> 37;
            case 48 -> 188;
            case 49 -> 203;
            case 50 -> 161;
            case 51 -> 190;
            case 52 -> 206;
            case 53 -> 128;
            case 54 -> 43;
            case 55 -> 209;
            case 56 -> 192;
            case 57 -> 160;
            case 58 -> 29;
            case 59 -> 83;
            case 60 -> 220;
            case 61 -> 223;
            case 62 -> 125;
            case 63 -> 250;
            case 64 -> 65;
            case 65 -> 58;
            case 66 -> 79;
            case 67 -> 40;
            case 68 -> 175;
            case 69 -> 148;
            case 70 -> 50;
            case 71 -> 152;
            case 72 -> 127;
            case 73 -> 89;
            case 74 -> 131;
            case 75 -> 187;
            case 76 -> 66;
            case 77 -> 234;
            case 78 -> 195;
            case 79 -> 52;
            case 80 -> 70;
            case 81 -> 215;
            case 82 -> 178;
            case 83 -> 202;
            case 84 -> 18;
            case 85 -> 229;
            case 86 -> 218;
            case 87 -> 71;
            case 88 -> 245;
            case 89 -> 216;
            case 90 -> 23;
            case 91 -> 91;
            case 92 -> 123;
            case 93 -> 153;
            case 94 -> 22;
            case 95 -> 129;
            case 96 -> 197;
            case 97 -> 35;
            case 98 -> 90;
            case 99 -> 174;
            case 100 -> 238;
            case 101 -> 73;
            case 102 -> 24;
            case 103 -> 1;
            case 104 -> 172;
            case 105 -> 196;
            case 106 -> 86;
            case 107 -> 25;
            case 108 -> 60;
            case 109 -> 0;
            case 110 -> 54;
            case 111 -> 240;
            case 112 -> 140;
            case 113 -> 41;
            case 114 -> 59;
            case 115 -> 57;
            case 116 -> 221;
            case 117 -> 49;
            case 118 -> 56;
            case 119 -> 235;
            case 120 -> 82;
            case 121 -> 38;
            case 122 -> 6;
            case 123 -> 173;
            case 124 -> 111;
            case 125 -> 191;
            case 126 -> 167;
            case 127 -> 34;
            case 128 -> 62;
            case 129 -> 20;
            case 130 -> 93;
            case 131 -> 33;
            case 132 -> 76;
            case 133 -> 157;
            case 134 -> 31;
            case 135 -> 241;
            case 136 -> 134;
            case 137 -> 230;
            case 138 -> 45;
            case 139 -> 9;
            case 140 -> 3;
            case 141 -> 212;
            case 142 -> 236;
            case 143 -> 149;
            case 144 -> 113;
            case 145 -> 115;
            case 146 -> 169;
            case 147 -> 217;
            case 148 -> 12;
            case 149 -> 249;
            case 150 -> 74;
            case 151 -> 176;
            case 152 -> 68;
            case 153 -> 183;
            case 154 -> 61;
            case 155 -> 118;
            case 156 -> 181;
            case 157 -> 92;
            case 158 -> 137;
            case 159 -> 99;
            case 160 -> 51;
            case 161 -> 150;
            case 162 -> 11;
            case 163 -> 36;
            case 164 -> 96;
            case 165 -> 179;
            case 166 -> 136;
            case 167 -> 126;
            case 168 -> 208;
            case 169 -> 95;
            case 170 -> 156;
            case 171 -> 116;
            case 172 -> 67;
            case 173 -> 105;
            case 174 -> 185;
            case 175 -> 112;
            case 176 -> 77;
            case 177 -> 198;
            case 178 -> 107;
            case 179 -> 253;
            case 180 -> 143;
            case 181 -> 154;
            case 182 -> 100;
            case 183 -> 219;
            case 184 -> 184;
            case 185 -> 117;
            case 186 -> 189;
            case 187 -> 158;
            case 188 -> 8;
            case 189 -> 251;
            case 190 -> 124;
            case 191 -> 32;
            case 192 -> 142;
            case 193 -> 84;
            case 194 -> 214;
            case 195 -> 133;
            case 196 -> 108;
            case 197 -> 207;
            case 198 -> 168;
            case 199 -> 94;
            case 200 -> 47;
            case 201 -> 75;
            case 202 -> 26;
            case 203 -> 170;
            case 204 -> 166;
            case 205 -> 237;
            case 206 -> 110;
            case 207 -> 180;
            case 208 -> 139;
            case 209 -> 16;
            case 210 -> 102;
            case 211 -> 247;
            case 212 -> 201;
            case 213 -> 213;
            case 214 -> 141;
            case 215 -> 222;
            case 216 -> 14;
            case 217 -> 48;
            case 218 -> 81;
            case 219 -> 194;
            case 220 -> 27;
            case 221 -> 15;
            case 222 -> 226;
            case 223 -> 205;
            case 224 -> 171;
            case 225 -> 39;
            case 226 -> 186;
            case 227 -> 233;
            case 228 -> 44;
            case 229 -> 69;
            case 230 -> 138;
            case 231 -> 248;
            case 232 -> 182;
            case 233 -> 106;
            case 234 -> 244;
            case 235 -> 101;
            case 236 -> 119;
            case 237 -> 17;
            case 238 -> 151;
            case 239 -> 164;
            case 240 -> 19;
            case 241 -> 224;
            case 242 -> 63;
            case 243 -> 252;
            case 244 -> 122;
            case 245 -> 144;
            case 246 -> 231;
            case 247 -> 132;
            case 248 -> 7;
            case 249 -> 200;
            case 250 -> 246;
            case 251 -> 225;
            case 252 -> 242;
            case 253 -> 2;
            case 254 -> 146;
            default -> 53;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14159;
      if (g[var3] == null) {
         g[var3] = (int)(e[var3] ^ var1);
      }

      return g[var3];
   }

   static final class Inner_b extends Exception {
      final int d;
      private static final String a;

      Inner_b(String var1, int var2) {
         super(String.format(Locale.ROOT, a, var1, var2));

         long var3 = 23106008561830L;

         this.d = var2;
      }
      static {
         _vf_static: {
         char[] var10001 = "Jb\u000f2\u0002^\u000e\nu\u0015tSOG_)w".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 111;
               case 1 -> 17;
               case 2 -> 47;
               case 3 -> 84;
               case 4 -> 99;
               case 5 -> 55;
               default -> 98;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }
}
