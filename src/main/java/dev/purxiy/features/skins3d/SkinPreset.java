package dev.purxiy.features.skins3d;

import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_10726;
import javax.annotation.Nullable;

public enum SkinPreset {
   n("own", "Your skin", ((83311424426843L) ^ 77618508135312L), "Yours", "Your own skin, with its outer layer in real 3D", false, 1.0F, SkinPreset.Inner_b.P, -4222985, false),
   U("egirl", "E-Girl", ((83311424426843L) ^ 77618508135312L), "Original", "Split-dye hair down her back, a choker and platform boots", true, 0.95F, new SkinPreset.Inner_b(1.0F, 0.92F, 0.92F, 0.9F, 0.9F), -546605, false),
   G("stargazer", "Stargazer", ((83311424426843L) ^ 77618508135312L), "Original", "A hooded mage, stars stitched into the cloak, eyes that glow", false, 1.04F, new SkinPreset.Inner_b(1.0F, 1.07F, 1.08F, 1.02F, 1.02F), -3561473, false),
   L("shinobi", "Shinobi", ((83311424426843L) ^ 77618508135312L), "Original", "Hood and mask, a headband in the wind, a sword across the back", false, 1.0F, new SkinPreset.Inner_b(0.98F, 0.95F, 0.94F, 0.95F, 0.95F), -4883457, false),
   d("peter_griffin", "Peter Griffin", ((83311424426843L) ^ 77618508135312L), "Icon", "A round belly, wire glasses, a cleft chin and rolled-up sleeves", false, 1.0F, SkinPreset.Inner_b.P, -9262216, true),
   B("spiderman", "Spider-Man", ((83311424426843L) ^ 77618508135312L), "Icon", "Tom Holland's Homecoming suit, a detailed face and a removable cloth mask", false, 0.96F, SkinPreset.Inner_b.P, -2806984, true),
   e("mario", "Mario", ((83311424426843L) ^ 77618508135312L), "Icon", "Tiny voxels, a round nose, a scalloped moustache and stitched blue overalls", false, 0.84F, SkinPreset.Inner_b.P, -1235664, true),
   C("pikachu", "Pikachu", ((83311424426843L) ^ 77618508135312L), "Icon", "Black-tipped ears, red cheek pouches and a solid lightning-bolt tail", false, 0.5F, SkinPreset.Inner_b.P, -403385, true),
   g("spongebob", "SpongeBob", ((83311424426843L) ^ 77618508135312L), "Icon", "A tiny-voxel sponge, bright blue eyes, a big smile and square pants", true, 0.76F, SkinPreset.Inner_b.P, -6837, true),
   I("uwu_girl", "E-Girl 2", ((83311424426843L) ^ 77618508135312L), "Icon", "The UwU Girl: wavy brown hair, a pink cat headset and a soft grey hoodie", true, 0.96F, SkinPreset.Inner_b.P, -1261359, true);

   static final class_2960 T;
   static final class_2960 Q;
   static final class_2960 H;
   static final class_2960 q;
   public final String x;
   public final String N;
   public final String P;
   public final String c;
   public final boolean o;
   public final float t;
   public final SkinPreset.Inner_b h;
   public final int y;
   @Nullable
   private final class_2960 b;
   @Nullable
   private final class_2960 F;
   @Nullable
   private class_8685 u;
   @Nullable
   private class_8685 J;
   public static int S;
   private static String[] a;
   private static String[] f;
   private static final long[] i;
   private static final Integer[] j;

   private SkinPreset(
      String var3, String var4, int var5, String var6, int var7, byte var8, String var9, boolean var10, float var11, SkinPreset.Inner_b var12, int var13
   ) {
      this(var3, var4, (((long)var5 << 32 | (long)var7 << 40 >>> 32 | (long)var8 << 56 >>> 56) ^ 93376720967773L), var6, var9, var10, var11, var12, var13, false);

      long var14 = (long)var5 << 32 | (long)var7 << 40 >>> 32 | (long)var8 << 56 >>> 56;
      long var16 = var14 ^ 93376720967773L;

   }

