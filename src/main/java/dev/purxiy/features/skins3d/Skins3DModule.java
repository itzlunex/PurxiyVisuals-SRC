package dev.purxiy.features.skins3d;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YD;
import dev.purxiy.loader.fabric.bridge.MixinListener_YK;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinOwnedSoundIdentity;
import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.joml.Matrix4f;

public final class Skins3DModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting B;
   public final dev.purxiy.core.setting.BooleanSetting M;
   public final dev.purxiy.core.setting.BooleanSetting C;
   public final dev.purxiy.core.setting.NumberSetting b;
   public final dev.purxiy.core.setting.BooleanSetting v;
   public final dev.purxiy.core.setting.BooleanSetting g;
   public final dev.purxiy.core.setting.BooleanSetting E;
   public final dev.purxiy.core.setting.NumberSetting x;
   public final dev.purxiy.core.setting.IntSetting j;
   private static final String[] a;
   private static final String[] c;

   public Skins3DModule() {
      super("skins_3d", "3D Skins", "Real 3D skins, and a wardrobe of new ones", "shirt");

      long var1 = 109493025376028L;
      long var10001 = var1 ^ 101946148537885L;
      int var3 = (int)((var1 ^ 101946148537885L) >>> 32);
      int var4 = (int)((var1 ^ 101946148537885L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      long var8 = (var1 ^ 53458022499015L) >>> 32;
      int var10 = (int)((var1 ^ 53458022499015L) << 32 >>> 32);
      int var11 = 1424075550 + (char)-14054;

      this.B = this.mode("skin", "Skin", "What you wear", SkinPreset.n.N, SkinPreset.labels());
      this.M = this.bool("size", "Own size", "Each skin its own height and build, only for you", true);
      this.C = this.bool("hide_armor", "Hide armor", "Your armor is not drawn over your skin in third person", false);
      dev.purxiy.loader.fabric.module.FeatureModule var12 = this.section("3D layer");
      this.b = var12.number("depth", "Depth", "How far the outer layer stands out", 1.0, 0.5, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.v = this.bool("others", "Other players", "Everyone's skin in 3D, not only yours", true);
      this.g = this.bool("first_person", "First person", "Your sleeves in 3D on your hands", true);
      dev.purxiy.loader.fabric.module.FeatureModule var13 = this.section("UwU Girl");
      this.E = var13.bool("uwu_voice", "UwU voice", "Occasionally says uwu, more often at three hunger icons or less", true);
      this.x = this.number("uwu_volume", "Voice volume", "Also follows the game's Players volume", 0.55, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      dev.purxiy.loader.fabric.module.FeatureModule var14 = this.section("Spider-Man");
      this.j = var14.keybind("mask_key", "Mask key", "Take off and throw the mask; press again nearby to pick it up and wear it");
      this.E.visibleWhen(() -> {
         int var3x = 0;
         long var4x = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var3x << 48 >>> 48;
         return this.preset() == SkinPreset.I;
      });
      this.x.visibleWhen(() -> {
         boolean var3x = false;
         return this.preset() == SkinPreset.I && this.E.enabled();
      });
      this.j.visibleWhen(() -> {
         long var4x = var8 << 32 | (long)var10 << 32 >>> 32;
         return this.preset() == SkinPreset.B;
      });
   }

   public SkinPreset preset() {
      return SkinPreset.byLabel(this.B.get());
   }

   @Override
   protected void onDisable() {
      Skins3dSounds.cancelAction();
      Skins3dSounds2.stop(class_310.method_1551());
      Skins3dDrawn.release();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_630 var3 = null;
      int var2x = 0;
      long var2 = 45262727351289L;
      long var10001 = var2 ^ 60732567977716L;
      int var4 = (int)((var2 ^ 60732567977716L) >>> 48);
      int var5 = (int)((var2 ^ 60732567977716L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      String[] var10002 = new String[20];
      var10002[0] = "assets/purxiy/models/skins3d/mario.vxm";
      var10002[1] = "assets/purxiy/models/skins3d/peter_griffin.vxm";
      var10002[2] = "assets/purxiy/models/skins3d/pikachu.vxm";
      var10002[3] = "assets/purxiy/models/skins3d/spiderman.vxm";
      var10002[4] = "assets/purxiy/models/skins3d/spiderman_mask_dropped.vxm";
      var10002[5] = "assets/purxiy/models/skins3d/spiderman_mask_shell.vxm";
      var10002[6] = "assets/purxiy/models/skins3d/spiderman_unmasked.vxm";
      var10002[7] = "assets/purxiy/models/skins3d/spongebob.vxm";
      var10002[8] = "assets/purxiy/models/skins3d/uwu_girl.vxm";
      var10002[9] = "assets/purxiy/sounds/skins3d/uwu.ogg";
      var10002[10] = "assets/purxiy/textures/skins3d/egirl.png";
      var10002[11] = "assets/purxiy/textures/skins3d/mario.png";
      var10002[12] = "assets/purxiy/textures/skins3d/peter_griffin.png";
      var10002[13] = "assets/purxiy/textures/skins3d/pikachu.png";
      var10002[14] = "assets/purxiy/textures/skins3d/shinobi.png";
      var10002[15] = "assets/purxiy/textures/skins3d/spiderman.png";
      var10002[16] = "assets/purxiy/textures/skins3d/spiderman_unmasked.png";
      var10002[17] = "assets/purxiy/textures/skins3d/spongebob.png";
      var10002[18] = "assets/purxiy/textures/skins3d/stargazer.png";
      var10002[19] = "assets/purxiy/textures/skins3d/uwu_girl.png";
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of(var10002)));
      int var7 = -1932889290 + -((char)-1463);
      int var10003 = 1933020360 - (char)-13982;
      int var10004 = (int)var2;
      var1.own(MixinOwnedSoundIdentity.install(var1, "assets/purxiy/sound-events-skins3d.json"));
      int var8 = -1932889290 + -((char)-1477);
      var10003 = -1932889290 + -((char)-2170);
      var10004 = (int)var2;
      var10003 = -1932889290 + -((char)-1472);
      var10004 = 1933020360 - (char)-25065;
      var10004 = -1932889290 + -((char)-1458);
      var1.own(
         MixinSHA256.install(var1, List.of("shaders/core/mount.fsh", "shaders/core/mount.vsh", "shaders/core/skins3d_stage.fsh", "shaders/core/skins3d_stage.vsh"))
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      Skins3dDrawn.install(this, var1);
      var1.own(Skins3dDrawn::uninstall);
      var1.own(MixinListener_YD.install(new MixinListener_YD.j() {
         @Override
         public void pose(class_591 var1, class_10055 var2) {
            Skins3dDrawn.pose(var1, var2);
         }

         @Override
         public void hand(class_591 var1, class_2960 var2, class_630 var3) {
            Skins3dDrawn.hand(var1, var2, var3);
         }

         @Override
         public void handPose(class_630 var1) {
            Skins3dDrawn.handPose(var1);
         }

         @Override
         public void hideArmor(Object var1, class_10055 var2) {
            Skins3dDrawn.hideArmor(var1, var2);
         }

         @Override
         public class_8685 wear(class_742 var1, class_8685 var2) {
            return Skins3dDrawn.wear(var1, var2);
         }

         @Override
         public void size(Object var1, class_10055 var2) {
            Skins3dDrawn.size(var1, var2);
         }

         @Override
         public void shape(class_591 var1, class_10055 var2) {
            Skins3dDrawn.shape(var1, var2);
         }

         @Override
         public void frame() {
            Skins3dDrawn.frame();
         }

         @Override
         public void reloaded() {
            Skins3dDrawn.reloaded();
         }
      }));
      Skins3dDrawn.equipment(MixinListener_YK.equipment());
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_P.model(new dev.purxiy.loader.fabric.bridge.MixinListener_P.x() {
         private static final String a;

         @Override
         public dev.purxiy.loader.fabric.bridge.MixinListener_P.e body(class_8685 var1) {
            Skins3dISO885912.Inner_r var2 = Skins3dDrawn.layers(var1);
            return var2 == null ? null : new dev.purxiy.loader.fabric.bridge.MixinListener_P.e(var1, var2.C, var2.n, var2.y, Skins3dDrawn.layer(var2.R[0]));
         }

         @Override
         public int triangles(ByteBuffer var1, dev.purxiy.loader.fabric.bridge.MixinListener_P.e var2, int var3, Matrix4f var4) {
            long var5 = 38047169175052L;
            if (var3 >= 0 && var3 < 6) {
               Skins3dISO885912.Inner_r var7 = Skins3dDrawn.layers(var2.skin());
               return var7 == null ? 0 : Skins3dDrawn.triangles(var1, var7.R[var3], var4);
            } else {
               throw new IllegalArgumentException(a);
            }
         }

         @Override
         public void build(Matrix4f var1, int var2) {
            Skins3dDrawn.build(var1, var2);
         }

         @Override
         public float height() {
            return Skins3dDrawn.yourHeight();
         }

         @Override
         public float width() {
            return Skins3dDrawn.bodyWidth();
         }

         @Override
         public float armSpread() {
            return Skins3dDrawn.armSpread();
         }
         static {
            _vf_static: {
            int var3 = 0;
            char[] var10001 = "+5\u0014\u0013\u0018N~B:\u0014\u0013\u0000FhB+\u0003\u0000\u0000".toCharArray();
            int var10003 = var10001.length;
            int var0 = 0;
            char[] var10 = var10001;
            var3 = var10003;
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
                  case 0 -> 98;
                  case 1 -> 91;
                  case 2 -> 98;
                  case 3 -> 114;
                  case 4 -> 116;
                  case 5 -> 39;
                  default -> 26;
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
      }));
      var1.own(MixinListener_YK.paint(Skins3dDrawn::paintPart));
      var1.own(MixinListener_YK.extract(Skins3dISO885913::extract));
      var1.own(MixinListener_YK.world(Skins3dPipeline2::render));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_P.sculpted(new dev.purxiy.loader.fabric.bridge.MixinListener_P.a() {
         @Override
         public float[] bounds(class_630 var1) {
            return Skins3dDrawn.bounds(var1);
         }

         @Override
         public int accent() {
            SkinPreset var1 = Skins3DModule.this.preset();
            return var1 == SkinPreset.n ? 0 : var1.y;
         }
      }));
      var1.own(MixinListener_Y1.BODY_HEIGHT.subscribe(0, Skins3dDrawn::drawnHeight));
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new Skins3dScreen(this)));
      var1.own(Skins3dWardrobe::release);
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(var0 -> {
         Skins3dSounds.tick(var0);
         Skins3dSounds2.tick(var0);
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var0 -> {
         Skins3dSounds.leave();
         Skins3dSounds2.stop(var0);
         Skins3dISO885913.clear();
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((_l_var3, var4x, var5x) -> {
         int var0 = 0;
         long var6x = (long)var0 << 48 | (long)var5 << 32 >>> 16 | (long)var2x << 48 >>> 48;
         boolean var8x = false;
         if (var5x == 1) {
            Skins3dSounds.onKey(_l_var3);
         }
      }));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new Skins3dHelper_W(this);
   }
   static {
      String[] var5 = new String[59];
      int var3 = 0;
      String var2 = "Ø[cèó±x\u0004\u009b\u0088 \u001b\u0080\bÌ\u0013\u0097I¸K\u0087P\u0016,Ø]\u0088q¤Ù\u0096sÓ\u0081o\f\u00045\u0003î]¢\b\u0081À$e96Í],3ùï\u0097ÌU¸\u008c#\u0002¨>X8\u0081x§ß\u000e>~ó¤Õ\u008d\u0086ôK_\u009d\u0004à\u0018èù,´\u007f\f\u0005\u001a5ÛÚòóoÙÌ\u001dª:sh\u009eª \u000bÔ«©ór\u0004ÏÏ'ð¬CÈ\u009céÞ\te¢¿ÀØ\bõ\u0080\u008d¤~ÖÃ´\u0006F<\u0086\u008a5ÄIÐ\u0010\u000b¸µ\u009e¹&\u008b«©®\u0099\u0004n>c\u001e<\u0001\u0086®£Õ£û}\u0014\u0098\u0098á\u009a\u0081Æ@µ}>ß\u0016°BF¼×*MdÆÖ4\u008cY~+\u00ad\u001bÓ£gÒ8\b\\\u001e¬Î&\u000e2½%C\tóêpvuª2¥Q?¼höñP55\u009dsØÝqUFþ\u009aE·2\u008a¥õyÞö\u009b\u0016\"u0ü[ù\u00ad°ôM´wìÁ\u0089À¦íMó@Êð:ýþ,\u0001KC\tnã~Á8\u0004Úa\u0098\u009f\fhÀU½\u0010¥Åä\u0082\u0082\u0091Ñ(úâÅ¶#Cü\u0014\u0016*óâ_zØÖ=õW\u0019\u0019}óeM*î?\\¨U\u0002óÝ\u0017ù¾iÀÆ\bIÀ>¬w×r\u0094\u0016\u0011¡ú§\u0085AG* Dû\u009dCZÜÈÓ$\u00057u5\b\u001f³2Dñ?[Ò\u001e©xí\u009cg&\u001bÆ+Ù\u008a.m2\u001d\u0004o%\u008fò¶Ô B\u000b\u0092ë ôò\n\u000b\u0000kT2~ß)A?\"â\u0000Î0Ôl\u000fñ\u009fÖþmV±-¾\u0089¬\u0093ÿ§Ææ\u0095\u0001\u0010sÛV\u009d¦Sw³)?Û:LØt6êO¶\u000fLùK\u0013\u0097\u008cIà\u008fUÚÙ\u0014\u0080>¸Ôá¢>\u0084\u0097{þª\u0000\u0007Øõä+\u009böé4¦\u0013L\u001e\u0000k1Ê\u0007\u007fÓv\\á{\u009b\u009c-Co[k,\u0017\u0004\u00ad^º\u0084Ö\u001bw\u0088³«\u0096Ë\u001aq\nßÿ^L\u008e\u000eZð.\b\t\f'\u008b°.âY¬<\n\u0016[6ã\u0015É\u000bY¾\u0005'æ\u009fF\u0019S¶òª×ýË\u0018X%?7+\u0098(²Å¹\"Ek\u008a\u0095r@\fÄ$úÒiÉ\u0083Õ\u0091\n\u0007la>\u0016@Ù9^10Ý-!O¿|oódÖ½}\u0096\u0089á¨\u001a:³à\u0085B`\u0082?Ö  \u0095[laÐ\tû¸ßè¯\r\u0080ÎÂ+\u0096$¥²\u001e\u00109Ú´\u0081#Çf°Íù¬\u0003bÐ\u000eÖd¸ÚPÑüâ\u0090\u0086\u00982\u009a²&Ìï\u0003\u0017ûwç\u0092uú\u009føÒ9p´\u000eã·éuB9\u0098ÝÖ\u0004îënrí\u0098Á4Ý#Ê7Qr°¤\u008d\u0001)\\¬#¤Ãµ^\u009cX\u0093~\u0004Z\u00034÷V\u0004\u000f?Õ\u008c\u0017\u008f\u0004\u0019\u008eôdõ\u0086>ì=c\u0090\u0018ÔWï\u0089B;d$\u0080åê\byËCRJ(c56\u0018Ý Ù\u001dI¸\u0018r\u0015~\u0005·\u0089\u0094Lá¹PNÎ\u0093ÌoÇM0.þ¶0g\u00048\u0082Y\u0012ç´Äó±¸L \fÖ²\u000f\u0006ÛÞºZ\f%²Øó¡\u0013ó¢DJIÈ(uá4Ö\u001dO;\u0095î\u001aìä¼º¤Î²ö¦y'q4äµ\u001añ9¿h)\u0012zÍû\u0080[%|O.KÃó\u0092åÇ$\u0084\r8\u0090 32LÕ\u0089ÏGlkòú\u008e¥\u0014\u000b¶\nxJ\u0097\u0017U9à×Z2\u009bªú.¼òÐ3\b\u0089\u009bÛèî\u0085¡9\u009c\u00164ã V\u0087Ê\u0085/%fÛ[«\u0091°\u008d\"ÚéEÛ@uß\u001b\u0090i\u0092\t§Ú'Þf1\\îX_è*W\u0086p:\u0095Ò*&Ìl¨*4c¬ÿ\u0095\u008aÄÄ\u001bçô,d@3<\r*¿¥\u0015~)7µ\u000e\u0088k\u00adõ*µí,W\u001e\u007f[\u0093âÚmü\u008c¹¢®rú¾ø$ATâ¹Úp!\u008fk/g´Öþ®Ì\u000b@8¢S)\u0007!zÎÔL\u0002õÉ\u0016\be \u008a.ÂÅ-Î0ZyÜÿa:\u0093s\u0019Å:\u0084s\u0003þ\u0088Á§=\u0095],ó(äï\u0007hxq\u0086\u0086áw\u001dÈ\u0090\u00804?v@=Vw\u0000Ý\u0086üª\u001e\u001a\u001dJï\u001a8xlZ7þ.ÞQô\bÌëI\u0087ì#þ¥\u0005JkuBJ0tI¤\u009eIê+8;Ç?ZÿÜ\u009cþÛôBð\t¡;o°\u0084sôü\"j\u0091\b=\u0081~À!d\fbü\u0016qÄù!3\r\u008fv\u009bÃ\u0096¾Ó\u008eSíÐk\u008f\u0005\u009b\u0002ko\u0089\f;j6>\u0015ÇP¢è\u0007\u0003¬\b\u0083î¡Ð\u0089e\u0014\u008a5ö}DE\u0013=úÛÖÓëÝ\\\u009d¡ 4qð»\u009d\b$Ñ~ÿpËeÔ²|¾\u0081\u0000\u0085kºíkG\u0093ß\u0006*\u008eÏ÷\u0011 \u008337,Mj3§ýa'Pm¢\u009có²Xe\u0092\u008a}¡\bÇ_(!6¢\u0081.±\u008aèXUPý:\u0013G\u00ad´ù\b«.\u0004 TÄp5\u0013ÁøÒ\u0084Ï\b\u0085\u0088\u0018 ¤%²\u0097ÏÔÖj}¾ñ\u0007ôÓ\u0018=y&`\u001a\u0005\u000bû6Ojé\u0082am·fvªï\u0081ª\u001f£MU\"*ä\f\u0006k[øóc÷ÄÏ?ØÁ(¡#\u001b\u0094ÄaÆü\u0012¬ÄÒâÛ\u0013¥kä6Úü¬Ð\u0007ÜJÏ%8~+\u0097'\u008e\u0091'\u0080úaÃLAðzp\u0097\u0098M>Á\u001d[zNÂ\u0011\u0003ú\u001e\f\u001eå\u00ad]+(\u0098å\u0089Vª_Í\u00970Z7ìÇ»ÒäZé=¨$j\u0013\u009d\u0098v¬úþñØ¹Ì}ñÄC\u0091i\u0015 tV-¨¬u\u0090Ç ã*E\u0083\u0091+`Qþ\u00adS²ÙºÔæ\u0098\b\nU|'Í\u0005ô<N\u0002\u000b";
      int var4 = "Ø[cèó±x\u0004\u009b\u0088 \u001b\u0080\bÌ\u0013\u0097I¸K\u0087P\u0016,Ø]\u0088q¤Ù\u0096sÓ\u0081o\f\u00045\u0003î]¢\b\u0081À$e96Í],3ùï\u0097ÌU¸\u008c#\u0002¨>X8\u0081x§ß\u000e>~ó¤Õ\u008d\u0086ôK_\u009d\u0004à\u0018èù,´\u007f\f\u0005\u001a5ÛÚòóoÙÌ\u001dª:sh\u009eª \u000bÔ«©ór\u0004ÏÏ'ð¬CÈ\u009céÞ\te¢¿ÀØ\bõ\u0080\u008d¤~ÖÃ´\u0006F<\u0086\u008a5ÄIÐ\u0010\u000b¸µ\u009e¹&\u008b«©®\u0099\u0004n>c\u001e<\u0001\u0086®£Õ£û}\u0014\u0098\u0098á\u009a\u0081Æ@µ}>ß\u0016°BF¼×*MdÆÖ4\u008cY~+\u00ad\u001bÓ£gÒ8\b\\\u001e¬Î&\u000e2½%C\tóêpvuª2¥Q?¼höñP55\u009dsØÝqUFþ\u009aE·2\u008a¥õyÞö\u009b\u0016\"u0ü[ù\u00ad°ôM´wìÁ\u0089À¦íMó@Êð:ýþ,\u0001KC\tnã~Á8\u0004Úa\u0098\u009f\fhÀU½\u0010¥Åä\u0082\u0082\u0091Ñ(úâÅ¶#Cü\u0014\u0016*óâ_zØÖ=õW\u0019\u0019}óeM*î?\\¨U\u0002óÝ\u0017ù¾iÀÆ\bIÀ>¬w×r\u0094\u0016\u0011¡ú§\u0085AG* Dû\u009dCZÜÈÓ$\u00057u5\b\u001f³2Dñ?[Ò\u001e©xí\u009cg&\u001bÆ+Ù\u008a.m2\u001d\u0004o%\u008fò¶Ô B\u000b\u0092ë ôò\n\u000b\u0000kT2~ß)A?\"â\u0000Î0Ôl\u000fñ\u009fÖþmV±-¾\u0089¬\u0093ÿ§Ææ\u0095\u0001\u0010sÛV\u009d¦Sw³)?Û:LØt6êO¶\u000fLùK\u0013\u0097\u008cIà\u008fUÚÙ\u0014\u0080>¸Ôá¢>\u0084\u0097{þª\u0000\u0007Øõä+\u009böé4¦\u0013L\u001e\u0000k1Ê\u0007\u007fÓv\\á{\u009b\u009c-Co[k,\u0017\u0004\u00ad^º\u0084Ö\u001bw\u0088³«\u0096Ë\u001aq\nßÿ^L\u008e\u000eZð.\b\t\f'\u008b°.âY¬<\n\u0016[6ã\u0015É\u000bY¾\u0005'æ\u009fF\u0019S¶òª×ýË\u0018X%?7+\u0098(²Å¹\"Ek\u008a\u0095r@\fÄ$úÒiÉ\u0083Õ\u0091\n\u0007la>\u0016@Ù9^10Ý-!O¿|oódÖ½}\u0096\u0089á¨\u001a:³à\u0085B`\u0082?Ö  \u0095[laÐ\tû¸ßè¯\r\u0080ÎÂ+\u0096$¥²\u001e\u00109Ú´\u0081#Çf°Íù¬\u0003bÐ\u000eÖd¸ÚPÑüâ\u0090\u0086\u00982\u009a²&Ìï\u0003\u0017ûwç\u0092uú\u009føÒ9p´\u000eã·éuB9\u0098ÝÖ\u0004îënrí\u0098Á4Ý#Ê7Qr°¤\u008d\u0001)\\¬#¤Ãµ^\u009cX\u0093~\u0004Z\u00034÷V\u0004\u000f?Õ\u008c\u0017\u008f\u0004\u0019\u008eôdõ\u0086>ì=c\u0090\u0018ÔWï\u0089B;d$\u0080åê\byËCRJ(c56\u0018Ý Ù\u001dI¸\u0018r\u0015~\u0005·\u0089\u0094Lá¹PNÎ\u0093ÌoÇM0.þ¶0g\u00048\u0082Y\u0012ç´Äó±¸L \fÖ²\u000f\u0006ÛÞºZ\f%²Øó¡\u0013ó¢DJIÈ(uá4Ö\u001dO;\u0095î\u001aìä¼º¤Î²ö¦y'q4äµ\u001añ9¿h)\u0012zÍû\u0080[%|O.KÃó\u0092åÇ$\u0084\r8\u0090 32LÕ\u0089ÏGlkòú\u008e¥\u0014\u000b¶\nxJ\u0097\u0017U9à×Z2\u009bªú.¼òÐ3\b\u0089\u009bÛèî\u0085¡9\u009c\u00164ã V\u0087Ê\u0085/%fÛ[«\u0091°\u008d\"ÚéEÛ@uß\u001b\u0090i\u0092\t§Ú'Þf1\\îX_è*W\u0086p:\u0095Ò*&Ìl¨*4c¬ÿ\u0095\u008aÄÄ\u001bçô,d@3<\r*¿¥\u0015~)7µ\u000e\u0088k\u00adõ*µí,W\u001e\u007f[\u0093âÚmü\u008c¹¢®rú¾ø$ATâ¹Úp!\u008fk/g´Öþ®Ì\u000b@8¢S)\u0007!zÎÔL\u0002õÉ\u0016\be \u008a.ÂÅ-Î0ZyÜÿa:\u0093s\u0019Å:\u0084s\u0003þ\u0088Á§=\u0095],ó(äï\u0007hxq\u0086\u0086áw\u001dÈ\u0090\u00804?v@=Vw\u0000Ý\u0086üª\u001e\u001a\u001dJï\u001a8xlZ7þ.ÞQô\bÌëI\u0087ì#þ¥\u0005JkuBJ0tI¤\u009eIê+8;Ç?ZÿÜ\u009cþÛôBð\t¡;o°\u0084sôü\"j\u0091\b=\u0081~À!d\fbü\u0016qÄù!3\r\u008fv\u009bÃ\u0096¾Ó\u008eSíÐk\u008f\u0005\u009b\u0002ko\u0089\f;j6>\u0015ÇP¢è\u0007\u0003¬\b\u0083î¡Ð\u0089e\u0014\u008a5ö}DE\u0013=úÛÖÓëÝ\\\u009d¡ 4qð»\u009d\b$Ñ~ÿpËeÔ²|¾\u0081\u0000\u0085kºíkG\u0093ß\u0006*\u008eÏ÷\u0011 \u008337,Mj3§ýa'Pm¢\u009có²Xe\u0092\u008a}¡\bÇ_(!6¢\u0081.±\u008aèXUPý:\u0013G\u00ad´ù\b«.\u0004 TÄp5\u0013ÁøÒ\u0084Ï\b\u0085\u0088\u0018 ¤%²\u0097ÏÔÖj}¾ñ\u0007ôÓ\u0018=y&`\u001a\u0005\u000bû6Ojé\u0082am·fvªï\u0081ª\u001f£MU\"*ä\f\u0006k[øóc÷ÄÏ?ØÁ(¡#\u001b\u0094ÄaÆü\u0012¬ÄÒâÛ\u0013¥kä6Úü¬Ð\u0007ÜJÏ%8~+\u0097'\u008e\u0091'\u0080úaÃLAðzp\u0097\u0098M>Á\u001d[zNÂ\u0011\u0003ú\u001e\f\u001eå\u00ad]+(\u0098å\u0089Vª_Í\u00970Z7ìÇ»ÒäZé=¨$j\u0013\u009d\u0098v¬úþñØ¹Ì}ñÄC\u0091i\u0015 tV-¨¬u\u0090Ç ã*E\u0083\u0091+`Qþ\u00adS²ÙºÔæ\u0098\b\nU|'Í\u0005ô<N\u0002\u000b"
         .length();
      char var1 = '\r';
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
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 21;
                     case 1 -> 87;
                     case 2 -> 6;
                     case 3 -> 120;
                     case 4 -> 50;
                     case 5 -> 32;
                     default -> 11;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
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
                     a = var5;
                     c = new String[59];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "¥À.ò^ËS\u0005ã\bM¦\u0088ò;ÍgÌ\u009a\fÐþ\u008d\u000fK$Ö°±»(\u0091í<j2&L5®\u001aM&¸7©úú\u0094YEó\u0082zSÙNf`-0\u0012Ï'\u000fh¦ÒnN\u0018ð\u0011\u0000¬\u0099ñªØï\u0001";
                  var4 = "¥À.ò^ËS\u0005ã\bM¦\u0088ò;ÍgÌ\u009a\fÐþ\u008d\u000fK$Ö°±»(\u0091í<j2&L5®\u001aM&¸7©úú\u0094YEó\u0082zSÙNf`-0\u0012Ï'\u000fh¦ÒnN\u0018ð\u0011\u0000¬\u0099ñªØï\u0001"
                     .length();
                  var1 = '*';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
