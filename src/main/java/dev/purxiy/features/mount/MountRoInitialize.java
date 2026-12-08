package dev.purxiy.features.mount;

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

final class MountRoInitialize {
   static final int D = 0;
   static final int V = 1;
   private static final int o;
   static final Memory r;
   static final Memory L;
   private static final NativeLibrary i;
   private static final NativeLibrary U;
   private static final NativeLibrary Q;
   private static final NativeLibrary d;
   private static final Function Z;
   private static final Function X;
   private static final Function f;
   private static final Function S;
   private static final Function g;
   private static final Function P;
   private static final Function a;
   private static final Function z;
   private static final Function M;
   private static final ThreadLocal<Boolean> c;
   private static final String[] b;
   private static final String[] e;
   private static final long[] h;
   private static final Integer[] j;
   private static final long k;

   private MountRoInitialize() {
   }

   static void initThread() throws MountRoInitialize.Inner_d {
      if (!c.get()) {
         int var2 = Z.invokeInt(new Object[]{1});
         if (var2 >= 0) {
            c.set(true);
         }

         if (var2 < 0 && var2 != -2147417850) {
            throw new MountRoInitialize.Inner_d("RoInitialize", var2);
         }
      }
   }

   static Pointer activationFactory(String var0, Memory var1) throws MountRoInitialize.Inner_d {
      long var2 = 75116321839446L;
      long var4 = var2 ^ 77422361709953L;
      Pointer var6 = hstring(var0);

      Pointer var8;
      try {
         PointerByReference var7 = new PointerByReference();
         int var10000 = X.invokeInt(new Object[]{var6, var1, var7});
         check(var10000, "RoGetActivationFactory " + var0);
         Pointer var10001 = var7.getValue();
         var8 = b(var4, var10001, "RoGetActivationFactory " + var0);
      } finally {
         deleteString(var6);
      }

      return var8;
   }

   static Pointer createInstance(Memory var0, Memory var1) throws MountRoInitialize.Inner_d {
      long var2 = 44627546708368L;
      long var4 = var2 ^ 46924747083079L;
      PointerByReference var6 = new PointerByReference();
      int var10000 = P.invokeInt(new Object[]{var0, null, 23, var1, var6});
      check(var10000, "CoCreateInstance");
      Pointer var7 = var6.getValue();
      return b(var4, var7, "CoCreateInstance");
   }

   static int call(Pointer var0, int var1, Object... var2) {
      Pointer var3 = var0.getPointer(0L).getPointer((long)var1 * (long)Native.POINTER_SIZE);
      Object[] var4 = new Object[var2.length + 1];
      var4[0] = var0;
      System.arraycopy(var2, 0, var4, 1, var2.length);
      return Function.getFunction(var3, 63).invokeInt(var4);
   }

   static void check(int var0, String var1) throws MountRoInitialize.Inner_d {
      if (var0 < 0) {
         throw new MountRoInitialize.Inner_d(var1, var0);
      }
   }

   private static Pointer b(@Nullable long var0, Pointer var2, String var3) throws MountRoInitialize.Inner_d {
      boolean var4 = false;
      if (var2 == null) {
         String var10002 = var3 + " returned null";
         short var5 = 13420;
         long var6 = 5585790122326525443L ^ var0;
         throw new MountRoInitialize.Inner_d(var10002, -2147467261);
      } else {
         return var2;
      }
   }

   static void release(@Nullable Pointer var0) {
      if (var0 != null) {
         call(var0, 2);
      }
   }

   static Pointer queryInterface(Pointer var0, Memory var1) throws MountRoInitialize.Inner_d {
      long var2 = 139959179519709L;
      long var4 = var2 ^ 137928124510730L;
      PointerByReference var6 = new PointerByReference();
      int var10000 = call(var0, 0, var1, var6);
      check(var10000, "QueryInterface");
      Pointer var7 = var6.getValue();
      return b(var4, var7, "QueryInterface");
   }