   private SkinPreset(String var3, String var4, long var5, String var7, String var8, boolean var9, float var10, SkinPreset.Inner_b var11, int var12, boolean var13) {
      this.x = var3;
      this.N = var4;
      this.P = var7;
      this.c = var8;
      this.o = var9;
      this.t = var10;
      this.h = var11;
      this.y = var12;
      class_2960 var10001;
      if (var3.equals("own")) {
         var10001 = null;
      } else {
         String var14 = a(2076148800 - (char)-6416, 2076148800 - (char)-21509, (int)var5);
         var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.id(var14 + var3 + ".png");
      }

      this.b = var10001;
      if (var13) {
         int var23 = (int)var5;
         var10001 = dev.purxiy.loader.fabric.bridge.RenderBridge.id("models/skins3d/" + var3 + ".vxm");
      } else {
         var10001 = null;
      }

      this.F = var10001;
   }

   @Nullable
   public class_2960 texture() {
      return this == B && Skins3dSounds.unmasked() ? T : this.b;
   }

   @Nullable
   public class_2960 voxelModel() {
      return this == B && Skins3dSounds.unmasked() ? Q : this.F;
   }

   @Nullable
   public static class_2960 voxelModel(class_2960 var0) {
      if (var0.equals(T)) {
         return Q;
      } else {
         for (SkinPreset var4 : values()) {
            if (var0.equals(var4.b)) {
               return var4.F;
            }
         }

         return null;
      }
   }

   @Nullable
   public static SkinPreset sculpted(class_2960 var0) {
      if (var0.equals(T)) {
         return B;
      } else {
         for (SkinPreset var4 : values()) {
            if (var4.F != null && var0.equals(var4.b)) {
               return var4;
            }
         }

         return null;
      }
   }

   static boolean spiderTexture(class_2960 var0) {
      return var0.equals(B.b) || var0.equals(T);
   }

   public class_8685 dress(class_8685 var1) {
      long var2 = 82011287992915L;
      class_2960 var4 = this.texture();
      if (var4 == null) {
         return var1;
      } else {
         if (var1 != this.u || this.J == null || !this.J.comp_1626().comp_3627().equals(var4)) {
            class_10726 var10000 = null;
            String var10002 = this.x;
            String var9;
            if (var4.equals(T)) {
               var9 = "_unmasked";
            } else {
               var9 = "";
            }

            String var6 = var9;
            String var7 = var10002;
            int var8 = 1112522160 - 11720;
            int var10 = -1112522160 - -7375;
            int var11 = (int)var2;
            var10000 = new class_10726(dev.purxiy.loader.fabric.bridge.RenderBridge.id("skins3d/" + var7 + var6), var4);
            class_10726 var5 = var10000;
            this.J = new class_8685(var5, var1.comp_1627(), var1.comp_1628(), this.o ? class_7920.field_41122 : class_7920.field_41123, var1.comp_1630());
            this.u = var1;
         }

         return this.J;
      }
   }

   public static String[] labels() {
      SkinPreset[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].N;
      }

