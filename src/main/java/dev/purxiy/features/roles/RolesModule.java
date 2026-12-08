package dev.purxiy.features.roles;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y6;
import dev.purxiy.loader.fabric.module.FeatureModule;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_640;

public final class RolesModule extends FeatureModule {
   public static final String p;
   public static final String j;
   public static final String G;
   public final BooleanSetting f;
   public final BooleanSetting n;
   public final dev.purxiy.core.setting.ModeSetting V;
   public final StringSetting E;
   public final dev.purxiy.core.setting.ModeSetting t;
   public final BooleanSetting C;
   private static final String[] a;
   private static final String[] b;

   public RolesModule() {
      super("roles", "Roles", "DonutSMP staff roles before your name. Only you see them", "badge-check");
      this.section("Roles");
      this.f = this.bool("staff_star", "Staff star", "A green ★, as DonutSMP's staff wear it", true);
      this.n = this.bool("media", "Media", "The pink camera with its plus", false);
      String[] var68 = new String[4];
      var68[0] = "None";
      var68[1] = "+";
      var68[2] = "++";
      var68[3] = "+++";
      this.V = this.mode("donut_level", "Donut level", "One, two or three light blue plusses", "None", var68);
      StringSetting var10 = new StringSetting("custom_prefix", "Custom prefix", "Any text before your name · &c colours work", "", 48);
      this.E = this.add(var10.placeholder("&6[VIP]").colorCodes());
      this.section("Shown");
      String[] var74 = new String[2];
      var74[0] = "Only you";
      var74[1] = "Everyone";
      this.t = this.mode("apply_to", "Worn by", "Only your name, or every player's", "Only you", var74);
      this.C = this.bool("tab_list", "Tab list", "The roles in the player list too", true);
   }

