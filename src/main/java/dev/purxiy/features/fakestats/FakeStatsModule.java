package dev.purxiy.features.fakestats;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_S;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.Locale;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class FakeStatsModule extends FeatureModule implements MixinListener_S.q {
   private static final int Q;
   private static final int T;
   private static final String[] p;
   private static final String[] A;
   private static final String[] a;
   private static final String[] b;
   private static final String[] U;
   public final dev.purxiy.core.setting.ModeSetting u;
   public final StringSetting N;
   public final dev.purxiy.core.setting.NumberSetting F;
   public final StringSetting g;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final StringSetting P;
   public final dev.purxiy.core.setting.NumberSetting q;
   public final StringSetting j;
   public final dev.purxiy.core.setting.NumberSetting J;
   public final StringSetting z;
   public final dev.purxiy.core.setting.NumberSetting s;
   public final BooleanSetting L;
   public final BooleanSetting V;
   private double n;
   private String y;
   private int W;
   private int B;
   public static boolean v;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;

   public FakeStatsModule() {
      super("fake_stats", "FakeStats", "Your sidebar shows the money, shards and kills you type. Only on your screen", "chart-column");

      long var1 = 21250039993728L;
      long var3 = var1 ^ 15625135843928L;
      long var10001 = var1 ^ 27439092116674L;
      int var5 = (int)((var1 ^ 27439092116674L) >>> 32);
      int var6 = (int)((var1 ^ 27439092116674L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      int var8 = 1458153750 + 26437;

      this.y = "";
      String[] var120 = new String[2];
      var120[0] = "By position";
      var120[1] = "By name";
      this.u = this.mode(
         "match",
         "Find lines",
         "By position counts lines from the top (DonutSMP has no labels); By name looks for words such as Money or Kills",
         "By position",
         var120
      );
      int var9 = 1458153750 + 26461;
      this.section("Money");
      this.N = this.p("money", "Money", var3, "Your fake balance, such as 1m, 250k or 1500. Empty leaves it alone", "1m");
      this.F = this.j(var5, "money_line", "Money line", 1, (char)var6, (char)var7);
      int var10 = 1458153750 + 26415;
      this.section("Shards");
      this.g = this.p("shards", "Shards", var3, "Empty leaves the shards alone", "");
      this.l = this.j(var5, "shards_line", "Shards line", 2, (char)var6, (char)var7);
      int var11 = 1458153750 + 26473;
      this.section("Kills");
      this.P = this.p("kills", "Kills", var3, "Empty leaves the kills alone", "");
      this.q = this.j(var5, "kills_line", "Kills line", 3, (char)var6, (char)var7);
      int var12 = 1458153750 + 26423;
      this.section("Deaths");
      this.j = this.p("deaths", "Deaths", var3, "Empty leaves the deaths alone", "");
      this.J = this.j(var5, "deaths_line", "Deaths line", 4, (char)var6, (char)var7);
      int var13 = 1458153750 + 26459;
      this.section("Playtime");
      this.z = this.p("playtime", "Playtime", var3, "Any text, such as 365d 12h. Empty leaves it alone", "");
      this.s = this.j(var5, "playtime_line", "Playtime line", 5, (char)var6, (char)var7);
      int var14 = 1458153750 + 26422;
      this.section("Commands");
      this.L = this.bool("balance_command", "Answer /bal", "/bal, /balance and /money show your fake balance", true);
      this.V = this.bool("deduct_on_pay", "Pay from balance", "FakePay takes what you pay off the balance", true);
   }

   private StringSetting p(String var1, String var2, long var3, String var5, String var6) {
      short var10007 = 21664;
      long var10008 = 7386292763522409056L ^ var3;
      return this.add(new StringSetting(var1, var2, var5, var6, 32));
   }

   private dev.purxiy.core.setting.NumberSetting j(int var1, String var2, String var3, int var4, char var5, char var6) {
      int var1x = 0;
      long var7 = (long)var1 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var10001 = var7 ^ 93488090848312L;
      int var9 = (int)((var7 ^ 93488090848312L) >>> 48);
      int var10 = (int)((var7 ^ 93488090848312L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      dev.purxiy.core.setting.NumberSetting var12 = this.number(
         var2, var3, a(-4456380 - -((char)-17317), 4456380 - (char)-14329, (int)var7), (double)var4, 1.0, 15.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.INTEGER
      );
      var12.visibleWhen(() -> {
         long var4x = (long)var1x << 48 | (long)var10 << 32 >>> 16 | (long)var11 << 48 >>> 48;
         return this.u.is(a(466478130 + (char)-17257, -466609200 - -((char)-1856), (int)var4x));
      });
      return var12;
   }

   @Override
   protected void onEnable() {
      long var1 = 102104655783218L;
      long var3 = var1 ^ 55486084644143L;
      this.i(var3);
   }

   private void i(long var1) {
      double var6;
      label14: {
         this.y = this.N.get();
         boolean var3 = false;
         double var4 = FakestatsHelper_X.parse(this.y);
         var6 = var4;
         if (!var3) {
            if (!Double.isFinite(var4)) {
               var6 = 0.0;
               break label14;
            }

            var6 = 0.0;
         }

         var6 = Math.max(var6, var4);
      }

      this.n = var6;
   }

   private void K(long var1) {
      long var3 = var1 ^ 116045066722366L;
      boolean var5 = false;
      if (!this.N.get().equals(this.y)) {
         this.i(var3);
      }
   }

   @Override
   public boolean paysFromBalance() {
      return this.enabled() && this.V.enabled() && !this.N.get().isBlank();
   }

   @Override
   public double balance() {
      long var1 = 76312391116251L;
      long var3 = var1 ^ 72871903601144L;
      this.K(var3);
      return this.n;
   }

   @Override
   public void pay(double var1) {
      long var3 = 35148868099697L;
      long var5 = var3 ^ 27310234753618L;
      this.K(var5);
      this.n = Math.max(0.0, this.n - Math.max(0.0, var1));
   }

   @Override
   public void beginSidebar() {
      this.W = 0;
      this.B = 0;
   }

   @Override
   public class_2561 lineForWidth(class_2561 var1) {
      long var2 = 103874875189068L;
      long var4 = var2 ^ 86589205230583L;
      return this.enabled() ? this.n(var1, true, var4) : var1;
   }

   @Override
   public class_2561 lineForDraw(class_2561 var1) {
      long var2 = 103308861493127L;
      long var4 = var2 ^ 84991633857340L;
      return this.enabled() ? this.n(var1, false, var4) : var1;
   }

   private class_2561 n(class_2561 var1, boolean var2, long var3) {
      FakeStatsModule var18 = null;
      int var19 = 0;
      FakeStatsModule var24 = null;
      long var5 = var3 ^ 25945037836440L;
      long var7 = var3 ^ 92861946443081L;
      String var13 = class_124.method_539(var1.getString());
      byte var12 = 0;
      String var10000 = var13;
      if (var12 == 0) {
         if (var13 == null) {
            return var1;
         }

         var10000 = var13;
      }

      label81: {
         int var10001;
         label80: {
            label86: {
               boolean var17 = var10000.isBlank();
               if (var12 == 0) {
                  if (var17) {
                     return var1;
                  }

                  var18 = this;
                  var10001 = var12;
                  if (var3 <= 0L) {
                     break label80;
                  }

                  if (var12 != 0) {
                     break label86;
                  }

                  this.K(var5);
                  var17 = var2;
               }

               if (var17) {
                  var19 = this.W++;
                  break label81;
               }

               var18 = this;
            }

            var10001 = var18.B;
         }

         var19 = var10001;
         var18.B = var10001 + 1;
      }

      int var14 = var19;
      String var15 = var13.toLowerCase(Locale.ROOT);
      FakeStatsModule var20 = this;
      StringSetting var22 = this.N;
      dev.purxiy.core.setting.NumberSetting var23 = this.F;
      if (var12 == 0) {
         if (this.q(this.N, this.F, var7, p, var14, var15)) {
            return FakestatsHelper_X.replaceNumber(var1, FakestatsHelper_X.shortForm(this.n));
         }

         var20 = this;
         var22 = this.g;
         var23 = this.l;
      }

      label89: {
         String[] var10003 = A;
         int var10004 = var12;
         if (var3 > 0L) {
            if (var12 == 0) {
               String[] var11 = A;
               if (var20.q(var22, var23, var7, var11, var14, var15)) {
                  return FakestatsHelper_X.replaceNumber(var1, this.g.get().strip());
               }

               var20 = this;
               var22 = this.P;
               var24 = this;
               if (var12 != 0) {
                  break label89;
               }

               var23 = this.q;
               var10003 = a;
            }

            var10004 = var14;
         }

         int var10 = var10004;
         String[] var16 = var10003;
         if (var20.q(var22, var23, var7, var16, var10, var15)) {
            return FakestatsHelper_X.replaceNumber(var1, this.P.get().strip());
         }

         var20 = this;
         if (var12 != 0) {
            return this.q(this.z, this.s, var7, U, var14, var15) ? FakestatsHelper_X.replaceValue(var1, this.z.get().strip()) : var1;
         }

         var22 = this.j;
         var24 = this;
      }

      if (var20.q(var22, var24.J, var7, b, var14, var15)) {
         return FakestatsHelper_X.replaceNumber(var1, this.j.get().strip());
      } else {
         return this.q(this.z, this.s, var7, U, var14, var15) ? FakestatsHelper_X.replaceValue(var1, this.z.get().strip()) : var1;
      }
   }

   private boolean q(StringSetting var1, dev.purxiy.core.setting.NumberSetting var2, long var3, String[] var5, int var6, String var7) {
      boolean var8 = false;
      if (var1.get().isBlank()) {
         return false;
      } else {
         int var10000 = ((this.u.is("By position")) ? 1 : 0);
         if (true) {
            if (var10000 == 0) {
               for (String var12 : var5) {
                  if (var7.contains(var12)) {
                     return true;
                  }

                  if (false) {
                     break;
                  }
               }

               return false;
            }

            var10000 = var6 + 1;
         }

         return var10000 == var2.intValue();
      }
   }

   private boolean D(char var1, int var2, short var3, String var4) {
      long var5 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      boolean var7 = false;
      if (this.enabled() && this.L.enabled() && !this.N.get().isBlank()) {
         label66: {
            String var8 = dev.purxiy.loader.fabric.bridge.MixinListener_S.name(var4);
            String var10000 = var8;
            String var10001 = a(-881576820 - -12793, 881576820 - 7143, (int)var5);
            boolean var10002 = false;
            if (var2 >= 0) {
               if (true) {
                  if (var8.equals(var10001)) {
                     break label66;
                  }

                  var10000 = var8;
                  var10001 = a(-881576820 - -12823, -881576820 + -8547, (int)var5);
               }

               var10002 = false;
            }

            if (!var10002) {
               if (var10000.equals(var10001)) {
                  break label66;
               }

               var10000 = var8;
               var10001 = a(-881576820 - -12819, 881576820 + 5504, (int)var5);
            }

            if (!var10000.equals(var10001)) {
               return false;
            }
         }

         class_310 var9 = class_310.method_1551();
         if (var9.field_1724 == null) {
            return false;
         } else {
            label44: {
               String[] var12;
               label67: {
                  String[] var10 = var4.strip().split(a(-881576820 - -12805, -881576820 + -6446, (int)var5));
                  int var11 = 0;
                  if (var2 >= 0) {
                     if (false) {
                        return true;
                     }

                     var12 = var10;
                     if (var2 <= 0) {
                        break label67;
                     }

                     var11 = var10.length;
                  }

                  if (var11 <= 1) {
                     break label44;
                  }

                  var12 = var10;
               }

               if (!var12[1].equalsIgnoreCase(var9.field_1724.method_7334().name())) {
                  return false;
               }
            }

            var9.field_1724
               .method_7353(
                  class_2561.method_43470(a(-881576820 - -12849, -881576820 + -12925, (int)var5))
                     .method_27692(class_124.field_1080)
                     .method_10852(class_2561.method_43470(FakestatsHelper_X.shortForm(this.balance())).method_27692(class_124.field_1060)),
                  false
               );
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   protected void attach(ModuleContext var1) {
      long var2 = 35662265093374L;
      long var10001 = var2 ^ 53156397395842L;
      int var4 = (int)((var2 ^ 53156397395842L) >>> 48);
      int var5 = (int)((var2 ^ 53156397395842L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_S.stats(this));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_S.command(s -> this.D((char)1, 1, (short)1, s)));
   }
   static {
      long var13 = 114339330035369L;
      String[] var11 = new String[65];
      int var9 = 0;
      String var8 = "C\u001f#\u0096p\u0006xBGg\u0003¸\b¼\u008cm\u009bZ\u0091¬\u0014\u000bÎ\u0082µ\u007f]»\u009e\u0001ªnæ\r8öJð\fl¡\u001fÚÿ\u001aä\u0099\b\u0093ø¬\u0015b@«.\bl\u0087Sú\u009d½T\u0091\u0002Ï\u000b\u00048Cºß\u001deßðÝ×¼°Ñ¢Dî\u008dé¨v¾JèÆI\u0015\u000b\u001få\r:^¸+\u0003Å³;n7¼\r#$´\u001føúKç\u0005á\u009bA«F7ÜJ¦ÁÁ)C\u0090ã§*b0\u0092WÊ'\u0015ZÁ\u008f\u0096n\u0000=ãîYz2\r\u0004\u0083,\u0091\u0000l\u009eÏd\u0010\\v\u009e\u0098ø9\u0083\u009f\u0086knB\u0019,úÅk9Lh\u0003G\f~º#\u0085êêýÑ±\u008e-\u0014`!\u0081\u001f½0¬}b$\u009eôª\u0011ï~\u0005B½Ç\r¤\u0005KOÔl}\rt7tìy\u007fÈÉÍ]fê0\n°.½\u007fë\u008c|K4\u0089\u0005áÄSí~\u001d\u0097\u009b®U\u001c\u00adÉó\u008d\u0000\u000b\u0005U¹á\u009c¸»\u0095ÖÕôÁ\u0097Öt%qD1¥|e\u009e@OúS0qN±jõe\u008e:.§\näÒ\u001bBçù{\nÆ<\u0084¡Y3a \u0098z©J\u0001Mwù´åzîØLYYíI\u0088»,\t\u0090j(ßµÄýÞl¸ú£cì\u001døz\u007fuELê\u0092\u0083àºE\u001fT^R,\u0014vÈ\u0090ð\u0012\u0011û\u0019[µ\u0005yäÁ¼Ö\u0007Q¸>\u000b\u008e,G\u009e1>\u000bL)ú\u008b§æ\u008e\u000bæÝ7\u000fc1÷Hç]D\u0006ìbCF\u008e'\u0005<\u009fÏÜ\u0012\u0006.yxªèÇ\u000f±Ýµ\u0005÷SH=\u0097½\u0002\u0096<\f©\r\u0097\u0006,Êr»©Q\u009eN\u009c\u0088o\t'Î:Óä\u0085¡ !\u001c§\u0090¨4Ü\u0081Ñv\u008e°k\u0013Y{`Ä\u0088¨\u0092¢\nÁ´\u0085L\\Û\u001c\u000bò\u001c\u0085Å\u0006\u008eYÅYÒû0ô\u0082ô\u00801\fÐÀ\u0085\u009b\u000e22ðn\u0082Fë\u0085g\u0089N«ï=Ú_g\u009eÊ°+\u0093\u009bò\u008f0uUHQÒh,à\u0098ü\b\u0003ÃÌE\n\u008cÆþ\u00adËþ3\u0005Ý@\u0006\u009bý\u001f\u0090\bF\u000b#E2\u001bh\u00075ø\nöá\u0005S«!\u00000B\u0003®¦·áq\tè=ú\u009eÔLÆ\u0001Â'éÃ:Y>¬)\u0003¼ÐËTv«ÇªaÝ=æ0ìÅQï\u008eÑ\u0006\u0006G\u0080,\u0010kù¾qµvz\u0013ú õR\u0086okË\u000b\u000b¤Ü\u0011|°H`àB¯\u0006\u0098O\u008al¶\u001f\nWx¡z {N%rD\u0010È&û;\u0081ì\u0085Ë&\u001a\u0013Ï\u0093\u0006[2\n´_\u0096QEM\u0018Ò¹¥\u0005:\u00adÈ\u000fE\u000b\u00ad\u007f,jbßô\u008dçÿO\u0005iè\u008ac¨\u0007\u008f\u008dr\u000f\u000f\u0012W\n\u0099Ã\u0012Ê\u000f\u0000Ü\u0088\u008e\u0000(aí9)Å×Þ°\u0096öÊ¸Ø\nL8Ç´¹¢\u008d\u0018ÿ.ÂÍ\u001b êfY\u000fG\u0088Ô\u0089ëM¤í\t\u008b«UÏ1\u0099\u000eºË\u0005U)\u0001\u009f|\fæ\u001esF\u0099\u0004Ú`\f:\u009f<\tjÔ\u008bª\fÍâ\u0096ð\u0005òF1½2*,®¡o¬\u0098ÆyÎ«Ú\u0093óë\u0013\u0005[#È:\"cÒ\u0006\u008d\t\u0001heÝç÷~¼ú;.ä{Ý\u009c\r\u0004Ë¡Ò\u008e\u0006ð>\u0087B\u0017Ú\u00078¹ì\u009d\u0016 \u009a\u0007\u009b\u001dð\u001d_P]\u00031Ï¥\u0005daù\u0090c\u000b\u007fM§\u0086\u001f\u0084©æÜ\u0092(\n\u008b&þ~\u0083Óq0\u0095æ\bè°ç\u001c\u000ba\u0086\n\u0006q\u0006Bï£©";
      int var10 = "C\u001f#\u0096p\u0006xBGg\u0003¸\b¼\u008cm\u009bZ\u0091¬\u0014\u000bÎ\u0082µ\u007f]»\u009e\u0001ªnæ\r8öJð\fl¡\u001fÚÿ\u001aä\u0099\b\u0093ø¬\u0015b@«.\bl\u0087Sú\u009d½T\u0091\u0002Ï\u000b\u00048Cºß\u001deßðÝ×¼°Ñ¢Dî\u008dé¨v¾JèÆI\u0015\u000b\u001få\r:^¸+\u0003Å³;n7¼\r#$´\u001føúKç\u0005á\u009bA«F7ÜJ¦ÁÁ)C\u0090ã§*b0\u0092WÊ'\u0015ZÁ\u008f\u0096n\u0000=ãîYz2\r\u0004\u0083,\u0091\u0000l\u009eÏd\u0010\\v\u009e\u0098ø9\u0083\u009f\u0086knB\u0019,úÅk9Lh\u0003G\f~º#\u0085êêýÑ±\u008e-\u0014`!\u0081\u001f½0¬}b$\u009eôª\u0011ï~\u0005B½Ç\r¤\u0005KOÔl}\rt7tìy\u007fÈÉÍ]fê0\n°.½\u007fë\u008c|K4\u0089\u0005áÄSí~\u001d\u0097\u009b®U\u001c\u00adÉó\u008d\u0000\u000b\u0005U¹á\u009c¸»\u0095ÖÕôÁ\u0097Öt%qD1¥|e\u009e@OúS0qN±jõe\u008e:.§\näÒ\u001bBçù{\nÆ<\u0084¡Y3a \u0098z©J\u0001Mwù´åzîØLYYíI\u0088»,\t\u0090j(ßµÄýÞl¸ú£cì\u001døz\u007fuELê\u0092\u0083àºE\u001fT^R,\u0014vÈ\u0090ð\u0012\u0011û\u0019[µ\u0005yäÁ¼Ö\u0007Q¸>\u000b\u008e,G\u009e1>\u000bL)ú\u008b§æ\u008e\u000bæÝ7\u000fc1÷Hç]D\u0006ìbCF\u008e'\u0005<\u009fÏÜ\u0012\u0006.yxªèÇ\u000f±Ýµ\u0005÷SH=\u0097½\u0002\u0096<\f©\r\u0097\u0006,Êr»©Q\u009eN\u009c\u0088o\t'Î:Óä\u0085¡ !\u001c§\u0090¨4Ü\u0081Ñv\u008e°k\u0013Y{`Ä\u0088¨\u0092¢\nÁ´\u0085L\\Û\u001c\u000bò\u001c\u0085Å\u0006\u008eYÅYÒû0ô\u0082ô\u00801\fÐÀ\u0085\u009b\u000e22ðn\u0082Fë\u0085g\u0089N«ï=Ú_g\u009eÊ°+\u0093\u009bò\u008f0uUHQÒh,à\u0098ü\b\u0003ÃÌE\n\u008cÆþ\u00adËþ3\u0005Ý@\u0006\u009bý\u001f\u0090\bF\u000b#E2\u001bh\u00075ø\nöá\u0005S«!\u00000B\u0003®¦·áq\tè=ú\u009eÔLÆ\u0001Â'éÃ:Y>¬)\u0003¼ÐËTv«ÇªaÝ=æ0ìÅQï\u008eÑ\u0006\u0006G\u0080,\u0010kù¾qµvz\u0013ú õR\u0086okË\u000b\u000b¤Ü\u0011|°H`àB¯\u0006\u0098O\u008al¶\u001f\nWx¡z {N%rD\u0010È&û;\u0081ì\u0085Ë&\u001a\u0013Ï\u0093\u0006[2\n´_\u0096QEM\u0018Ò¹¥\u0005:\u00adÈ\u000fE\u000b\u00ad\u007f,jbßô\u008dçÿO\u0005iè\u008ac¨\u0007\u008f\u008dr\u000f\u000f\u0012W\n\u0099Ã\u0012Ê\u000f\u0000Ü\u0088\u008e\u0000(aí9)Å×Þ°\u0096öÊ¸Ø\nL8Ç´¹¢\u008d\u0018ÿ.ÂÍ\u001b êfY\u000fG\u0088Ô\u0089ëM¤í\t\u008b«UÏ1\u0099\u000eºË\u0005U)\u0001\u009f|\fæ\u001esF\u0099\u0004Ú`\f:\u009f<\tjÔ\u008bª\fÍâ\u0096ð\u0005òF1½2*,®¡o¬\u0098ÆyÎ«Ú\u0093óë\u0013\u0005[#È:\"cÒ\u0006\u008d\t\u0001heÝç÷~¼ú;.ä{Ý\u009c\r\u0004Ë¡Ò\u008e\u0006ð>\u0087B\u0017Ú\u00078¹ì\u009d\u0016 \u009a\u0007\u009b\u001dð\u001d_P]\u00031Ï¥\u0005daù\u0090c\u000b\u007fM§\u0086\u001f\u0084©æÜ\u0092(\n\u008b&þ~\u0083Óq0\u0095æ\bè°ç\u001c\u000ba\u0086\n\u0006q\u0006Bï£©"
         .length();
      char var7 = 5;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label56: {
               char[] var26 = var10000.toCharArray();
               int var10003 = var26.length;
               int var12 = 0;
               var39 = var26;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var26;
                  var10004 = var12;
               } else {
                  var39 = var26;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var47 = var26;
                  var10004 = var12;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var12 % 7) {
                     case 0 -> 109;
                     case 1 -> 55;
                     case 2 -> 108;
                     case 3 -> 116;
                     case 4 -> 67;
                     case 5 -> 83;
                     default -> 24;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var39;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var47 = var39;
                     var10004 = var12;
                  }
               }
            }

            String var54 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var54;
                  if ((var16 += var7) >= var10) {
                     c = var11;
                     d = new String[65];
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "~×Ö[B4Àyî\u0098eÕouy,\u009b)Ý\u0010@R\u00131";
                     int var3 = "~×Ö[B4Àyî\u0098eÕouy,\u009b)Ý\u0010@R\u00131".length();
                     int var0 = 0;

                     do {
                        int var33 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var33 = var1++;
                        long var68 = (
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
                        byte var55 = -1;
                        var4[var33] = var68;
                     } while (var0 < var3);

                     e = var4;
                     f = new Integer[3];
                     short var18 = 16017;
                     T = 15;
                     short var19 = 2026;
                     Q = 32;
                     String[] var20 = new String[6];
                     int var56 = 1289335590 - 26588;
                     int var69 = -1289335590 - -((char)-32697);
                     int var81 = (int)var13;
                     var20[0] = "money";
                     int var57 = 1289335590 - 26564;
                     var69 = 1289335590 - 15673;
                     var81 = (int)var13;
                     var20[1] = "balance";
                     int var58 = 1289335590 - 26563;
                     var69 = -1289335590 - -((char)-26166);
                     var81 = (int)var13;
                     var20[2] = "bal";
                     int var59 = 1289335590 - 26549;
                     var69 = 1289335590 - 17397;
                     var81 = (int)var13;
                     var20[3] = "coins";
                     int var60 = 1289335590 - 26580;
                     var69 = 1289335590 - (char)-24561;
                     var81 = (int)var13;
                     var20[4] = "cash";
                     var20[5] = "$";
                     p = var20;
                     String[] var21 = new String[1];
                     int var61 = 1289335590 - 26575;
                     var69 = 1289335590 - 13450;
                     var81 = (int)var13;
                     var21[0] = "shard";
                     A = var21;
                     String[] var22 = new String[1];
                     int var62 = 1289335590 - 26551;
                     var69 = 1289335590 - (char)-32509;
                     var81 = (int)var13;
                     var22[0] = "kill";
                     a = var22;
                     String[] var23 = new String[1];
                     int var63 = 1289335590 - 26586;
                     var69 = -1289335590 - -((char)-28106);
                     var81 = (int)var13;
                     var23[0] = "death";
                     b = var23;
                     String[] var24 = new String[4];
                     int var64 = 1289335590 - 26570;
                     var69 = -1289335590 - -25763;
                     var81 = (int)var13;
                     var24[0] = "playtime";
                     int var65 = 1289335590 - 26598;
                     var69 = 1289335590 - (char)-24263;
                     var81 = (int)var13;
                     var24[1] = "play time";
                     int var66 = 1289335590 - 26539;
                     var69 = -1289335590 - -18107;
                     var81 = (int)var13;
                     var24[2] = "time played";
                     int var67 = 1289335590 - 26583;
                     var69 = 1289335590 - (char)-27579;
                     var81 = (int)var13;
                     var24[3] = "played";
                     U = var24;
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var54;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "1¶¡«[\u00062\u0017\u000ba\u009bÇÇ}(4k\u009f9K";
                  var10 = "1¶¡«[\u00062\u0017\u000ba\u009bÇÇ}(4k\u009f9K".length();
                  var7 = '\b';
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -14861) & 65535;
      if (d[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 179;
            case 1 -> 99;
            case 2 -> 11;
            case 3 -> 105;
            case 4 -> 49;
            case 5 -> 190;
            case 6 -> 217;
            case 7 -> 21;
            case 8 -> 192;
            case 9 -> 143;
            case 10 -> 187;
            case 11 -> 18;
            case 12 -> 156;
            case 13 -> 66;
            case 14 -> 188;
            case 15 -> 152;
            case 16 -> 117;
            case 17 -> 43;
            case 18 -> 241;
            case 19 -> 177;
            case 20 -> 186;
            case 21 -> 70;
            case 22 -> 234;
            case 23 -> 165;
            case 24 -> 8;
            case 25 -> 41;
            case 26 -> 56;
            case 27 -> 111;
            case 28 -> 175;
            case 29 -> 103;
            case 30 -> 76;
            case 31 -> 73;
            case 32 -> 15;
            case 33 -> 82;
            case 34 -> 229;
            case 35 -> 67;
            case 36 -> 151;
            case 37 -> 134;
            case 38 -> 224;
            case 39 -> 133;
            case 40 -> 72;
            case 41 -> 16;
            case 42 -> 47;
            case 43 -> 157;
            case 44 -> 174;
            case 45 -> 161;
            case 46 -> 51;
            case 47 -> 139;
            case 48 -> 114;
            case 49 -> 68;
            case 50 -> 78;
            case 51 -> 95;
            case 52 -> 5;
            case 53 -> 142;
            case 54 -> 93;
            case 55 -> 196;
            case 56 -> 228;
            case 57 -> 153;
            case 58 -> 12;
            case 59 -> 64;
            case 60 -> 169;
            case 61 -> 170;
            case 62 -> 233;
            case 63 -> 232;
            case 64 -> 102;
            case 65 -> 146;
            case 66 -> 98;
            case 67 -> 149;
            case 68 -> 251;
            case 69 -> 150;
            case 70 -> 38;
            case 71 -> 242;
            case 72 -> 210;
            case 73 -> 191;
            case 74 -> 10;
            case 75 -> 89;
            case 76 -> 183;
            case 77 -> 168;
            case 78 -> 2;
            case 79 -> 245;
            case 80 -> 209;
            case 81 -> 132;
            case 82 -> 195;
            case 83 -> 231;
            case 84 -> 118;
            case 85 -> 136;
            case 86 -> 246;
            case 87 -> 172;
            case 88 -> 148;
            case 89 -> 230;
            case 90 -> 55;
            case 91 -> 203;
            case 92 -> 207;
            case 93 -> 108;
            case 94 -> 180;
            case 95 -> 94;
            case 96 -> 0;
            case 97 -> 166;
            case 98 -> 104;
            case 99 -> 83;
            case 100 -> 201;
            case 101 -> 120;
            case 102 -> 200;
            case 103 -> 185;
            case 104 -> 32;
            case 105 -> 74;
            case 106 -> 25;
            case 107 -> 240;
            case 108 -> 160;
            case 109 -> 178;
            case 110 -> 138;
            case 111 -> 85;
            case 112 -> 23;
            case 113 -> 182;
            case 114 -> 33;
            case 115 -> 141;
            case 116 -> 249;
            case 117 -> 71;
            case 118 -> 19;
            case 119 -> 220;
            case 120 -> 88;
            case 121 -> 53;
            case 122 -> 24;
            case 123 -> 42;
            case 124 -> 75;
            case 125 -> 14;
            case 126 -> 125;
            case 127 -> 218;
            case 128 -> 62;
            case 129 -> 87;
            case 130 -> 215;
            case 131 -> 31;
            case 132 -> 181;
            case 133 -> 79;
            case 134 -> 65;
            case 135 -> 198;
            case 136 -> 199;
            case 137 -> 219;
            case 138 -> 253;
            case 139 -> 214;
            case 140 -> 167;
            case 141 -> 13;
            case 142 -> 206;
            case 143 -> 250;
            case 144 -> 184;
            case 145 -> 113;
            case 146 -> 227;
            case 147 -> 77;
            case 148 -> 58;
            case 149 -> 50;
            case 150 -> 20;
            case 151 -> 137;
            case 152 -> 121;
            case 153 -> 197;
            case 154 -> 92;
            case 155 -> 221;
            case 156 -> 60;
            case 157 -> 140;
            case 158 -> 194;
            case 159 -> 97;
            case 160 -> 208;
            case 161 -> 128;
            case 162 -> 164;
            case 163 -> 34;
            case 164 -> 109;
            case 165 -> 252;
            case 166 -> 189;
            case 167 -> 84;
            case 168 -> 39;
            case 169 -> 144;
            case 170 -> 6;
            case 171 -> 90;
            case 172 -> 212;
            case 173 -> 171;
            case 174 -> 48;
            case 175 -> 147;
            case 176 -> 123;
            case 177 -> 57;
            case 178 -> 3;
            case 179 -> 115;
            case 180 -> 239;
            case 181 -> 243;
            case 182 -> 29;
            case 183 -> 44;
            case 184 -> 248;
            case 185 -> 26;
            case 186 -> 100;
            case 187 -> 101;
            case 188 -> 255;
            case 189 -> 122;
            case 190 -> 226;
            case 191 -> 59;
            case 192 -> 155;
            case 193 -> 135;
            case 194 -> 124;
            case 195 -> 193;
            case 196 -> 119;
            case 197 -> 96;
            case 198 -> 131;
            case 199 -> 159;
            case 200 -> 173;
            case 201 -> 69;
            case 202 -> 205;
            case 203 -> 247;
            case 204 -> 37;
            case 205 -> 54;
            case 206 -> 86;
            case 207 -> 9;
            case 208 -> 223;
            case 209 -> 127;
            case 210 -> 235;
            case 211 -> 61;
            case 212 -> 81;
            case 213 -> 225;
            case 214 -> 202;
            case 215 -> 63;
            case 216 -> 17;
            case 217 -> 238;
            case 218 -> 130;
            case 219 -> 45;
            case 220 -> 222;
            case 221 -> 216;
            case 222 -> 112;
            case 223 -> 80;
            case 224 -> 254;
            case 225 -> 129;
            case 226 -> 213;
            case 227 -> 154;
            case 228 -> 107;
            case 229 -> 110;
            case 230 -> 1;
            case 231 -> 35;
            case 232 -> 4;
            case 233 -> 28;
            case 234 -> 30;
            case 235 -> 91;
            case 236 -> 46;
            case 237 -> 163;
            case 238 -> 126;
            case 239 -> 7;
            case 240 -> 106;
            case 241 -> 36;
            case 242 -> 27;
            case 243 -> 52;
            case 244 -> 40;
            case 245 -> 145;
            case 246 -> 176;
            case 247 -> 237;
            case 248 -> 162;
            case 249 -> 236;
            case 250 -> 158;
            case 251 -> 244;
            case 252 -> 211;
            case 253 -> 116;
            case 254 -> 204;
            default -> 22;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18714;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