      return var1;
   }

   public static SkinPreset byLabel(String var0) {
      for (SkinPreset var4 : values()) {
         if (var4.N.equals(var0)) {
            return var4;
         }
      }

      return n;
   }

   @Nullable
   public static SkinPreset byKey(String var0) {
      for (SkinPreset var4 : values()) {
         if (var4.x.equalsIgnoreCase(var0) || var4.N.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return null;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 83311424426843L;
      long var15 = var13 ^ 77618508135312L;
      long var10001 = var13 ^ 20319520842701L;
      int var19 = (int)((var13 ^ 20319520842701L) >>> 32);
      int var20 = (int)((var13 ^ 20319520842701L) << 32 >>> 40);
      int var21 = (int)(var10001 << 56 >>> 56);
      initStrings();
                     long[] var4 = new long[5];
                     int var1 = 0;
                     String var2 = "4þ¨ì®ë\u001b¤üd\u009aÁ`\u0001LT\u001dÈ\bòr5Yø";
                     int var3 = "4þ¨ì®ë\u001b¤üd\u009aÁ`\u0001LT\u001dÈ\bòr5Yø".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var40 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var4;
                        int var41 = var1++;
                        long var55 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var81 = -1;

                        while (true) {
                           long var94 = var55 ^ var13;
                           switch (var81) {
                              case 0:
                                 var26[var41] = var94;
                                 if (var0 >= var3) {
                                    i = var4;
                                    j = new Integer[5];
                                    int var57 = -1943768100 + -3354;
                                    int var83 = 1943768100 + 15675;
                                    int var95 = (int)var13;
                                    int var96 = -1943768100 + -3309;
                                    int var115 = -1943768100 + -8051;
                                    int var135 = (int)var13;
                                    var115 = -1943768100 + -3307;
                                    var135 = -1943768100 + -10858;
                                    int var189 = (byte)var21;

                                    int var58 = -1943768100 + -3294;
                                    int var84 = 1943768100 + 12246;
                                    int var97 = (int)var13;
                                    int var98 = -1943768100 + -3297;
                                    var115 = -1943768100 + -8952;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3304;
                                    var135 = 1943768100 + 11289;
                                    var189 = (int)var13;
                                    int var191 = (byte)var21;

                                    int var59 = -1943768100 + -3323;
                                    int var85 = 1943768100 - 313;
                                    int var99 = (int)var13;
                                    int var100 = -1943768100 + -3322;
                                    var115 = -1943768100 + -12490;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3302;
                                    var135 = 1943768100 + 6131;
                                    var191 = (int)var13;
                                    int var193 = (byte)var21;

                                    int var60 = -1943768100 + -3295;
                                    int var86 = 1943768100 - 2603;
                                    int var101 = (int)var13;
                                    int var102 = -1943768100 + -3353;
                                    var115 = -1943768100 + -22699;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3355;
                                    var135 = -1943768100 - -1706;
                                    var193 = (int)var13;
                                    int var195 = (byte)var21;

                                    int var61 = -1943768100 + -3305;
                                    int var87 = -1943768100 + -3144;
                                    int var103 = (int)var13;
                                    int var104 = -1943768100 + -3332;
                                    var115 = -1943768100 + -24163;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3326;
                                    var135 = 1943768100 + 6876;
                                    var195 = (int)var13;
                                    var195 = 1943768100 + 16800;

                                    int var62 = -1943768100 + -3325;
                                    int var88 = 1943768100 + 13457;
                                    int var105 = (int)var13;
                                    int var106 = -1943768100 + -3328;
                                    var115 = -1943768100 - -2392;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3293;
                                    var135 = 1943768100 + 11979;
                                    var195 = (int)var13;
                                    var195 = 1943768100 + 7120;

                                    int var63 = -1943768100 + -3301;
                                    int var89 = 1943768100 + 12353;
                                    int var107 = (int)var13;
                                    int var108 = -1943768100 + -3310;
                                    var115 = 1943768100 + 2302;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3303;
                                    var135 = 1943768100 + 28993;
                                    var195 = (int)var13;
                                    var195 = 1943768100 + 13631;

                                    int var64 = -1943768100 + -3314;
                                    int var90 = 1943768100 + 6772;
                                    int var109 = (int)var13;
                                    int var110 = -1943768100 + -3336;
                                    var115 = -1943768100 + -22903;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3320;
                                    var135 = -1943768100 + -20381;
                                    var195 = (int)var13;
                                    var195 = 1943768100 + 28169;

                                    int var65 = -1943768100 + -3300;
                                    int var91 = -1943768100 + -10044;
                                    int var111 = (int)var13;
                                    int var112 = -1943768100 + -3296;
                                    var115 = 1943768100 - 1832;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3299;
                                    var135 = -1943768100 + -25171;
                                    var195 = (int)var13;
                                    var195 = 1943768100 + 8257;

                                    int var66 = -1943768100 + -3333;
                                    int var92 = -1943768100 + -8693;
                                    int var113 = (int)var13;
                                    int var114 = -1943768100 + -3339;
                                    var115 = -1943768100 + -28318;
                                    var135 = (int)var13;
                                    var115 = -1943768100 + -3311;
                                    var135 = 1943768100 + 18044;
                                    var195 = (int)var13;
                                    var195 = -1943768100 + -6997;

                                    int var27 = -1943768100 + -3308;
                                    int var43 = 1943768100 + 25905;
                                    int var67 = (int)var13;
                                    T = dev.purxiy.loader.fabric.bridge.RenderBridge.id("textures/skins3d/spiderman_unmasked.png");
                                    int var28 = -1943768100 + -3337;
                                    int var44 = -1943768100 + -17740;
                                    int var68 = (int)var13;
                                    Q = dev.purxiy.loader.fabric.bridge.RenderBridge.id("models/skins3d/spiderman_unmasked.vxm");
                                    int var29 = -1943768100 + -3315;
                                    int var45 = 1943768100 + 23689;
                                    int var69 = (int)var13;
                                    H = dev.purxiy.loader.fabric.bridge.RenderBridge.id("models/skins3d/spiderman_mask_shell.vxm");
                                    int var30 = -1943768100 + -3349;
                                    int var46 = 1943768100 + 12764;
                                    int var70 = (int)var13;
                                    q = dev.purxiy.loader.fabric.bridge.RenderBridge.id("models/skins3d/spiderman_mask_dropped.vxm");
                                    break label44;
                                 }
                                 break;
                              default:
                                 var26[var41] = var94;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "þ:<8îiÇ\u001f\u0016®i³\u0080UÞ1";
                                 var3 = "þ:<8îiÇ\u001f\u0016®i³\u0080UÞ1".length();
                                 var0 = 0;
                           }

                           int var42 = var0;
                           var0 += 8;
                           var5 = var2.substring(var42, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var4;
                           var41 = var1++;
                           var55 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var81 = 0;
                        }
                     }
   }

   private static void initStrings() {
      if (f != null) { return; }
      String[] var11 = new String[56];
      int var9 = 0;
      String var8 = "\u0011;_ù\u0014Û»b\u008cÝ\u00132fö\nºÄïßåfËK\"\u0017\u0017\u009c³\u001fÝÞ+\u0000qå\u009f9\u0089\u001d\t6Þ>\bÁ\"ðfk.{å\u0097oôÒJàí3Ñï>\u0012\u0012\u0081ðþÏir+d@Ý¤!\u00adúAðN{\u008dÌ\u000eÑt}¢\u0082\u008e£¡Yw\ri\u001eÜHê×\u0085JKèl'!\u0006 \u0002Q\u0082\n\u0014\u0005À³qq\u0080\t»\u0086Ð{Í^Ïµ£\u0005>\f\u008e\u0082{\t¨\b\u009c6\u008fh\u009bù&\tÆÚqh6§\u0088\u0004d\u0004µ\u008cFÓ\u0005\u009c\u001dÌyL\t\u009e\u0002^sÓÄ\u0014hÓ\u0007\u0005á/\u00107«\u008e\u0005)\u00ad~k\u001e\nzKàPÀü{¸\u009bb\bÅy3d¬pk\"\t\u009d~4`U9Ø]E\t¸¿\u0094\\EºÞ)\u0081>\u0088\u009dÀvG+%\u001a:9!in\u009b½¦LÒ52\u008c?\u0005Xªu¸c%¦\u0017hZß\u0081Z\r;JR!ó!\u00110çç\u0019<Júù\u008dÿ´4_Þ¿½Gý\u0007/Ê+_ý¢B\u0004¡\nN{\b[ø[g»eÕ5?:\u0093£\u001aÀÃ \u00ad\u0093\u000b\u00139\u0096mònì\u0005AÐ\u0001\u0004×íç8þe´ym\"\u0018B\u0003£÷\u0012\u0091ÙUØ>L\u0011)E\u0002\u007føve\tÌµåíé:\u009a\u0005\u0093ì9\u0012 è u\u0001·\u0087fyN\u0097©J\u0007\fT=\u009br?Yí=À\u001f9BRs}I|\thy÷¤44 (Á\u0080\u008f,\u0099Â!ÖÖ9[\u0091FCo'\u009b\u0091(ö|\bÆ9d¬Ç_\u0004\u0015¬$ÐÓý7¢\u0014\u0014Ó³IÏ\u001d\u0089ü»`òi|´\u0005úV\u0007\u0092\u0016¼À\u000bU\u0098\u0003'U÷<\u0001\u009cÞû,õådHöo\u0084©°\u008aÑþeªþÎç\u0094w?4\u0019kt\u0099ðZÓë'ÝµÛÐ,>b\u0011¸¼\u0012¦sÿ\u001d\u000b5\u000eÀ¼ò\\\u000b\u0090Ô\b^w\u009e,óÁå½\u0005A1e!\u0002\u0003õ}\u00adIzI\u0003¨\u00152\bþ\u009c¯\u0099\u008cÄõ\u009bè ÙJñ¬\u0083&¬d\u0090±áÏIÜÂb\u001d\u008aiäA\u009eô:ð\u009fFÅÃj¼\u0080è\u008ekö¯ó#\u008eÏÍ\u0000e'ê\u0018\b\u009c·\u0084@\u001f\u001bMº\bÉ3h\u0083LÁ÷F\t\u0092ïwhÑÒ\u009bt\f%Â]\u0003o\u0019;j_ñ`uÆR&fB\u0089\u001fÖ®Ç'¸µ&\u009dr\u0082Úþ\u0082\u0084Ï\u001bà¦Ô\u0007ð\u0013ôd\u0006Å=CÅ,Zë\",MóSA®ÎPÌ\böî\u0018æÈ²\u0084\u001d(ÛÔèXÓ^ÞlÝMaS\u0014p\u009c;ûÏd\u00ad\u0017nVÕáÍàîu\tA=+Ò¤ÐAj\u0016^Ï\r\n\u000fÌ\u0085Ât!Xm3\u0011íiwÑ\u0010\u0016\bQf\u007f\rª0/|\r1·Óy\u000fÕ=*Xà\n\"éH\u0081AtNïöÐ1¿\u0094\tGK®5\u008d¶¦³\u008c§\u0086¢ÃÎNðBw=\rLXØÁ]\n×\u0007B÷¢:\b¼\u008fT\u0010d½\n\u0002K>\u008cDùÞ»\u000e\u00000Ñ¾bÁQ\u008eL°4\u0086\u0005¸îï\u000e¨D\u00857$G_¦\u001ecT§²\u0013Óhi«ìF]\u007fmáYHD\u009eäö#µÐ\u009e\u0006\f-ÁQ»C£\u0087z¢làß\n\u0012¢\u0090\u0004k\u008fo\u0096ùI\u0001Xê\u0011sSùù\u0085\u008fl\tÒ]Ñ\u0092æ¤ÿ\u009fL\b \u001b$\u001bTê(Ä\r =Õ(Ï\u0080\u0005\u0010{§nÊe\t\u0095þ=â\u007f®ÈÚ®\u0011´të\u0010\u0082æiÅÖ)X¬\u000f%'Àa\u0007ÖÞuóxÓc\u00037zñ\u0007\u0018ê\u0088uÇ\u0003\u0094\u0004/I\u0089ß\u0004Óã\u008a>";
      int var10 = "\u0011;_ù\u0014Û»b\u008cÝ\u00132fö\nºÄïßåfËK\"\u0017\u0017\u009c³\u001fÝÞ+\u0000qå\u009f9\u0089\u001d\t6Þ>\bÁ\"ðfk.{å\u0097oôÒJàí3Ñï>\u0012\u0012\u0081ðþÏir+d@Ý¤!\u00adúAðN{\u008dÌ\u000eÑt}¢\u0082\u008e£¡Yw\ri\u001eÜHê×\u0085JKèl'!\u0006 \u0002Q\u0082\n\u0014\u0005À³qq\u0080\t»\u0086Ð{Í^Ïµ£\u0005>\f\u008e\u0082{\t¨\b\u009c6\u008fh\u009bù&\tÆÚqh6§\u0088\u0004d\u0004µ\u008cFÓ\u0005\u009c\u001dÌyL\t\u009e\u0002^sÓÄ\u0014hÓ\u0007\u0005á/\u00107«\u008e\u0005)\u00ad~k\u001e\nzKàPÀü{¸\u009bb\bÅy3d¬pk\"\t\u009d~4`U9Ø]E\t¸¿\u0094\\EºÞ)\u0081>\u0088\u009dÀvG+%\u001a:9!in\u009b½¦LÒ52\u008c?\u0005Xªu¸c%¦\u0017hZß\u0081Z\r;JR!ó!\u00110çç\u0019<Júù\u008dÿ´4_Þ¿½Gý\u0007/Ê+_ý¢B\u0004¡\nN{\b[ø[g»eÕ5?:\u0093£\u001aÀÃ \u00ad\u0093\u000b\u00139\u0096mònì\u0005AÐ\u0001\u0004×íç8þe´ym\"\u0018B\u0003£÷\u0012\u0091ÙUØ>L\u0011)E\u0002\u007føve\tÌµåíé:\u009a\u0005\u0093ì9\u0012 è u\u0001·\u0087fyN\u0097©J\u0007\fT=\u009br?Yí=À\u001f9BRs}I|\thy÷¤44 (Á\u0080\u008f,\u0099Â!ÖÖ9[\u0091FCo'\u009b\u0091(ö|\bÆ9d¬Ç_\u0004\u0015¬$ÐÓý7¢\u0014\u0014Ó³IÏ\u001d\u0089ü»`òi|´\u0005úV\u0007\u0092\u0016¼À\u000bU\u0098\u0003'U÷<\u0001\u009cÞû,õådHöo\u0084©°\u008aÑþeªþÎç\u0094w?4\u0019kt\u0099ðZÓë'ÝµÛÐ,>b\u0011¸¼\u0012¦sÿ\u001d\u000b5\u000eÀ¼ò\\\u000b\u0090Ô\b^w\u009e,óÁå½\u0005A1e!\u0002\u0003õ}\u00adIzI\u0003¨\u00152\bþ\u009c¯\u0099\u008cÄõ\u009bè ÙJñ¬\u0083&¬d\u0090±áÏIÜÂb\u001d\u008aiäA\u009eô:ð\u009fFÅÃj¼\u0080è\u008ekö¯ó#\u008eÏÍ\u0000e'ê\u0018\b\u009c·\u0084@\u001f\u001bMº\bÉ3h\u0083LÁ÷F\t\u0092ïwhÑÒ\u009bt\f%Â]\u0003o\u0019;j_ñ`uÆR&fB\u0089\u001fÖ®Ç'¸µ&\u009dr\u0082Úþ\u0082\u0084Ï\u001bà¦Ô\u0007ð\u0013ôd\u0006Å=CÅ,Zë\",MóSA®ÎPÌ\böî\u0018æÈ²\u0084\u001d(ÛÔèXÓ^ÞlÝMaS\u0014p\u009c;ûÏd\u00ad\u0017nVÕáÍàîu\tA=+Ò¤ÐAj\u0016^Ï\r\n\u000fÌ\u0085Ât!Xm3\u0011íiwÑ\u0010\u0016\bQf\u007f\rª0/|\r1·Óy\u000fÕ=*Xà\n\"éH\u0081AtNïöÐ1¿\u0094\tGK®5\u008d¶¦³\u008c§\u0086¢ÃÎNðBw=\rLXØÁ]\n×\u0007B÷¢:\b¼\u008fT\u0010d½\n\u0002K>\u008cDùÞ»\u000e\u00000Ñ¾bÁQ\u008eL°4\u0086\u0005¸îï\u000e¨D\u00857$G_¦\u001ecT§²\u0013Óhi«ìF]\u007fmáYHD\u009eäö#µÐ\u009e\u0006\f-ÁQ»C£\u0087z¢làß\n\u0012¢\u0090\u0004k\u008fo\u0096ùI\u0001Xê\u0011sSùù\u0085\u008fl\tÒ]Ñ\u0092æ¤ÿ\u009fL\b \u001b$\u001bTê(Ä\r =Õ(Ï\u0080\u0005\u0010{§nÊe\t\u0095þ=â\u007f®ÈÚ®\u0011´të\u0010\u0082æiÅÖ)X¬\u000f%'Àa\u0007ÖÞuóxÓc\u00037zñ\u0007\u0018ê\u0088uÇ\u0003\u0094\u0004/I\u0089ß\u0004Óã\u008a>"
         .length();
      char var7 = '\'';
      int var24 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var24, var24 + var7);
         byte var31 = -1;

         while (true) {
            char[] var49;
            label65: {
               char[] var33 = var10000.toCharArray();
               int var10003 = var33.length;
               int var12 = 0;
               var49 = var33;
               int var36 = var10003;
               char[] var73;
               int var10004;
               if (var10003 <= 1) {
                  var73 = var33;
                  var10004 = var12;
               } else {
                  var49 = var33;
                  var36 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var73 = var33;
                  var10004 = var12;
               }

               while (true) {
                  var73[var10004] = (char)(var73[var10004] ^ switch (var12 % 7) {
                     case 0 -> 95;
                     case 1 -> 16;
                     case 2 -> 20;
                     case 3 -> 33;
                     case 4 -> 127;
                     case 5 -> 72;
                     default -> 104;
                  });
                  var12++;
                  if (var36 == 0) {
                     var10004 = var36;
                     var73 = var49;
                  } else {
                     if (var36 <= var12) {
                        break;
                     }

                     var73 = var49;
                     var10004 = var12;
                  }
               }
            }

            String var80 = new String(var49).intern();
            switch (var31) {
               case 0:
                  var11[var9++] = var80;
                  if ((var24 += var7) >= var10) {
                     a = var11;
                     f = new String[56];
                     break label70;
                  }

                  var7 = var8.charAt(var24);
                  break;
               default:
                  var11[var9++] = var80;
                  if ((var24 += var7) < var10) {
                     var7 = var8.charAt(var24);
                     continue label70;
                  }

                  var8 = "æ¾\u0093É\fuM8SãóL/Æ·úB5Yu/~³à²ÐÓU(\u0089½n)\u0080,×\u007f\u001f%\u009b\u0083A×\u009ayé÷;<\u0099ÐåºÚk¨µ/Û¬\u0087\u0010ý\u001cùøçDÂèÄ¨7\u0017\u0089)\u009fÀ¨ÜlMÄ\u0091$¹Ïý\u0005A\u008c®Ô\u0082}\u001d²Q\u0016{ó\\Ç¿\u0088¨\u008cðë>\b\u008a\u0006I}G\u0016";
                  var10 = "æ¾\u0093É\fuM8SãóL/Æ·úB5Yu/~³à²ÐÓU(\u0089½n)\u0080,×\u007f\u001f%\u009b\u0083A×\u009ayé÷;<\u0099ÐåºÚk¨µ/Û¬\u0087\u0010ý\u001cùøçDÂèÄ¨7\u0017\u0089)\u009fÀ¨ÜlMÄ\u0091$¹Ïý\u0005A\u008c®Ô\u0082}\u001d²Q\u0016{ó\\Ç¿\u0088¨\u008cðë>\b\u008a\u0006I}G\u0016"
                     .length();
                  var7 = 'K';
                  var24 = -1;
            }

            var10000 = var8.substring(++var24, var24 + var7);
            var31 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      initStrings();
      int var3 = (var0 ^ var2 ^ -19029) & 65535;
      if (f[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 66;
            case 1 -> 183;
            case 2 -> 195;
            case 3 -> 155;
            case 4 -> 250;
            case 5 -> 182;
            case 6 -> 29;
            case 7 -> 12;
            case 8 -> 0;
            case 9 -> 83;
            case 10 -> 217;
            case 11 -> 45;
            case 12 -> 90;
            case 13 -> 145;
            case 14 -> 97;
            case 15 -> 159;
            case 16 -> 192;
            case 17 -> 80;
            case 18 -> 191;
            case 19 -> 33;
            case 20 -> 178;
            case 21 -> 22;
            case 22 -> 170;
            case 23 -> 60;
            case 24 -> 223;
            case 25 -> 235;
            case 26 -> 247;
            case 27 -> 100;
            case 28 -> 28;
            case 29 -> 119;
            case 30 -> 6;
            case 31 -> 35;
            case 32 -> 188;
            case 33 -> 16;
            case 34 -> 102;
            case 35 -> 244;
            case 36 -> 59;
            case 37 -> 62;
            case 38 -> 43;
            case 39 -> 89;
            case 40 -> 211;
            case 41 -> 224;
            case 42 -> 251;
            case 43 -> 120;
            case 44 -> 176;
            case 45 -> 255;
            case 46 -> 204;
            case 47 -> 27;
            case 48 -> 220;
            case 49 -> 141;
            case 50 -> 175;
            case 51 -> 185;
            case 52 -> 91;
            case 53 -> 190;
            case 54 -> 105;
            case 55 -> 148;
            case 56 -> 111;
            case 57 -> 70;
            case 58 -> 254;
            case 59 -> 96;
            case 60 -> 52;
            case 61 -> 131;
            case 62 -> 233;
            case 63 -> 13;
            case 64 -> 142;
            case 65 -> 167;
            case 66 -> 63;
            case 67 -> 78;
            case 68 -> 24;
            case 69 -> 56;
            case 70 -> 193;
            case 71 -> 54;
            case 72 -> 207;
            case 73 -> 40;
            case 74 -> 73;
            case 75 -> 65;
            case 76 -> 229;
            case 77 -> 240;
            case 78 -> 212;
            case 79 -> 187;
            case 80 -> 98;
            case 81 -> 165;
            case 82 -> 106;
            case 83 -> 124;
            case 84 -> 139;
            case 85 -> 114;
            case 86 -> 93;
            case 87 -> 117;
            case 88 -> 154;
            case 89 -> 86;
            case 90 -> 153;
            case 91 -> 21;
            case 92 -> 107;
            case 93 -> 152;
            case 94 -> 46;
            case 95 -> 17;
            case 96 -> 134;
            case 97 -> 18;
            case 98 -> 128;
            case 99 -> 137;
            case 100 -> 216;
            case 101 -> 123;
            case 102 -> 199;
            case 103 -> 241;
            case 104 -> 221;
            case 105 -> 249;
            case 106 -> 164;
            case 107 -> 227;
            case 108 -> 166;
            case 109 -> 55;
            case 110 -> 4;
            case 111 -> 2;
            case 112 -> 68;
            case 113 -> 253;
            case 114 -> 157;
            case 115 -> 67;
            case 116 -> 242;
            case 117 -> 36;
            case 118 -> 110;
            case 119 -> 49;
            case 120 -> 146;
            case 121 -> 15;
            case 122 -> 206;
            case 123 -> 234;
            case 124 -> 172;
            case 125 -> 238;
            case 126 -> 10;
            case 127 -> 44;
            case 128 -> 71;
            case 129 -> 50;
            case 130 -> 76;
            case 131 -> 41;
            case 132 -> 214;
            case 133 -> 47;
            case 134 -> 210;
            case 135 -> 23;
            case 136 -> 122;
            case 137 -> 3;
            case 138 -> 179;
            case 139 -> 171;
            case 140 -> 132;
            case 141 -> 113;
            case 142 -> 48;
            case 143 -> 133;
            case 144 -> 1;
            case 145 -> 168;
            case 146 -> 34;
            case 147 -> 51;
            case 148 -> 186;
            case 149 -> 215;
            case 150 -> 130;
            case 151 -> 79;
            case 152 -> 230;
            case 153 -> 8;
            case 154 -> 99;
            case 155 -> 173;
            case 156 -> 39;
            case 157 -> 219;
            case 158 -> 203;
            case 159 -> 108;
            case 160 -> 180;
            case 161 -> 112;
            case 162 -> 143;
            case 163 -> 57;
            case 164 -> 208;
            case 165 -> 197;
            case 166 -> 196;
            case 167 -> 177;
            case 168 -> 88;
            case 169 -> 103;
            case 170 -> 109;
            case 171 -> 194;
            case 172 -> 20;
            case 173 -> 72;
            case 174 -> 198;
            case 175 -> 95;
            case 176 -> 136;
            case 177 -> 135;
            case 178 -> 26;
            case 179 -> 151;
            case 180 -> 53;
            case 181 -> 236;
            case 182 -> 127;
            case 183 -> 163;
            case 184 -> 232;
            case 185 -> 75;
            case 186 -> 209;
            case 187 -> 64;
            case 188 -> 237;
            case 189 -> 189;
            case 190 -> 243;
            case 191 -> 101;
            case 192 -> 174;
            case 193 -> 245;
            case 194 -> 31;
            case 195 -> 25;
            case 196 -> 77;
            case 197 -> 246;
            case 198 -> 225;
            case 199 -> 9;
            case 200 -> 140;
            case 201 -> 30;
            case 202 -> 85;
            case 203 -> 218;
            case 204 -> 115;
            case 205 -> 38;
            case 206 -> 200;
            case 207 -> 5;
            case 208 -> 92;
            case 209 -> 11;
            case 210 -> 126;
            case 211 -> 156;
            case 212 -> 226;
            case 213 -> 184;
            case 214 -> 74;
            case 215 -> 19;
            case 216 -> 202;
            case 217 -> 160;
            case 218 -> 222;
            case 219 -> 213;
            case 220 -> 144;
            case 221 -> 248;
            case 222 -> 82;
            case 223 -> 121;
            case 224 -> 138;
            case 225 -> 14;
            case 226 -> 7;
            case 227 -> 205;
            case 228 -> 149;
            case 229 -> 228;
            case 230 -> 147;
            case 231 -> 181;
            case 232 -> 116;
            case 233 -> 125;
            case 234 -> 37;
            case 235 -> 239;
            case 236 -> 169;
            case 237 -> 94;
            case 238 -> 252;
            case 239 -> 104;
            case 240 -> 42;
            case 241 -> 158;
            case 242 -> 32;
            case 243 -> 118;
            case 244 -> 61;
            case 245 -> 129;
            case 246 -> 231;
            case 247 -> 87;
            case 248 -> 150;
            case 249 -> 69;
            case 250 -> 201;
            case 251 -> 84;
            case 252 -> 81;
            case 253 -> 58;
            case 254 -> 162;
            default -> 161;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12298;
      if (j[var3] == null) {
         j[var3] = (int)(i[var3] ^ var1);
      }

      return j[var3];
   }

   public static record Inner_b(float p, float Y, float M, float w, float b, float y, float q) {
      public static final SkinPreset.Inner_b P = new SkinPreset.Inner_b(1.0F, 1.0F, 1.0F, 1.0F, 1.0F);

      public Inner_b(float var1, float var2, float var3, float var4, float var5) {
         this(var1, var1, var1, var2, var3, var4, var5);
      }

      public float scale(float var1) {
         return var1 * 32.0F / (24.0F + 8.0F * this.Y);
      }

      public float headWidth() {
         return this.p;
      }

      public float headHeight() {
         return this.Y;
      }

      public float headDepth() {
         return this.M;
      }

      public float bodyWidth() {
         return this.w;
      }

      public float bodyDepth() {
         return this.b;
      }

      public float legWidth() {
         return this.y;
      }

      public float legDepth() {
         return this.q;
      }
   }
}
