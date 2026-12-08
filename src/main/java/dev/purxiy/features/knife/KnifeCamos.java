package dev.purxiy.features.knife;

import java.util.ArrayList;
import java.util.List;

public final class KnifeCamos {
   public static final String q;
   private static final List<List<KnifeCamos.Camo>> Y;
   private static final String[] a;
   private static final String[] b;

   private KnifeCamos() {
   }

   public static List<KnifeCamos.Camo> forModel(int var0) {
      return Y.get(var0);
   }

   public static String game(int var0) {
      long var1 = 119449769448338L;
      String var3;
      if (var0 < 3) {
         var3 = "Counter-Strike";
      } else if (var0 == 3) {
         int var4 = 1860931860 + (char)-9214;
         int var6 = 1860931860 + 29708;
         int var8 = (int)var1;
         var3 = "Call of Duty";
      } else {
         int var5 = 1860931860 + (char)-9219;
         int var7 = -1860931860 + -((char)-8688);
         int var9 = (int)var1;
         var3 = "Murder Mystery 2";
      }

      return var3;
   }

   public static String settingId(int var0) {
      String[] var10000 = new String[5];
      var10000[0] = "karambit_camo";
      var10000[1] = "butterfly_camo";
      var10000[2] = "bayonet_camo";
      var10000[3] = "tactical_camo";
      var10000[4] = "crystal_camo";
      return var10000[var0];
   }

   public static List<String> choices(int var0) {
      ArrayList var3 = new ArrayList();
      var3.add("Original");

      for (KnifeCamos.Camo var5 : forModel(var0)) {
         var3.add(var5.name());
      }

      return List.copyOf(var3);
   }