   public boolean everyone() {
      return this.t.is("Everyone");
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.roles.RolesRoles2.install(this, var1);
      var1.own(RolesRoles2::uninstall);
      var1.own(MixinListener_Y6.install(new MixinListener_Y6.x() {
         @Override
         public class_2561 prefix() {
            return dev.purxiy.features.roles.RolesRoles2.prefix();
         }

         @Override
         public boolean any() {
            return dev.purxiy.features.roles.RolesRoles2.any();
         }

         @Override
         public class_2561 withRoles(class_2561 var1, String var2) {
            return dev.purxiy.features.roles.RolesRoles2.withRoles(var1, var2);
         }

         @Override
         public class_2561 own(class_2561 var1) {
            return dev.purxiy.features.roles.RolesRoles2.own(var1);
         }

         @Override
         public void decorate(class_1297 var1, class_10017 var2) {
            dev.purxiy.features.roles.RolesRoles2.decorate(var1, var2);
         }

         @Override
         public class_2561 name(class_1297 var1, class_2561 var2) {
            return dev.purxiy.features.roles.RolesRoles2.name(var1, var2);
         }

         @Override
         public class_2561 tab(class_640 var1, class_2561 var2) {
            return dev.purxiy.features.roles.RolesRoles2.tab(var1, var2);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_S.chat(RolesMenu::intercept));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_S.click(RolesRoles::click));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new RolesHelper_T(this);
   }
   static {
      long var0 = 10817109972263L;
      String[] var7 = new String[36];
      int var5 = 0;
      String var4 = "\u0099\u007fE8\n\u0016\u0006!l¬fÁÜÈ\u008c\u0003Q{Ð\u0005jN\u0084ëß\u000bR3S¡\u001e®ØÔ\u0000©ä\u0004\u00993E±+\\-\u0004\u0016\u0001\u009d/Þ>Ü¶pn[úûp\u0004\u008en§O=¸¿T\u0097\u0003E«õ)VXªO)Þ\t\u0012t$·\u000b¸\u0089Â+vÝé\u008bÛèé\u0002Ò÷\u0005>\u00ad,b´\u0005C\u0000w\u0090Ä8S\u001aW\u0084\u009e\u0006éyu\u0099Îì[;13ò\u0006\u001aL'&)\u0013³\u0019\u008f²\u0091\u0091\u008eò\u0089\u0012ù\\\u009búªX\u0001L*Äõã>Àâ\u0089¨G\u0098\u0007\u0092e \u0013ÅFÍÐìÇªæ#\u0098\u008dië±nìDv\u0089ÛÉÓO\u001a\u0007Ï]\u0014©V\u0090\bQ\u0099\u007fÙ\u008d\nw²\u001d\u009f}×Úà\b\u0081þ?%\u0092ed\u0093ôâ;!)\u0016r\u001e\u0092k¸£Aòj\r\u009eÝ\u0014$S\rEÁr¼$\u0094H\u0005#Í«nD\bsù;Õ\u0005\u008bf\u0082\u0005\b\u0094:\u0002m\b;\u0017`ÀíÛ¢\u009b\b%:³½eú\u0019h\nãj»áÿ¨«\u0095\u0085¥\u000b\u0083áMûÝ\u009a Â\u000fk\u0005\u0005\u00064+QT$7Âºç\u001d?}¢\u009a&5ÅðyF£\u000e\u00adÇæó \rÞ\t0d\u000f§Ô#¡U\u0082_î\r\u0090Wñuï'\u00ad\u0084ÿ\u0014\u0095\u0081~\u0007®\f\u0085]\u000ft1\bó¶]\u008bJ\"V¤\u0007Q\u0087\ff[\u001eÛ\bý5\u001d\u0084\u00070O\r\u0004\u008b^\u0007\u001c!B\u0000\u001dêÁlþ~£«\u0016\u0093\u0012×~\u009f\u0096\u0095Óõ¥Âòwrk\u0018ÿK[Òµ¶\bã\u0088)ûGN.:&*ÐÔ|×ÈÐ ☰\u0093³\u0019?Ãn¿ð0j\u0090w«¡Ãçµ²G\u001aOV\u0004(f3q¿á";
      int var6 = "\u0099\u007fE8\n\u0016\u0006!l¬fÁÜÈ\u008c\u0003Q{Ð\u0005jN\u0084ëß\u000bR3S¡\u001e®ØÔ\u0000©ä\u0004\u00993E±+\\-\u0004\u0016\u0001\u009d/Þ>Ü¶pn[úûp\u0004\u008en§O=¸¿T\u0097\u0003E«õ)VXªO)Þ\t\u0012t$·\u000b¸\u0089Â+vÝé\u008bÛèé\u0002Ò÷\u0005>\u00ad,b´\u0005C\u0000w\u0090Ä8S\u001aW\u0084\u009e\u0006éyu\u0099Îì[;13ò\u0006\u001aL'&)\u0013³\u0019\u008f²\u0091\u0091\u008eò\u0089\u0012ù\\\u009búªX\u0001L*Äõã>Àâ\u0089¨G\u0098\u0007\u0092e \u0013ÅFÍÐìÇªæ#\u0098\u008dië±nìDv\u0089ÛÉÓO\u001a\u0007Ï]\u0014©V\u0090\bQ\u0099\u007fÙ\u008d\nw²\u001d\u009f}×Úà\b\u0081þ?%\u0092ed\u0093ôâ;!)\u0016r\u001e\u0092k¸£Aòj\r\u009eÝ\u0014$S\rEÁr¼$\u0094H\u0005#Í«nD\bsù;Õ\u0005\u008bf\u0082\u0005\b\u0094:\u0002m\b;\u0017`ÀíÛ¢\u009b\b%:³½eú\u0019h\nãj»áÿ¨«\u0095\u0085¥\u000b\u0083áMûÝ\u009a Â\u000fk\u0005\u0005\u00064+QT$7Âºç\u001d?}¢\u009a&5ÅðyF£\u000e\u00adÇæó \rÞ\t0d\u000f§Ô#¡U\u0082_î\r\u0090Wñuï'\u00ad\u0084ÿ\u0014\u0095\u0081~\u0007®\f\u0085]\u000ft1\bó¶]\u008bJ\"V¤\u0007Q\u0087\ff[\u001eÛ\bý5\u001d\u0084\u00070O\r\u0004\u008b^\u0007\u001c!B\u0000\u001dêÁlþ~£«\u0016\u0093\u0012×~\u009f\u0096\u0095Óõ¥Âòwrk\u0018ÿK[Òµ¶\bã\u0088)ûGN.:&*ÐÔ|×ÈÐ ☰\u0093³\u0019?Ãn¿ð0j\u0090w«¡Ãçµ²G\u001aOV\u0004(f3q¿á"
         .length();
      char var3 = 4;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var28;
            label47: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var8 = 0;
               var28 = var16;
               int _vf_len_1 = var10003;
               char[] var39;
               int var10004;
               if (var10003 <= 1) {
                  var39 = var16;
                  var10004 = var8;
               } else {
                  var28 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var39 = var16;
                  var10004 = var8;
               }

               while (true) {
                  var39[var10004] = (char)(var39[var10004] ^ switch (var8 % 7) {
                     case 0 -> 87;
                     case 1 -> 9;
                     case 2 -> 117;
                     case 3 -> 17;
                     case 4 -> 13;
                     case 5 -> 60;
                     default -> 44;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var39 = var28;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var39 = var28;
                     var10004 = var8;
                  }
               }
            }

            String var46 = new String(var28).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var46;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[36];
                     int var12 = 1912661536;
                     var10001 = 1912640829;
                     int var34 = (int)var0;
                     p = "None";
                     int var13 = 1912661551;
                     var10001 = 1912645351;
                     int var35 = (int)var0;
                     j = "Only you";
                     int var14 = 1912661546;
                     var10001 = 1912639210;
                     int var36 = (int)var0;
                     G = "Everyone";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var46;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "\u0091w%\u0014·ÏCÎ\bÇ\u000eï;î*hr";
                  var6 = "\u0091w%\u0014·ÏCÎ\bÇ\u000eï;î*hr".length();
                  var3 = '\b';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