   @Nullable
   static Pointer getObject(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
      PointerByReference var3 = new PointerByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static Pointer getRequired(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
      long var3 = 16341524063398L;
      long var5 = var3 ^ 14190090432625L;
      return b(var5, getObject(var0, var1, var2), var2);
   }

   static int getInt(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
      IntByReference var3 = new IntByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static long getLong(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
      LongByReference var3 = new LongByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue();
   }

   static boolean getBoolean(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
      ByteByReference var3 = new ByteByReference();
      check(call(var0, var1, var3), var2);
      return var3.getValue() != 0;
   }

   static String getString(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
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

   static int getReferenceInt(Pointer var0, int var1, String var2, int var3) throws MountRoInitialize.Inner_d {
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

   static int getReferenceBoolean(Pointer var0, int var1, String var2) throws MountRoInitialize.Inner_d {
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
   static Pointer awaitObject(Pointer var0, long var1, String var3) throws MountRoInitialize.Inner_d {
      long var4 = 14974051155073L;
      long var6 = var4 ^ 128954640320240L;

      Pointer var9;
      try {
         W(var6, var0, var1, var3);
         PointerByReference var8 = new PointerByReference();
         int var10000 = call(var0, 8, var8);
         check(var10000, var3 + " results");
         var9 = var8.getValue();
      } finally {
         release(var0);
      }

      return var9;
   }

   static boolean awaitBoolean(Pointer var0, long var1, String var3) throws MountRoInitialize.Inner_d {
      long var4 = 127527076464890L;
      long var6 = var4 ^ 12278429594251L;

      boolean var9;
      try {
         W(var6, var0, var1, var3);
         ByteByReference var8 = new ByteByReference();
         int var10000 = call(var0, 8, var8);
         check(var10000, var3 + " results");
         var9 = var8.getValue() != 0;
      } finally {
         release(var0);
      }

      return var9;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void W(long var0, Pointer var2, long var3, String var5) throws MountRoInitialize.Inner_d {
      Pointer var42 = null;
      Pointer var7 = queryInterface(var2, r);
      boolean var6 = false;

      Throwable var10000;
      label298: {
         long var8;
         IntByReference var10;
         int var11;
         try {
            var8 = System.nanoTime() + var3 * k;
            var10 = new IntByReference();
            var11 = 0;
         } catch (Throwable var37) {
            var10000 = var37;
            boolean var10001 = false;
            break label298;
         }

         label292: {
            while (true) {
               int var12;
               try {
                  short var45 = 4577;
                  long var10002 = 7478215290122013998L ^ var0;
                  int var40 = call(var7, 7, var10);
                  int var52 = -42466680 - -((char)-26307);
                  check(var40, var5 + " status");
                  var12 = var10.getValue();
                  if (var12 == 1) {
                     break;
                  }
               } catch (Throwable var39) {
                  var10000 = var39;
                  boolean var44 = false;
                  break label298;
               }

               try {
                  label303: {
                     int var41 = var12;
                     if (!var6) {
                        if (var12 == 2) {
                           break label303;
                        }

                        var41 = var12;
                     }

                     if (!var6) {
                        if (var41 == 3) {
                           break label303;
                        }

                        long var71;
                        var41 = (var71 = System.nanoTime() - var8) == 0L ? 0 : (var71 < 0L ? -1 : 1);
                     }

                     if (!var6) {
                        if (var41 > 0) {
                           var42 = var7;
                           break label292;
                        }

                        var41 = var11;
                     }

                     label260: {
                        short var47 = 26411;
                        long var53 = 73424049400806375L ^ var0;
                        if (var41 < 20) {
                           Thread.onSpinWait();
                           if (!var6) {
                              break label260;
                           }
                        }

                        try {
                           Thread.sleep(1L);
                        } catch (InterruptedException var35) {
                           Thread.currentThread().interrupt();
                           var47 = 11404;
                           var53 = 5464431657239720006L ^ var0;
                           call(var7, 9);
                           int var59 = -42466680 - -((char)-26289);
                           int var65 = -42466680 - -((char)-21236);
                           String var55 = var5 + " (interrupted)";
                           short var60 = 26133;
                           long var66 = 1882129025697774289L ^ var0;
                           throw new MountRoInitialize.Inner_d(var55, -2147023673);
                        }
                     }

                     var11++;
                     continue;
                  }

                  IntByReference var13 = new IntByReference();
                  short var49 = 8049;
                  long var56 = 6471067346682250172L ^ var0;
                  call(var7, 8, var13);
                  MountRoInitialize.Inner_d var43 = null;
                  int var62;
                  if (var12 == 2) {
                     short var61 = 28133;
                     long var67 = 2640815423362789675L ^ var0;
                     var62 = -2147023673;
                  } else {
                     var62 = var13.getValue();
                  }

                  var43 = new MountRoInitialize.Inner_d(var5, var62);
                  throw var43;
               } catch (Throwable var38) {
                  var10000 = var38;
                  boolean var46 = false;
                  break label298;
               }
            }

            var42 = var7;
            if (!var6) {
               release(var7);
               return;
            }
         }

         label264:
         try {
            short var51 = 27484;
            long var57 = 2481449527712839577L ^ var0;
            call(var42, 9);
            int var63 = -42466680 - -((char)-26300);
            int var68 = 42466680 - (char)-12202;
            int var70 = (int)var0;
            String var58 = var5 + " (timed out)";
            short var64 = 26955;
            long var69 = 7262330122327520643L ^ var0;
            throw new MountRoInitialize.Inner_d(var58, -2147023436);
         } catch (Throwable var36) {
            var10000 = var36;
            boolean var50 = false;
            break label264;
         }
      }

      Throwable var14 = var10000;
      release(var7);
      if (var14 instanceof RuntimeException) throw (RuntimeException) var14;
      if (var14 instanceof Error) throw (Error) var14;
      throw new RuntimeException(var14);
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

   static Pointer hstring(String var0) throws MountRoInitialize.Inner_d {
      char[] var3 = var0.toCharArray();
      Memory var4 = new Memory((long)(var3.length + 1) * 2L);
      var4.write(0L, var3, 0, var3.length);
      var4.setChar((long)var3.length * 2L, '\u0000');
      PointerByReference var5 = new PointerByReference();
      int var10000 = f.invokeInt(new Object[]{var4, var3.length, var5});
      check(var10000, "WindowsCreateString");
      return var5.getValue();
   }

   static String string(@Nullable Pointer var0) {
      if (var0 == null) {
         return "";
      } else {
         IntByReference var1 = new IntByReference();
         Pointer var2 = g.invokePointer(new Object[]{var0, var1});
         return var2 != null && var1.getValue() > 0 ? new String(var2.getCharArray(0L, var1.getValue())) : "";
      }
   }

   static void deleteString(@Nullable Pointer var0) {
      if (var0 != null) {
         S.invokeInt(new Object[]{var0});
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
            a.invoke(new Object[]{var0});
         }

         return var1;
      }
   }

   static long preciseFileTime() {
      LongByReference var0 = new LongByReference();
      z.invoke(new Object[]{var0});
      return var0.getValue();
   }

   static Pointer streamOver(Pointer var0) throws MountRoInitialize.Inner_d {
      long var1 = 1884265626598L;
      long var3 = var1 ^ 3906726506289L;
      PointerByReference var5 = new PointerByReference();
      int var10000 = M.invokeInt(new Object[]{var0, L, var5});
      check(var10000, "CreateStreamOverRandomAccessStream");
      Pointer var6 = var5.getValue();
      return b(var3, var6, "CreateStreamOverRandomAccessStream");
   }

   static void endThread() {
      if (c.get()) {
         i.getFunction("RoUninitialize", 63).invokeVoid(new Object[0]);
         c.remove();
      }
   }
   static {
      long var13 = 18780775714760L;
      String[] var11 = new String[32];
      int var9 = 0;
      String var8 = "¨\\\u000eúr\u0006Ó$ÑP¨ m°OÈ\u0006\u0082æ©\u00adð5\u0007\u0089\u009f \u0092X\u000b\u0003\f\u001ecá\u0001Èó\u0014)²rL\u0092\u0017\u001c¸¯qÓ¢Ã\u0085\u0006OdØ¬®s\tßM?ÍO\u008eí\"Õï\u0087!°\b\u009fp âÈ\u0005\u001f6ì\u0014u^%æH\u0095ÒbÑÛBáÊMa·\u008cV\u000eÞ\u0088¶9\u009bVk\u0012³¹X\u0097Æú\b\u009c\u0081¡þuª!\u000b\u000e\u001e\u0011ýOÔ \u0097\u001fÇ\u000bQ¸µ\u0016\u0017·'Ú\u0082}Ü\u0016J¼¶3çFI.õtÒJ>áð8$\"\u00961UÝ¨\u009d¬°ý/Dç³6Ö³]\u0090Ú\u008a\u008cOùnzÏi33\u0013á\u0099>\u0011\u000b\u0013·£VÕû!®2¢{\u0088/=lÖÞ:\b\u0099\u000e\u0088\u0084/R(\u0088\u00adfäó²\u0098ÌÓ\u0005îæI\u008f/$GÀ\u009d\u009fHñ,òåí\u0085F²ó\u009cÞæ\\:úß\u0088åy;jekfs¹éÌ?»+\rè`\u0011nrï>RV¶ùÀb\u001eÒ\ròº \u0019\u0006\u0097O\u001cÁÍ\u001d\tÔ\u0006¶áW\u0019\u0096Uå\u00adßiJ\u00ad6\u008c\u0006\u0090¿ë\u0086¸P\u0013kÇÍY\u0088°À\u0000o=1ç\nu0ýæl\u0002\b\u008b\u0005Cn)¸ªI\f¯Ý×Ö\u000e\tÌv©\u0099/ï\u00100K\u001d\u0018\u0010Z\u009f¯X!\u0099\u000eKu\u008bp\u0006%ú©Ôµy\f_\u001fÈ&sáê\u0019Â\u0001//\u0019T~*ntV_Ø\u008b³j\u0005\u0002\u0013ÞYY@¹\u0003ûÀÚ¤\u0002\"rxsÓ.VL»Ú\u009b\u0087*öÓÑ¨ÒÉÑ\u0014ÖË\u0001©«¢\rÎ#¨\\\u000b+Á\u0016ë\u0017Q\u0084\f\u001c8Ryµ\u008b\u0087QEÌt(âÁ8\u00900\u000e\t\b\u0013È#\u0095ñ'á~;c¬û\u0013R\u0004ê!l¿\\æë\u000fP\u0089¢¸%DD[V\b\u001e/ÄÃ<³]i";
      int var10 = "¨\\\u000eúr\u0006Ó$ÑP¨ m°OÈ\u0006\u0082æ©\u00adð5\u0007\u0089\u009f \u0092X\u000b\u0003\f\u001ecá\u0001Èó\u0014)²rL\u0092\u0017\u001c¸¯qÓ¢Ã\u0085\u0006OdØ¬®s\tßM?ÍO\u008eí\"Õï\u0087!°\b\u009fp âÈ\u0005\u001f6ì\u0014u^%æH\u0095ÒbÑÛBáÊMa·\u008cV\u000eÞ\u0088¶9\u009bVk\u0012³¹X\u0097Æú\b\u009c\u0081¡þuª!\u000b\u000e\u001e\u0011ýOÔ \u0097\u001fÇ\u000bQ¸µ\u0016\u0017·'Ú\u0082}Ü\u0016J¼¶3çFI.õtÒJ>áð8$\"\u00961UÝ¨\u009d¬°ý/Dç³6Ö³]\u0090Ú\u008a\u008cOùnzÏi33\u0013á\u0099>\u0011\u000b\u0013·£VÕû!®2¢{\u0088/=lÖÞ:\b\u0099\u000e\u0088\u0084/R(\u0088\u00adfäó²\u0098ÌÓ\u0005îæI\u008f/$GÀ\u009d\u009fHñ,òåí\u0085F²ó\u009cÞæ\\:úß\u0088åy;jekfs¹éÌ?»+\rè`\u0011nrï>RV¶ùÀb\u001eÒ\ròº \u0019\u0006\u0097O\u001cÁÍ\u001d\tÔ\u0006¶áW\u0019\u0096Uå\u00adßiJ\u00ad6\u008c\u0006\u0090¿ë\u0086¸P\u0013kÇÍY\u0088°À\u0000o=1ç\nu0ýæl\u0002\b\u008b\u0005Cn)¸ªI\f¯Ý×Ö\u000e\tÌv©\u0099/ï\u00100K\u001d\u0018\u0010Z\u009f¯X!\u0099\u000eKu\u008bp\u0006%ú©Ôµy\f_\u001fÈ&sáê\u0019Â\u0001//\u0019T~*ntV_Ø\u008b³j\u0005\u0002\u0013ÞYY@¹\u0003ûÀÚ¤\u0002\"rxsÓ.VL»Ú\u009b\u0087*öÓÑ¨ÒÉÑ\u0014ÖË\u0001©«¢\rÎ#¨\\\u000b+Á\u0016ë\u0017Q\u0084\f\u001c8Ryµ\u008b\u0087QEÌt(âÁ8\u00900\u000e\t\b\u0013È#\u0095ñ'á~;c¬û\u0013R\u0004ê!l¿\\æë\u000fP\u0089¢¸%DD[V\b\u001e/ÄÃ<³]i"
         .length();
      char var7 = 16;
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
                     case 0 -> 96;
                     case 1 -> 84;
                     case 2 -> 127;
                     case 3 -> 11;
                     case 4 -> 18;
                     case 5 -> 101;
                     default -> 98;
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
                     b = var11;
                     e = new String[32];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "üg½\u008b4¯¶\raä(\u009eî\u008eÎJ\"o\u001e\u0098!\u0091¸\u0090\u00072iò\náÀU®\u001b\u0096Æo¯Ý\u001f\u001dê\u0086\u0093\u000eûÅ\u008e\u0099\u0086ì\u0080úe\u0004Níyå\u0014µ#\u0085ö";
                     int var3 = "üg½\u008b4¯¶\raä(\u009eî\u008eÎJ\"o\u001e\u0098!\u0091¸\u0090\u00072iò\náÀU®\u001b\u0096Æo¯Ý\u001f\u001dê\u0086\u0093\u000eûÅ\u008e\u0099\u0086ì\u0080úe\u0004Níyå\u0014µ#\u0085ö"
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
                                    h = var4;
                                    j = new Integer[10];
                                    short var20 = 11322;
                                    o = -2147417850;
                                    long var65 = 18780775796104L ^ var13;
                                    int var39 = -1;
                                    k = var65;
                                    int var21 = -1116323190 - -((char)-5150);
                                    var39 = -1116192120 + -((char)-4223);
                                    int var66 = (int)var13;
                                    r = guid("00000036-0000-0000-C000-000000000046");
                                    int var22 = -1116323190 - -((char)-5154);
                                    var39 = 1116323190 - (char)-9774;
                                    int var67 = (int)var13;
                                    L = guid("0000000C-0000-0000-C000-000000000046");
                                    int var23 = -1116323190 - -((char)-5162);
                                    var39 = -1116192120 + -((char)-5486);
                                    int var68 = (int)var13;
                                    i = NativeLibrary.getInstance("combase");
                                    int var24 = -1116323190 - -((char)-5147);
                                    var39 = -1116323190 - -((char)-10680);
                                    int var69 = (int)var13;
                                    U = NativeLibrary.getInstance("ole32");
                                    int var25 = -1116323190 - -((char)-5131);
                                    var39 = -1116323190 - -((char)-14167);
                                    int var70 = (int)var13;
                                    Q = NativeLibrary.getInstance("kernel32");
                                    int var26 = -1116323190 - -((char)-5142);
                                    var39 = 1116323190 - (char)-7702;
                                    int var71 = (int)var13;
                                    d = NativeLibrary.getInstance("shcore");
                                    var39 = -1116323190 - -((char)-5161);
                                    int var72 = -1116323190 - -((char)-4272);
                                    int var93 = (int)var13;
                                    Z = i.getFunction("RoInitialize", 63);
                                    var39 = -1116323190 - -((char)-5138);
                                    int var73 = -1116323190 - -((char)-5746);
                                    int var94 = (int)var13;
                                    X = i.getFunction("RoGetActivationFactory", 63);
                                    var39 = -1116323190 - -((char)-5146);
                                    int var74 = -1116192120 + -((char)-8573);
                                    int var95 = (int)var13;
                                    f = i.getFunction("WindowsCreateString", 63);
                                    var39 = -1116323190 - -((char)-5132);
                                    int var75 = -1116192120 + -((char)-6336);
                                    int var96 = (int)var13;
                                    S = i.getFunction("WindowsDeleteString", 63);
                                    var39 = -1116323190 - -((char)-5136);
                                    int var76 = -1116323190 - -((char)-5886);
                                    int var97 = (int)var13;
                                    g = i.getFunction("WindowsGetStringRawBuffer", 63);
                                    var39 = -1116323190 - -((char)-5139);
                                    int var77 = -1116323190 - -((char)-7302);
                                    int var98 = (int)var13;
                                    P = U.getFunction("CoCreateInstance", 63);
                                    var39 = -1116323190 - -((char)-5149);
                                    int var78 = -1116323190 - -((char)-10811);
                                    int var99 = (int)var13;
                                    a = U.getFunction("CoTaskMemFree", 63);
                                    var39 = -1116323190 - -((char)-5144);
                                    int var79 = 1116192120 + (char)-10970;
                                    int var100 = (int)var13;
                                    z = Q.getFunction("GetSystemTimePreciseAsFileTime", 63);
                                    var39 = -1116323190 - -((char)-5155);
                                    int var80 = -1116192120 + -((char)-10943);
                                    int var101 = (int)var13;
                                    M = d.getFunction("CreateStreamOverRandomAccessStream", 63);
                                    c = ThreadLocal.withInitial(() -> false);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var103;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0005\u001bì\u008dûmÂ)ÊÁ\u0083×¾\"K¯";
                                 var3 = "\u0005\u001bì\u008dûmÂ)ÊÁ\u0083×¾\"K¯".length();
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

                  var8 = "ª#v\u0099½\u000f\u001e\u000ex\u0082bx\u0001~8\u0017Ù\u0019\u0015\u0083ox";
                  var10 = "ª#v\u0099½\u000f\u001e\u000ex\u0082bx\u0001~8\u0017Ù\u0019\u0015\u0083ox".length();
                  var7 = 7;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   static final class Inner_d extends Exception {
      final int v;
      private static final String a;

      Inner_d(String var1, int var2) {
         super(String.format(Locale.ROOT, a, var1, var2));

         long var3 = 125144784111829L;

         this.v = var2;
      }
      static {
         _vf_static: {
         char[] var10001 = "L,\\=\u001d\u0014p\f;F{L\u00059Yg$".toCharArray();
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
               case 0 -> 105;
               case 1 -> 95;
               case 2 -> 124;
               case 3 -> 91;
               case 4 -> 124;
               case 5 -> 125;
               default -> 28;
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