   public static KnifeCamos.Camo find(int var0, String var1) {
      for (KnifeCamos.Camo var3 : forModel(var0)) {
         if (var3.name().equals(var1)) {
            return var3;
         }
      }

      return null;
   }
   static {
      long var7 = 54799434513828L;
      String[] var5 = new String[70];
      int var3 = 0;
      String var2 = "ä\u0087CÁ\u0012¼o'b\u008a;0\t9H\u0090jÊÀÃÐé\u000eË:7\u009c§\u0083ùÄ¢=c-Íe(kÚU\u0084¿;{;7m\u00ad\u001d1B\u0083ïöç\u0000\u0018b\u009d\u0012#\u0099iHÓ\u0088L\u007f\"ô/¬\u0005ðäÀ¾\tºÖ\u0099\u0002[2V\u0099ú\bµn\u009b\u00805\\W¤\biá)\u0090úÉ\u001f>\fÿ\u0092Bê\u0098\u001fà9\u00879e÷\u000bO\u000e\u0090\u0019°VÍ\u00adu°q\u000b\u001c.Õ\u0013±Ê\u001bJïtà'c9Û9\u0015X^b³\u008bA¦uÜîÈ>,\u00ad\u0085¦\n\u009fmÎ¶¹å¤êìÒn\u008d3)\u0007q²'Ì1X\u008c\u0097\u0097úø\fýõÈÅÛX\u0087}Å\u0087¬Ðº/\u0005&\u0005Ê\u0094W<àþ¬C)ð@]Á\u0007ÿ\u000f\u0088äñ¹È\u0006( ³éÕà\u0005\u0003\u0010îÜõ(®[\u00159\füø\u0093C\u001e·Ôu=¼\u0092\u0016\u008c³1^9ú\u000b=z\u0002`ªÒu?}\u0088#B-ûÍ(\u0004Í\u0014á\u0092\u000bã&õb{ÝyÑÂ°p\u0004å ´\u0015\bÐ\u008f¼;sN\u001c \u000ebKÙrf¶!úRhöl·É\rägÎ\"Mãé×6³äæ\u0080&Ú°ÅÓÎ\u008eUDùjK4\u001b\u008d¼\u0086\u000fIýz]Ìt´ýèeã\u0098\u001dGñó\u0096^õú¾\bü]\u001daG\u0005\u009aI\u000e\u009cðùÅ~¨Â¡º±ð\u0098¿Ó-¸@Çº_J¨MUÀ«¨é¹£XðÞ\u0090s\u001a!\u001f&<M\u0003\u0016Â\u0096~\tç\u001dÒ\u008c¥\u009bÊÆI×\u0080^\u000b&\n<Ò\r\u0089ÆÁùº¾\u0089¦\u0094ü+´*«^\u0016è4^\"§éów/²L\u0083Îª\u000bVþ)()l\u0091þ7\b\\\u0084Es¸\tÀß\u009aË\u001b\u0001ÚùØ6\u0082L£Æ*3wàxVÕj6\u001e\u008fp\u0099Y*fv\u008dè©ix9ÿcCy°\u008bE/\fr#\u009e\u0097\u0095\u0000\u0090ë\u0087\t¼j\u0007Ìz§9zxw\\·/*Ì*\rþ\u0001ªôD\u009c\n£\t\f\u0098X\u0090\u0002\u0094Æ\u0088\u0006õ¥<\u0003\u009d}\u000b¹Ø\u0016\u0089B§L\u0006cø\u008e\u0084kír\b\f`C÷Y\u0084¯½E8Æp¹\u0005ÆuÜ\nC\u001c´\rôï\u0085ß\u009dh.=\u0098\u0003[J\u0081,mS×Û¾0t\u009e\rÊ·s\u0005]G\u00016\b\u0006\u009b§á\t\u009fü\u0004'³\u0098f\b\u0092ä8GFøÅ«\f¬\u0001\tõëgÏ²yHºÙ\r\u0081´\u0087I@¶¸\t'³\u0095(K\b½ ³¸©Ìu\u009e\u000b\u009f\u0019\u0081õ;ij®åè¡\n¡\u008fÆ²¤\u0098d\u0089~:\u0005Ç£ØÐÃ,é-\u008cðm\u0017\u0082\u0003Ê5ã\u0083jò\u0010®@k\u0088ø\u0093ñÀ´¯È\tÁÌûGÃ\b\u00adöQ¿àéuS³=Ê\rB\u0093Û\u00ad´\n¶ºæÅ\u00adæL0¶»aiWY¦`L\u0095U\u008ao(\u0010Y¨õ=Hç\u0091\u008ajê\u009en_o¿Ë,Q¿\u0005R\u007fÈ´Y\u0000\u001eá\u001bxÂ\u001f*&)ä§\u0088D\u0016,\u0091ÖÐ®c v.Ì\u0002\u0087è\u0085¾\u009eJ\u0094Zå\u0098ms\"È ¦v\u0085\u0014²Û\u0007b¨\u001f\u0010\u0003'\u0096\u0004\u0000Ô\u0005E3ÒÞ\u009d\u0098à®o?Éµ\u00982b\u0001ø¯µÃ\u008a\u000bÓ\u0089çvâ°#ï\u0004wj.~\u0087à\u0011\u0086`#Ä\f\u0005\u0005\u0084p}\u0015\u001e\u0091ég\f\u0010=\u008eqâ\u009e{¹\u0098\u00ad\\å'ò\u0004þõ\u000b¯qiCü¾÷WÂÙûþú\u007f\u0086@ñLñP\u009aRgµZ\u000e\u001eü¸xãl\u008dÓ\u000b\u0094õÏf[¹Ïp¥/k\u0010\u0093m/åN\u0018Eºì\u000bHë¿¨#h\u0004Ê\u0018xÜ&¯\u001b\u0080²þ\u001dê\u0013Û\feåß4\u001fE!\u001aNU\u0088ÎPûvÁ\u009eJ5\u0003\u0003yÿ\u0097ÌØÌç\u000bëÉÐ\u009fßbíYp1\u0002\u000e_ýoÊ97(û\u0090\u0090KÅ\u0080õ/ê\u0007wQûOóà/\u008c\u0096\u0098C3iW\u009d§\u009b¶\\7\u0011¡\u0094B\f¯l\u0097nß\u0081\u0089¥è\u008c\fÉ%Ì\u009eh°N_t(î\u0080Nð\u0006<¹\u0007a©ýèô(9\u008f 'ë3jäö\u0083li\u0093T\u001dØ\u008f\n\u0087ù|9×X¥o\n«\u001b£ \bÊñÃÌs\f¾3wL\u0090bò¨ôð\u0001\u0090\bì\u001d\u0094îÔ\u0091k\u001d!1O\f\u0088\u0098ØUPJ\u0080æ\u0007*NÅ\u008b÷}¤ÛØ0\u008d\u0086¡ÄËxô¤z3ö\u000e\b¡¡Aà93ª×º£\u0080\u009d]\u000e¡2¥\u001eÙuñ6ô³\\Q×m\b\\K+C\u0018\u008d\u0081\u009f\t>²-ñíÜ¤D¤";
      int var4 = "ä\u0087CÁ\u0012¼o'b\u008a;0\t9H\u0090jÊÀÃÐé\u000eË:7\u009c§\u0083ùÄ¢=c-Íe(kÚU\u0084¿;{;7m\u00ad\u001d1B\u0083ïöç\u0000\u0018b\u009d\u0012#\u0099iHÓ\u0088L\u007f\"ô/¬\u0005ðäÀ¾\tºÖ\u0099\u0002[2V\u0099ú\bµn\u009b\u00805\\W¤\biá)\u0090úÉ\u001f>\fÿ\u0092Bê\u0098\u001fà9\u00879e÷\u000bO\u000e\u0090\u0019°VÍ\u00adu°q\u000b\u001c.Õ\u0013±Ê\u001bJïtà'c9Û9\u0015X^b³\u008bA¦uÜîÈ>,\u00ad\u0085¦\n\u009fmÎ¶¹å¤êìÒn\u008d3)\u0007q²'Ì1X\u008c\u0097\u0097úø\fýõÈÅÛX\u0087}Å\u0087¬Ðº/\u0005&\u0005Ê\u0094W<àþ¬C)ð@]Á\u0007ÿ\u000f\u0088äñ¹È\u0006( ³éÕà\u0005\u0003\u0010îÜõ(®[\u00159\füø\u0093C\u001e·Ôu=¼\u0092\u0016\u008c³1^9ú\u000b=z\u0002`ªÒu?}\u0088#B-ûÍ(\u0004Í\u0014á\u0092\u000bã&õb{ÝyÑÂ°p\u0004å ´\u0015\bÐ\u008f¼;sN\u001c \u000ebKÙrf¶!úRhöl·É\rägÎ\"Mãé×6³äæ\u0080&Ú°ÅÓÎ\u008eUDùjK4\u001b\u008d¼\u0086\u000fIýz]Ìt´ýèeã\u0098\u001dGñó\u0096^õú¾\bü]\u001daG\u0005\u009aI\u000e\u009cðùÅ~¨Â¡º±ð\u0098¿Ó-¸@Çº_J¨MUÀ«¨é¹£XðÞ\u0090s\u001a!\u001f&<M\u0003\u0016Â\u0096~\tç\u001dÒ\u008c¥\u009bÊÆI×\u0080^\u000b&\n<Ò\r\u0089ÆÁùº¾\u0089¦\u0094ü+´*«^\u0016è4^\"§éów/²L\u0083Îª\u000bVþ)()l\u0091þ7\b\\\u0084Es¸\tÀß\u009aË\u001b\u0001ÚùØ6\u0082L£Æ*3wàxVÕj6\u001e\u008fp\u0099Y*fv\u008dè©ix9ÿcCy°\u008bE/\fr#\u009e\u0097\u0095\u0000\u0090ë\u0087\t¼j\u0007Ìz§9zxw\\·/*Ì*\rþ\u0001ªôD\u009c\n£\t\f\u0098X\u0090\u0002\u0094Æ\u0088\u0006õ¥<\u0003\u009d}\u000b¹Ø\u0016\u0089B§L\u0006cø\u008e\u0084kír\b\f`C÷Y\u0084¯½E8Æp¹\u0005ÆuÜ\nC\u001c´\rôï\u0085ß\u009dh.=\u0098\u0003[J\u0081,mS×Û¾0t\u009e\rÊ·s\u0005]G\u00016\b\u0006\u009b§á\t\u009fü\u0004'³\u0098f\b\u0092ä8GFøÅ«\f¬\u0001\tõëgÏ²yHºÙ\r\u0081´\u0087I@¶¸\t'³\u0095(K\b½ ³¸©Ìu\u009e\u000b\u009f\u0019\u0081õ;ij®åè¡\n¡\u008fÆ²¤\u0098d\u0089~:\u0005Ç£ØÐÃ,é-\u008cðm\u0017\u0082\u0003Ê5ã\u0083jò\u0010®@k\u0088ø\u0093ñÀ´¯È\tÁÌûGÃ\b\u00adöQ¿àéuS³=Ê\rB\u0093Û\u00ad´\n¶ºæÅ\u00adæL0¶»aiWY¦`L\u0095U\u008ao(\u0010Y¨õ=Hç\u0091\u008ajê\u009en_o¿Ë,Q¿\u0005R\u007fÈ´Y\u0000\u001eá\u001bxÂ\u001f*&)ä§\u0088D\u0016,\u0091ÖÐ®c v.Ì\u0002\u0087è\u0085¾\u009eJ\u0094Zå\u0098ms\"È ¦v\u0085\u0014²Û\u0007b¨\u001f\u0010\u0003'\u0096\u0004\u0000Ô\u0005E3ÒÞ\u009d\u0098à®o?Éµ\u00982b\u0001ø¯µÃ\u008a\u000bÓ\u0089çvâ°#ï\u0004wj.~\u0087à\u0011\u0086`#Ä\f\u0005\u0005\u0084p}\u0015\u001e\u0091ég\f\u0010=\u008eqâ\u009e{¹\u0098\u00ad\\å'ò\u0004þõ\u000b¯qiCü¾÷WÂÙûþú\u007f\u0086@ñLñP\u009aRgµZ\u000e\u001eü¸xãl\u008dÓ\u000b\u0094õÏf[¹Ïp¥/k\u0010\u0093m/åN\u0018Eºì\u000bHë¿¨#h\u0004Ê\u0018xÜ&¯\u001b\u0080²þ\u001dê\u0013Û\feåß4\u001fE!\u001aNU\u0088ÎPûvÁ\u009eJ5\u0003\u0003yÿ\u0097ÌØÌç\u000bëÉÐ\u009fßbíYp1\u0002\u000e_ýoÊ97(û\u0090\u0090KÅ\u0080õ/ê\u0007wQûOóà/\u008c\u0096\u0098C3iW\u009d§\u009b¶\\7\u0011¡\u0094B\f¯l\u0097nß\u0081\u0089¥è\u008c\fÉ%Ì\u009eh°N_t(î\u0080Nð\u0006<¹\u0007a©ýèô(9\u008f 'ë3jäö\u0083li\u0093T\u001dØ\u008f\n\u0087ù|9×X¥o\n«\u001b£ \bÊñÃÌs\f¾3wL\u0090bò¨ôð\u0001\u0090\bì\u001d\u0094îÔ\u0091k\u001d!1O\f\u0088\u0098ØUPJ\u0080æ\u0007*NÅ\u008b÷}¤ÛØ0\u008d\u0086¡ÄËxô¤z3ö\u000e\b¡¡Aà93ª×º£\u0080\u009d]\u000e¡2¥\u001eÙuñ6ô³\\Q×m\b\\K+C\u0018\u008d\u0081\u009f\t>²-ñíÜ¤D¤"
         .length();
      char var1 = '\f';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var29;
            label47: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var6 = 0;
               var29 = var16;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var16;
                  var10004 = var6;
               } else {
                  var29 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var43 = var16;
                  var10004 = var6;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var6 % 7) {
                     case 0 -> 110;
                     case 1 -> 125;
                     case 2 -> 6;
                     case 3 -> 88;
                     case 4 -> 50;
                     case 5 -> 53;
                     default -> 35;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var29;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var43 = var29;
                     var10004 = var6;
                  }
               }
            }

            String var50 = new String(var29).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var50;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[70];
                     int var12 = 53216020;
                     var10001 = 53240919;
                     int var35 = (int)var7;
                     q = "Original";
                     int var36 = 53214420 + 1616;
                     int var51 = 53214420 + 20060;
                     int var59 = (int)var7;
                     int var52 = 53214420 + 1614;
                     var59 = 53214420 + 19580;
                     int var72 = (int)var7;
                     var59 = 53214420 + 1609;
                     var72 = -53214420 + -23293;
                     int var92 = (int)var7;
                     KnifeCamos.Camo var13 = new KnifeCamos.Camo("Fade", "fade", "Amber, magenta and violet anodized steel");
                     int var53 = 53214420 + 1610;
                     var59 = -53214420 + -31395;
                     var72 = (int)var7;
                     var59 = 53214420 + 1641;
                     var72 = 53214420 + 7011;
                     var92 = (int)var7;
                     var72 = 53214420 + 1637;
                     var92 = 53214420 + 29203;
                     KnifeCamos.Camo var24 = new KnifeCamos.Camo("Doppler", "doppler", "Ruby and violet smoke beneath polished steel");
                     var59 = 53214420 + 1583;
                     var72 = 53214420 + 2149;
                     var92 = (int)var7;
                     var72 = 53214420 + 1622;
                     var92 = -53214420 + -22103;
                     var92 = 53214420 + 1613;
                     KnifeCamos.Camo var37 = new KnifeCamos.Camo("Crimson Web", "crimson_web", "Black spiderwebs over a crimson lacquer");
                     var72 = 53214420 + 1638;
                     var92 = -53214420 + -1006;
                     var92 = 53214420 + 1607;
                     List var14 = List.of(var13, var24, var37, new KnifeCamos.Camo("Tiger Tooth", "tiger_tooth", "Sharp black stripes on warm golden metal"));
                     int var54 = 53214420 + 1618;
                     var59 = 53214420 + 22782;
                     var72 = (int)var7;
                     var59 = 53214420 + 1606;
                     var72 = -53214420 + -5693;
                     var92 = (int)var7;
                     var72 = 53214420 + 1625;
                     var92 = -53214420 + -13538;
                     KnifeCamos.Camo var25 = new KnifeCamos.Camo("Marble Fade", "marble_fade", "Flowing red, blue and gold marble");
                     var59 = 53214420 + 1585;
                     var72 = 53214420 + 29653;
                     var92 = (int)var7;
                     var72 = 53214420 + 1581;
                     var92 = 53214420 + 5561;
                     var92 = 53214420 + 1630;
                     KnifeCamos.Camo var38 = new KnifeCamos.Camo("Sapphire", "sapphire", "Deep blue crystalline swirls");
                     var72 = 53214420 + 1667;
                     var92 = -53214420 + -1204;
                     var92 = 53214420 + 1599;
                     KnifeCamos.Camo var55 = new KnifeCamos.Camo("Slaughter", "slaughter", "Scarlet and silver abstract camouflage");
                     var92 = 53214420 + 1662;
                     List var26 = List.of(
                        var25, var38, var55, new KnifeCamos.Camo("Black Laminate", "black_laminate", "Dark steel with layered charcoal grips")
                     );
                     var59 = 53214420 + 1642;
                     var72 = 53214420 + 18536;
                     var92 = (int)var7;
                     var72 = 53214420 + 1632;
                     var92 = -53214420 + -14704;
                     var92 = 53214420 + 1589;
                     KnifeCamos.Camo var39 = new KnifeCamos.Camo("Case Hardened", "case_hardened", "Blue, violet and gold heat-treated steel");
                     var72 = 53214420 + 1629;
                     var92 = -53214420 + -5468;
                     var92 = 53214420 + 1582;
                     KnifeCamos.Camo var56 = new KnifeCamos.Camo("Lore", "lore", "Engraved gold scrollwork and an olive grip");
                     var92 = 53214420 + 1590;
                     KnifeCamos.Camo var69 = new KnifeCamos.Camo("Damascus Steel", "damascus_steel", "Silver and charcoal folded-steel waves");
                     List var40 = List.of(var39, var56, var69, new KnifeCamos.Camo("Autotronic", "autotronic", "Red technical inlays over brushed steel"));
                     var72 = 53214420 + 1580;
                     var92 = 53214420 + 19228;
                     var92 = 53214420 + 1660;
                     KnifeCamos.Camo var57 = new KnifeCamos.Camo("Gold", "cod_gold", "Black and gold with engraved contour lines");
                     var92 = 53214420 + 1634;
                     KnifeCamos.Camo var70 = new KnifeCamos.Camo("Damascus", "cod_damascus", "Cobalt and copper folded-metal ripples");
                     KnifeCamos.Camo var90 = new KnifeCamos.Camo("Orion", "orion", "Violet nebulae with bright amber islands");
                     List var58 = List.of(var57, var70, var90, new KnifeCamos.Camo("Interstellar", "interstellar", "A cyan and magenta galaxy full of stars"));
                     var92 = 53214420 + 1628;
                     KnifeCamos.Camo var71 = new KnifeCamos.Camo("Chroma", "chroma", "A rainbow of crystal facets with gold accents");
                     KnifeCamos.Camo var91 = new KnifeCamos.Camo("Ice Shard", "ice_shard", "Frozen blue facets and delicate white fractures");
                     KnifeCamos.Camo var118 = new KnifeCamos.Camo("Gemstone", "gemstone", "Amethyst crystal, gilded details and a wrapped grip");
                     Y = List.of(
                        var14,
                        var26,
                        var40,
                        var58,
                        List.of(var71, var91, var118, new KnifeCamos.Camo("Candy", "candy", "Red and ivory candy stripes with an emerald grip"))
                     );
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var50;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "Ê\u0012æ\u0099\u007f\"#Öf\u0088î\u0081Á\tz\u007fÜ\u008cC\u001còKÏ";
                  var4 = "Ê\u0012æ\u0099\u007f\"#Öf\u0088î\u0081Á\tz\u007fÜ\u008cC\u001còKÏ".length();
                  var1 = '\r';
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

   public static record Camo(String a, String C, String Z) {
      private static final String[] b;
      private static final String[] c;

      public String texture() {
         long var1 = 67708045514253L;
         int var10001 = 2113896960 + 26200;
         int var10002 = 2113896960 + 18773;
         int var10003 = (int)var1;
         var10002 = 2113896960 + 26203;
         var10003 = -2113896960 + -31550;
         int var10004 = (int)var1;
         return "textures/knife/camos/" + this.C + ".png";
      }

      public String swatch() {
         long var1 = 28324944196613L;
         int var10001 = 365161020 - (char)-8214;
         int var10002 = 365161020 - (char)-8251;
         int var10003 = (int)var1;
         var10002 = 365161020 - (char)-8213;
         var10003 = 365161020 - (char)-12999;
         int var10004 = (int)var1;
         return "textures/knife/camos/" + this.C + "_swatch.png";
      }

      public String name() {
         return this.a;
      }

      public String id() {
         return this.C;
      }

      public String detail() {
         return this.Z;
      }
      static {
         _vf_static: {
         String[] var5 = new String[4];
         int var3 = 0;
         String var2 = "Mä\u0097J~\u008büpqv\u009d\u0015P^uÜÍÿ¦\u0090É\u00997=Ï'\\µÝ~ø\u0090\u0013";
         int var4 = "Mä\u0097J~\u008büpqv\u009d\u0015P^uÜÍÿ¦\u0090É\u00997=Ï'\\µÝ~ø\u0090\u0013".length();
         char var1 = 11;
         int var8 = -1;

         label52:
         while (true) {
            String var10000 = var2.substring(++var8, var8 + var1);
            int var10001 = -1;

            while (true) {
               char[] var20;
               label47: {
                  char[] var11 = var10000.toCharArray();
                  int var10003 = var11.length;
                  int var6 = 0;
                  var20 = var11;
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 44;
                        case 1 -> 118;
                        case 2 -> 120;
                        case 3 -> 100;
                        case 4 -> 110;
                        case 5 -> 96;
                        default -> 108;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var28 = var20;
                        var10004 = var6;
                     }
                  }
               }

               String var35 = new String(var20).intern();
               switch (var10001) {
                  case 0:
                     var5[var3++] = var35;
                     if ((var8 += var1) >= var4) {
                        b = var5;
                        c = new String[4];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "¼Eï\u001b\u0015\t\u008e^Æ¨¼\nø\\\u0094\u0085\u009c\u0099\u0013\u00963\u0084®Ó\u008av";
                     var4 = "¼Eï\u001b\u0015\t\u008e^Æ¨¼\nø\\\u0094\u0085\u009c\u0099\u0013\u00963\u0084®Ó\u008av".length();
                     var1 = 4;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

   }
}
