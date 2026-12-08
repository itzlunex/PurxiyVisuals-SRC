package dev.purxiy.features.hand;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.setting.IntSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YB;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.joml.Matrix4f;

public final class HandMovementModule extends FeatureModule {
   public static final String x;
   public static final String c;
   public static final String g;
   public static final String Y;
   public static final String v;
   public static final String J;
   public static final String y;
   public static final String h;
   public static final String b;
   public static final String j;
   private static final dev.purxiy.core.setting.NumberSetting.a i;
   private static final dev.purxiy.core.setting.NumberSetting.a V;
   public final ModeSetting F;
   public final ModeSetting H;
   public final dev.purxiy.core.setting.BooleanSetting A;
   public final HandMovementModule.HandPlacement p;
   public final HandMovementModule.HandPlacement a;
   public final ModeSetting m;
   public final dev.purxiy.core.setting.NumberSetting q;
   public final dev.purxiy.core.setting.NumberSetting k;
   public final dev.purxiy.core.setting.BooleanSetting N;
   public final dev.purxiy.core.setting.NumberSetting u;
   public final dev.purxiy.core.setting.NumberSetting D;
   public final dev.purxiy.core.setting.BooleanSetting K;
   public final dev.purxiy.core.setting.NumberSetting t;
   public final dev.purxiy.core.setting.NumberSetting C;
   public final dev.purxiy.core.setting.NumberSetting n;
   public final dev.purxiy.core.setting.NumberSetting G;
   public final ModeSetting r;
   public final dev.purxiy.core.setting.BooleanSetting l;
   public final dev.purxiy.core.setting.BooleanSetting O;
   public final IntSetting U;
   private final HandHandStudio Q;
   public static int s;
   private static final String[] d;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] o;

   public HandMovementModule() {
      super("hand_movement", "Hand Movement", "Place, swing and move your hand your way", "hand");

            int var1x = 0;
long var1 = 106050506996558L;
      long var3 = var1 ^ 98628626725294L;
      long var10001 = var1 ^ 18434255250936L;
      int var5 = (int)((var1 ^ 18434255250936L) >>> 48);
      int var6 = (int)((var1 ^ 18434255250936L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 91634976966029L;
      int var10 = -825478860 - -1584;

      FeatureModule var11 = this.section("Placement");
      this.F = var11.mode("preset", "Placement", "A starting point: the studio fine-tunes it", "Vanilla", dev.purxiy.features.hand.HandCustom.names());
      String[] var193 = new String[2];
      var193[0] = "Main hand";
      var193[1] = "Off hand";
      this.H = this.mode("editing", "Editing", "Which hand the sliders move", "Main hand", var193);
      this.A = this.bool("mirror", "Mirror off hand", "Off hand follows, mirrored", true);
      this.p = new HandMovementModule.HandPlacement(this, "main");
      this.a = new HandMovementModule.HandPlacement(this, "off");
      FeatureModule var12 = this.section("Swing");
      String[] var199 = new String[5];
      var199[0] = "Vanilla";
      var199[1] = "Smooth";
      var199[2] = "Chop";
      var199[3] = "Slash";
      var199[4] = "Punch";
      this.m = var12.mode("swing", "Style", "How you hit, chop and mine", "Smooth", var199);
      this.q = this.number("swing_speed", "Speed", "How quick it looks (only to you)", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.k = this.number("swing_amount", "Intensity", "How far your hand swings", 1.0, 0.0, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      FeatureModule var13 = this.section("Swing blur");
      this.N = var13.bool("blur", "Swing blur", "A clean trail as you chop or hit", true);
      this.u = this.number("blur_length", "Length", "How far back the trail reaches", 0.35, 0.1, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.D = this.number("blur_strength", "Strength", "How clearly the trail shows", 0.6, 0.1, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.K = this.bool("blur_radiance", "Radiance light", "With Radiance, the trail glows too", true);
      FeatureModule var14 = this.section("Movement");
      this.t = var14.number("sway", "Sway", "Your hand trails as you look around", 1.0, 0.0, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.C = this.number("bobbing", "Bobbing", "As you walk (with View Bobbing on)", 1.0, 0.0, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.n = this.number("momentum", "Momentum", "Leans as you strafe, dips as you land", 0.5, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.G = this.number("breathing", "Breathing", "A slow float while you stand still", 0.4, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      FeatureModule var15 = this.section("Items");
      String[] var212 = new String[3];
      var212[0] = "Vanilla";
      var212[1] = "Smooth";
      var212[2] = "Instant";
      this.r = var15.mode("equip", "Switching", "How a new item comes up", "Smooth", var212);
      this.l = this.bool("cooldown_dip", "Cooldown dip", "Lowered while your attack recharges", true);
      this.O = this.bool("empty_hand", "Empty hand", "Show your arm when you hold nothing", true);
      this.U = this.keybind("studio_key", "Studio key", "Opens the Hand Studio in game");
      this.Q = new HandHandStudio(this);
      this.H.visibleWhen(() -> {
         int var3x = 0;
         long var4 = (long)var1x << 48 | (long)var6 << 32 >>> 16 | (long)var3x << 48 >>> 48;
         boolean var6x = false;
         return !this.A.enabled();
      });
      this.p.visibleWhen(() -> {
         boolean var3x = false;
         return this.A.enabled() || this.H.is(a(177075570 + (char)-26301, 177075570 + (char)-18212, (int)var3));
      });
      this.a.visibleWhen(() -> {
         boolean var3x = false;
         return !this.A.enabled() && this.H.is(a(-1601413260 - -4978, -1601413260 - -5837, (int)var8));
      });
      this.u.visibleWhen(this.N::enabled);
      this.D.visibleWhen(this.N::enabled);
      this.K.visibleWhen(this.N::enabled);
      this.enabledByDefault();
   }

   @Override
   public dev.purxiy.ui.screen.ScreenListener_T studio() {
      return this.Q;
   }

   public void onKey(int var1) {
      if (this.U.matches(var1)) {
         ModuleBridge.open(this.id());
      }
   }

   public void choosePreset(String var1) {
      HandCustom.Inner_b var2 = dev.purxiy.features.hand.HandCustom.byName(var1);
      if (var2 != null) {
         this.edited().set(var2.values());
         this.F.set(var1);
      }
   }

   public HandMovementModule.HandPlacement offPlacement() {
      return this.A.enabled() ? this.p : this.a;
   }

   public HandMovementModule.HandPlacement edited() {
      if (!this.A.enabled()) {
         if (!this.H.is("Main hand")) {
            return this.a;
         }
      }

      return this.p;
   }

   public SwingStyle swingStyle() {
      String var3 = this.m.get();

      return switch (var3) {
         case "Vanilla" -> SwingStyle.m;
         case "Chop" -> SwingStyle.v;
         case "Slash" -> SwingStyle.Q;
         case "Punch" -> SwingStyle.a;
         default -> SwingStyle.f;
      };
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_746 var3 = null;
      long var2 = 43749414792702L;
      long var4 = var2 ^ 28034377117990L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/hand_trail.fsh",
               "shaders/core/hand_trail.vsh",
               "shaders/core/hand_trail_composite.fsh",
               "shaders/core/hand_trail_composite.vsh",
               "shaders/include/hand_trail.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      HandSmooth.install(this, var1);
      var1.own(HandSmooth::uninstall);
      var1.own(HandPipeline::releaseResources);
      var1.own(HandPipeline2::releaseResources);
      var1.own(HandPurxiyHandMaskVertices::releaseResources);
      var1.own(MixinListener_YB.install(new MixinListener_YB.o() {
         @Override
         public boolean active() {
            return HandSmooth.active();
         }

         @Override
         public boolean swingsOwned() {
            return HandSmooth.swingsOwned();
         }

         @Override
         public double clock() {
            return HandSmooth.clock();
         }

         @Override
         public void frame() {
            HandSmooth.frame();
         }

         @Override
         public void onSwing(class_1268 var1, int var2) {
            HandSmooth.onSwing(var1, var2);
         }

         @Override
         public boolean swingingWithin(class_1268 var1, float var2) {
            return HandSmooth.swingingWithin(var1, var2);
         }

         @Override
         public class_1268 lastSwung() {
            return HandSmooth.lastSwung();
         }

         @Override
         public float swingSeconds(class_1268 var1) {
            return HandSmooth.swingSeconds(var1);
         }

         @Override
         public void beginHands(class_4587 var1, float var2, class_746 var3) {
            HandSmooth.beginHands(var1, var2, var3);
         }

         @Override
         public float swayPitch(float var1) {
            return HandSmooth.swayPitch(var1);
         }

         @Override
         public float swayYaw(float var1) {
            return HandSmooth.swayYaw(var1);
         }

         @Override
         public void place(class_4587 var1, class_1268 var2, int var3) {
            HandSmooth.place(var1, var2, var3);
         }

         @Override
         public Matrix4f placement(class_1268 var1, int var2, float var3, Matrix4f var4) {
            return HandSmooth.placement(var1, var2, var3, var4);
         }

         @Override
         public float equip(class_1268 var1, float var2) {
            return HandSmooth.equip(var1, var2);
         }

         @Override
         public boolean instantSwitch() {
            return HandSmooth.instantSwitch();
         }

         @Override
         public boolean cooldownDip() {
            return HandSmooth.cooldownDip();
         }

         @Override
         public boolean emptyHandShown() {
            return HandSmooth.emptyHandShown();
         }

         @Override
         public boolean swingItem(class_4587 var1, class_1268 var2, int var3) {
            return HandSmooth.swingItem(var1, var2, var3);
         }

         @Override
         public void armPose(class_4587 var1, class_1268 var2, int var3, float var4) {
            HandSmooth.armPose(var1, var2, var3, var4);
         }

         @Override
         public class_1799 preview(class_1268 var1) {
            return HandSmooth.preview(var1);
         }

         @Override
         public float studioLowered(class_1799 var1) {
            return HandSmooth.studioLowered(var1);
         }

         @Override
         public void traceLowered(float var1) {
            HandSmooth.traceLowered(var1);
         }
      }));
      var1.own(MixinListener_YH.install(new MixinListener_YH.v() {
         @Override
         public void hudProjection(int var1, int var2, float var3) {
            dev.purxiy.features.hand.HandPipeline.hudProjection(var1, var2, var3);
         }

         @Override
         public float fov() {
            return dev.purxiy.features.hand.HandPipeline.fov();
         }

         @Override
         public void beginHands(int var1, boolean var2) {
            dev.purxiy.features.hand.HandPipeline.beginHands(var1, var2);
         }

         @Override
         public class_11659 collector(class_1268 var1, class_11659 var2) {
            return dev.purxiy.features.hand.HandPipeline.collector(var1, var2);
         }

         @Override
         public void endHand() {
            dev.purxiy.features.hand.HandPipeline.endHand();
         }

         @Override
         public void sweeps(boolean var1) {
            dev.purxiy.features.hand.HandPipeline.sweeps(var1);
         }

         @Override
         public void sweep(class_1268 var1, dev.purxiy.loader.fabric.bridge.MixinListener_Z var2) {
            dev.purxiy.features.hand.HandPipeline.sweep(var1, var2);
         }

         @Override
         public void composite() {
            dev.purxiy.features.hand.HandPipeline.composite();
         }
      }));
      var1.own(MixinListener_Y1.HAND_COMPOSITE.subscribe(0, HandPipeline::composite));
      var1.own(MixinListener_Y1.FRAME_END.subscribe(0, HandPipeline::frameEnded));
      var1.own(MixinListener_Y1.HAND_MASK.subscribe(0, new MixinListener_Y1.m() {
         @Override
         public void want() {
            dev.purxiy.features.hand.HandPurxiyHandMaskVertices.want();
         }

         @Override
         public GpuTextureView draw() {
            return dev.purxiy.features.hand.HandPurxiyHandMaskVertices.draw();
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("hand-studio", HandHandStudio::measuring));
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new HandScreen(this, this.Q)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((_l_var3, var4x, var5) -> {
         if (var5 == 1 && class_310.method_1551().field_1755 == null) {
            this.onKey(_l_var3);
         }
      }));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new HandHelper_T(this);
   }
   static {
      long var13 = 139875480432732L;
      long var15 = var13 ^ 12544825637145L;
      long var10001 = var13 ^ 9017374900470L;
      int var17 = (int)((var13 ^ 9017374900470L) >>> 32);
      int var18 = (int)((var13 ^ 9017374900470L) << 32 >>> 48);
      int var19 = (int)(var10001 << 48 >>> 48);
      String[] var11 = new String[96];
      int var9 = 0;
      String var8 = "Ô\rC\u000e\u008fcÛOÁ\u00899\u00056¹L#Å#ò»>\u0016EW&H\u007f\u0097\u0099\u0092+E\u009eÇ\"\u008eÖµ\\Ä4Ó&<\u0089\u0010%\u0087\u0018a@L&\u0006Oxm&2\u0017\u0005\u0095i89K\u0004ù\u0019©°%M\u0011ß\u0003¬Ú?G®^\u0018\u0081\u0098N\b\u0082H\u008cH.6C¯\"DsÍï\u009f½j\u0012\u0086ÌC]e\u0005\u008dÄÌb}%»ÝÙ<z$#Ü>ì<\u0013\u00ad\u0015U\u008dQËß\u0086¶ÎÓ\u0010~°\u00942vo÷\u0002¶\u00ad¿f\u0003\"¨u\u000e\u0004r\u008eÝæ»\u0087Û·\u0084\u00032\u0099Ø*7Áfè½îU2Ût¦[¿\u0084Õ<\u0007¯84V\u0093g\u009d\u001b\u0005i¦\u00ad\u0091£éz\u0012´Gc\u009d%½:-µI®e$\u0094&_\u001b5\u0007nÕí\u0018\u001b\u00125*·\n>\u0097ÒCµv\u0006?ÅuÊoþù\u0094cò\u0019\u0017-|'a\u0013§3Û¦ä\u0096Ôeñ\u001a\u008e/\u0087e½*#ìäHê\u009b0àF\u0011\u00998\f¥\u0002ÞSÈ\u0090'FVÈÍi\u0088\u000f¦Þ=\u0098#·D#á\nÅà÷.\u0090&úÊp¢\u0005\u0000Ræt~\u0007\rt\u0081,\u0096\u0094\u0084\b\u0080\u001bK\u0002®ÄÕD\u0005C\u0089\u0006\u0081\u0002\u0006´Ä_Q.z\n©\u0088·`¼¶¨Õjû\u0005é\u0097êã\u008e\u0005\u0088<\u0093ö8\u001fí\u0013\u0013å#\u001f\b»Q\u0001\u008b\u00862\u0083³\u0093\u0005_Âûr¨¬\\FÃ\u009b(¿Ù¨\u00069º£~ë\u001c\u001b¿RYÍj\u001a!\u001b~\u00144\f¬öuñUD_w¦ðÑ¦+%\u008c\t\u0001\u009d\u009dhg\u0011©b2\u0007\u008e¾\u0010\u0086\u0017}\r\f q¶FY\u007fbH®\u001c\u008er\"xÁÇöãq\b\u009amD«\u0017!¹#ã¿Û_òv6H¼ß\u0082V¯\u0002JÂ»§f\u000b\u0010!\u008b1\u009cO\u0094-\u0018 f\u0003\u008fÁÆ\r\u001fÙ:\u0094Ò.W8)\u0000\u000fÇe\u0004\u0017Xhm\t§^\u001dÏâ¢&±]\u0007?_\u0095ñö\u0093+\u0005Q\u0012\u008c3Û\u0004NÅ²\u001d\u0007»\bég\u0013\u0095\u0097\u0004\u0005¬6\u0006\u000b\u0094ù4NÌ\f·\u000eª\b~\u0007ÿLEï\u0086\u0084%\tÓ¿ø\u009cQ8\u009aGT\r¿Ö~Ï\"\u008fRÕñ:\u0016ù\u0018\u000eÝ®\u0015wBý°2\u001d1hÉ\u0018\u0010\bó\u007flã&\u0000\u0019b\téåb\u0019AÑ»zz%ðÍ°>Wd\u0086Ô\u008aíª3\u007f\u0011\u000f\r\u001aÛ¶\u0084\u009b\u008ev\u0018Ê±\u0002\u0012¤k\u00ad\u0082ý½Æd>\nñ²UdÄ\u0010p\u009c!h#G<l\u0013F»U\u001f~Ê\u0014f\u009b\u0006\u008f¨ß\u0098{ðòvØ¯Ö\u0095\u0005¥mÛ¨\u0017ïÐ\b\t£À\u009d\u001còØ$þ\u001d\t+jü\u0096KÎ,\u0099\u0082\bÕ~¨Ã¾\u0004\nâ\u0007jþm}\u000b¾7\u0006R3ÎOF:\f¡°¢~Ûx2¨Û\u0000°ñ\u0005±\u009bÐM¸ !DÀ¬\u0099ýÓLqtÇ·¥¶´|\u00adøú\u0013Âj\u0092E\u0015ãÐpªa¤\u0001\bä0\u0005\u001f\u009btr&(\u0090\u0010û\u0006>ÚøÊhÿ|µ5\u008a§\\¥\u0088\u0096\u009eã\u0000è\u0099¸ªÕ×´Õm¿U\u0085_\u000b4øE\u0096\u0006-õÜ\u0096%\b\u001bë\b\u0099% Õ¨q\u008aÝ\u0092\u0013Iøý~Ð\u001fè\u008fêÞëE\u0089Óù\u0004têWò \u007fê7\u0093åËÍ_JoTÑ\u0092\u0088\u0099b\u008c®³Ï\u0002\n(ó\u0096µú6¶¶IA\u0005\u0087uzº\u0003\nm=/Ö¯`Ê\u000f& \b\u007f\u0006\u0090¡Õ°ºÊ\u0006\u009e\u0092³âL+\u0004×\u0080l\u0083\u000425Ï³\u0005yàÉ\"\u009b\u000fûÚ;ë]\nßY\u009d\u001d¿\b\u008bÜ\u0013\u0003á-\n\u0005\u000e±S&0\u001e\u0091\bÖ%LØ\u0087=\u008a0\u009aIE\u008d¯\nbzsíí×ý»xC\u009c\u009b²A\rAg¡ùÙH8\u001a\u0007\u0018LDv\u001bJóçù½\u009cÛË!\u000eßOÑ\u009eÚü åáCqv+vd?w\u0018Ý\u0091_\u0016}¾¡ñU§\u000fm#/jÊ¶\\$á&\u0080Ã\u0012\u0017õ\u009dZ\u0097ÚÏ®ó%EÒ\u0091BsêéÄÙ\u0016±ý\u0015Ï\u0004{LÁï\"\u0096wI\f\u000b\u009b\u0015\u0094ÃµØ\u001e\fF\u008e\u0001/|¿ûØ\u0007Öé\u0017<;\u0016lÅÜÚ¸É\nÝý\u0001§ûJ²ë£Ð\u0007É[oq©\u0083À\tc9ªg¨o\tÏ8\u001a;\u00adu¹\u0005K}\u000b\b=Ì\bNY\u0014þåd\u0011øFb¿Ð\u0096+\b'\u0010¤c(ù}É\n\u0093FìÐF¤z6*k\f\u009a4õ÷ô;¢õRÙ ý\u0005A\r¦<\u0010\bó\u001alO&\u0095\u0019Ð\u001d8Q\u0016¼\u0011-\u009d¢\bÃ\u0006TÖu\u00121Àìï\u0016¬íZ%©\tI\u0011J\t\u0090^Mn¤?\u0007§í\rÕsGÁ\u0002¤ÝMx®%\u0012 ";
      int var10 = "Ô\rC\u000e\u008fcÛOÁ\u00899\u00056¹L#Å#ò»>\u0016EW&H\u007f\u0097\u0099\u0092+E\u009eÇ\"\u008eÖµ\\Ä4Ó&<\u0089\u0010%\u0087\u0018a@L&\u0006Oxm&2\u0017\u0005\u0095i89K\u0004ù\u0019©°%M\u0011ß\u0003¬Ú?G®^\u0018\u0081\u0098N\b\u0082H\u008cH.6C¯\"DsÍï\u009f½j\u0012\u0086ÌC]e\u0005\u008dÄÌb}%»ÝÙ<z$#Ü>ì<\u0013\u00ad\u0015U\u008dQËß\u0086¶ÎÓ\u0010~°\u00942vo÷\u0002¶\u00ad¿f\u0003\"¨u\u000e\u0004r\u008eÝæ»\u0087Û·\u0084\u00032\u0099Ø*7Áfè½îU2Ût¦[¿\u0084Õ<\u0007¯84V\u0093g\u009d\u001b\u0005i¦\u00ad\u0091£éz\u0012´Gc\u009d%½:-µI®e$\u0094&_\u001b5\u0007nÕí\u0018\u001b\u00125*·\n>\u0097ÒCµv\u0006?ÅuÊoþù\u0094cò\u0019\u0017-|'a\u0013§3Û¦ä\u0096Ôeñ\u001a\u008e/\u0087e½*#ìäHê\u009b0àF\u0011\u00998\f¥\u0002ÞSÈ\u0090'FVÈÍi\u0088\u000f¦Þ=\u0098#·D#á\nÅà÷.\u0090&úÊp¢\u0005\u0000Ræt~\u0007\rt\u0081,\u0096\u0094\u0084\b\u0080\u001bK\u0002®ÄÕD\u0005C\u0089\u0006\u0081\u0002\u0006´Ä_Q.z\n©\u0088·`¼¶¨Õjû\u0005é\u0097êã\u008e\u0005\u0088<\u0093ö8\u001fí\u0013\u0013å#\u001f\b»Q\u0001\u008b\u00862\u0083³\u0093\u0005_Âûr¨¬\\FÃ\u009b(¿Ù¨\u00069º£~ë\u001c\u001b¿RYÍj\u001a!\u001b~\u00144\f¬öuñUD_w¦ðÑ¦+%\u008c\t\u0001\u009d\u009dhg\u0011©b2\u0007\u008e¾\u0010\u0086\u0017}\r\f q¶FY\u007fbH®\u001c\u008er\"xÁÇöãq\b\u009amD«\u0017!¹#ã¿Û_òv6H¼ß\u0082V¯\u0002JÂ»§f\u000b\u0010!\u008b1\u009cO\u0094-\u0018 f\u0003\u008fÁÆ\r\u001fÙ:\u0094Ò.W8)\u0000\u000fÇe\u0004\u0017Xhm\t§^\u001dÏâ¢&±]\u0007?_\u0095ñö\u0093+\u0005Q\u0012\u008c3Û\u0004NÅ²\u001d\u0007»\bég\u0013\u0095\u0097\u0004\u0005¬6\u0006\u000b\u0094ù4NÌ\f·\u000eª\b~\u0007ÿLEï\u0086\u0084%\tÓ¿ø\u009cQ8\u009aGT\r¿Ö~Ï\"\u008fRÕñ:\u0016ù\u0018\u000eÝ®\u0015wBý°2\u001d1hÉ\u0018\u0010\bó\u007flã&\u0000\u0019b\téåb\u0019AÑ»zz%ðÍ°>Wd\u0086Ô\u008aíª3\u007f\u0011\u000f\r\u001aÛ¶\u0084\u009b\u008ev\u0018Ê±\u0002\u0012¤k\u00ad\u0082ý½Æd>\nñ²UdÄ\u0010p\u009c!h#G<l\u0013F»U\u001f~Ê\u0014f\u009b\u0006\u008f¨ß\u0098{ðòvØ¯Ö\u0095\u0005¥mÛ¨\u0017ïÐ\b\t£À\u009d\u001còØ$þ\u001d\t+jü\u0096KÎ,\u0099\u0082\bÕ~¨Ã¾\u0004\nâ\u0007jþm}\u000b¾7\u0006R3ÎOF:\f¡°¢~Ûx2¨Û\u0000°ñ\u0005±\u009bÐM¸ !DÀ¬\u0099ýÓLqtÇ·¥¶´|\u00adøú\u0013Âj\u0092E\u0015ãÐpªa¤\u0001\bä0\u0005\u001f\u009btr&(\u0090\u0010û\u0006>ÚøÊhÿ|µ5\u008a§\\¥\u0088\u0096\u009eã\u0000è\u0099¸ªÕ×´Õm¿U\u0085_\u000b4øE\u0096\u0006-õÜ\u0096%\b\u001bë\b\u0099% Õ¨q\u008aÝ\u0092\u0013Iøý~Ð\u001fè\u008fêÞëE\u0089Óù\u0004têWò \u007fê7\u0093åËÍ_JoTÑ\u0092\u0088\u0099b\u008c®³Ï\u0002\n(ó\u0096µú6¶¶IA\u0005\u0087uzº\u0003\nm=/Ö¯`Ê\u000f& \b\u007f\u0006\u0090¡Õ°ºÊ\u0006\u009e\u0092³âL+\u0004×\u0080l\u0083\u000425Ï³\u0005yàÉ\"\u009b\u000fûÚ;ë]\nßY\u009d\u001d¿\b\u008bÜ\u0013\u0003á-\n\u0005\u000e±S&0\u001e\u0091\bÖ%LØ\u0087=\u008a0\u009aIE\u008d¯\nbzsíí×ý»xC\u009c\u009b²A\rAg¡ùÙH8\u001a\u0007\u0018LDv\u001bJóçù½\u009cÛË!\u000eßOÑ\u009eÚü åáCqv+vd?w\u0018Ý\u0091_\u0016}¾¡ñU§\u000fm#/jÊ¶\\$á&\u0080Ã\u0012\u0017õ\u009dZ\u0097ÚÏ®ó%EÒ\u0091BsêéÄÙ\u0016±ý\u0015Ï\u0004{LÁï\"\u0096wI\f\u000b\u009b\u0015\u0094ÃµØ\u001e\fF\u008e\u0001/|¿ûØ\u0007Öé\u0017<;\u0016lÅÜÚ¸É\nÝý\u0001§ûJ²ë£Ð\u0007É[oq©\u0083À\tc9ªg¨o\tÏ8\u001a;\u00adu¹\u0005K}\u000b\b=Ì\bNY\u0014þåd\u0011øFb¿Ð\u0096+\b'\u0010¤c(ù}É\n\u0093FìÐF¤z6*k\f\u009a4õ÷ô;¢õRÙ ý\u0005A\r¦<\u0010\bó\u001alO&\u0095\u0019Ð\u001d8Q\u0016¼\u0011-\u009d¢\bÃ\u0006TÖu\u00121Àìï\u0016¬íZ%©\tI\u0011J\t\u0090^Mn¤?\u0007§í\rÕsGÁ\u0002¤ÝMx®%\u0012 "
         .length();
      char var7 = 11;
      int var22 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var22, var22 + var7);
         byte var35 = -1;

         while (true) {
            char[] var59;
            label65: {
               char[] var37 = var10000.toCharArray();
               int var10003 = var37.length;
               int var12 = 0;
               var59 = var37;
               int var40 = var10003;
               char[] var79;
               int var10004;
               if (var10003 <= 1) {
                  var79 = var37;
                  var10004 = var12;
               } else {
                  var59 = var37;
                  var40 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var79 = var37;
                  var10004 = var12;
               }

               while (true) {
                  var79[var10004] = (char)(var79[var10004] ^ switch (var12 % 7) {
                     case 0 -> 69;
                     case 1 -> 102;
                     case 2 -> 122;
                     case 3 -> 74;
                     case 4 -> 38;
                     case 5 -> 112;
                     default -> 18;
                  });
                  var12++;
                  if (var40 == 0) {
                     var10004 = var40;
                     var79 = var59;
                  } else {
                     if (var40 <= var12) {
                        break;
                     }

                     var79 = var59;
                     var10004 = var12;
                  }
               }
            }

            String var86 = new String(var59).intern();
            switch (var35) {
               case 0:
                  var11[var9++] = var86;
                  if ((var22 += var7) >= var10) {
                     d = var11;
                     e = new String[96];
                     int var24 = 1280506978;
                     int var44 = -1280491668;
                     int var65 = (int)var13;
                     c = "Off hand";
                     int var25 = 1280506902;
                     int var45 = 1280502641;
                     int var66 = (int)var13;
                     J = "Slash";
                     int var26 = 1280506896;
                     int var46 = -1280506068;
                     int var67 = (int)var13;
                     y = "Punch";
                     int var27 = 1280506973;
                     int var47 = 1280504618;
                     int var68 = (int)var13;
                     j = "Instant";
                     int var28 = 1280506964;
                     int var48 = -1280505469;
                     int var69 = (int)var13;
                     Y = "Smooth";
                     int var29 = 1280506898;
                     int var49 = -1280506773;
                     int var70 = (int)var13;
                     v = "Chop";
                     int var30 = 1280506891;
                     int var50 = -1280485703;
                     int var71 = (int)var13;
                     x = "Main hand";
                     int var31 = 1280506964;
                     int var51 = -1280505469;
                     int var72 = (int)var13;
                     b = "Smooth";
                     int var32 = 1280506971;
                     int var52 = 1280501148;
                     int var73 = (int)var13;
                     g = "Vanilla";
                     int var33 = 1280506971;
                     int var53 = 1280501148;
                     int var74 = (int)var13;
                     h = "Vanilla";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "TÂ×þz\u0084¹\u0084qGåãæ\u009féÝ";
                     int var3 = "TÂ×þz\u0084¹\u0084qGåãæ\u009féÝ".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var54 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var54, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var34 = var4;
                        int var55 = var1++;
                        long var75 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var87 = -1;

                        while (true) {
                           long var90 = var75 ^ var13;
                           switch (var87) {
                              case 0:
                                 var34[var55] = var90;
                                 if (var0 >= var3) {
                                    f = var4;
                                    o = new Integer[4];
                                    i = var3x -> {
                                       int var2x = 0;
                                       int var1x = 0;
                                       long var5x = (long)var17 << 32 | (long)var1x << 48 >>> 32 | (long)var2x << 48 >>> 48;
                                       return Math.abs(var3x) < 0.005
                                          ? "0"
                                          : String.format(Locale.ROOT, a(-918538560 + -((char)-17894), 918538560 + (char)-1921, (int)var5x), var3x)
                                             .replace((char)a(14881, 4601474952722987359L ^ var5x), (char)a(18502, 5993829757499886393L ^ var5x));
                                    };
                                    V = var2x -> {
                                       String var10000x;
                                       if (Math.abs(var2x) < 0.5) {
                                          var10000x = "0";
                                       } else {
                                          int var10001x = -1649253810 - -25376;
                                          int var10003x = (int)var15;
                                          var10000x = String.format(Locale.ROOT, "%+d", Math.round(var2x));
                                          short var5x = 828;
                                          long var6 = 8477030498443213230L ^ var15;
                                          short var7x = 13091;
                                          long var8x = 3708254235395852720L ^ var15;
                                          var10000x = var10000x.replace('-', '−');
                                       }

                                       return var10000x + "°";
                                    };
                                    break label70;
                                 }
                                 break;
                              default:
                                 var34[var55] = var90;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0001ÃY\u0095¤{\u0092»Â¸Ã¯è<\u0000\u009a";
                                 var3 = "\u0001ÃY\u0095¤{\u0092»Â¸Ã¯è<\u0000\u009a".length();
                                 var0 = 0;
                           }

                           int var56 = var0;
                           var0 += 8;
                           var5 = var2.substring(var56, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var34 = var4;
                           var55 = var1++;
                           var75 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var87 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var22);
                  break;
               default:
                  var11[var9++] = var86;
                  if ((var22 += var7) < var10) {
                     var7 = var8.charAt(var22);
                     continue label70;
                  }

                  var8 = "ÄMÇ\fõs-.¨\u001a\n½¥\u0093=\u0000RéÝ¢,Uf¶Ë\u0092¾v¡½Ë\u007fØp3F";
                  var10 = "ÄMÇ\fõs-.¨\u001a\n½¥\u0093=\u0000RéÝ¢,Uf¶Ë\u0092¾v¡½Ë\u007fØp3F".length();
                  var7 = '\t';
                  var22 = -1;
            }

            var10000 = var8.substring(++var22, var22 + var7);
            var35 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 3083) & 65535;
      if (e[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 158;
            case 1 -> 90;
            case 2 -> 214;
            case 3 -> 181;
            case 4 -> 153;
            case 5 -> 202;
            case 6 -> 239;
            case 7 -> 52;
            case 8 -> 59;
            case 9 -> 197;
            case 10 -> 134;
            case 11 -> 198;
            case 12 -> 28;
            case 13 -> 85;
            case 14 -> 189;
            case 15 -> 44;
            case 16 -> 207;
            case 17 -> 11;
            case 18 -> 16;
            case 19 -> 100;
            case 20 -> 116;
            case 21 -> 174;
            case 22 -> 26;
            case 23 -> 188;
            case 24 -> 96;
            case 25 -> 195;
            case 26 -> 88;
            case 27 -> 33;
            case 28 -> 53;
            case 29 -> 144;
            case 30 -> 64;
            case 31 -> 212;
            case 32 -> 55;
            case 33 -> 109;
            case 34 -> 25;
            case 35 -> 241;
            case 36 -> 0;
            case 37 -> 124;
            case 38 -> 89;
            case 39 -> 215;
            case 40 -> 10;
            case 41 -> 56;
            case 42 -> 101;
            case 43 -> 67;
            case 44 -> 114;
            case 45 -> 231;
            case 46 -> 170;
            case 47 -> 157;
            case 48 -> 136;
            case 49 -> 118;
            case 50 -> 131;
            case 51 -> 251;
            case 52 -> 50;
            case 53 -> 69;
            case 54 -> 72;
            case 55 -> 219;
            case 56 -> 192;
            case 57 -> 41;
            case 58 -> 139;
            case 59 -> 179;
            case 60 -> 4;
            case 61 -> 183;
            case 62 -> 160;
            case 63 -> 149;
            case 64 -> 19;
            case 65 -> 129;
            case 66 -> 168;
            case 67 -> 12;
            case 68 -> 185;
            case 69 -> 8;
            case 70 -> 164;
            case 71 -> 6;
            case 72 -> 123;
            case 73 -> 232;
            case 74 -> 79;
            case 75 -> 13;
            case 76 -> 155;
            case 77 -> 243;
            case 78 -> 196;
            case 79 -> 142;
            case 80 -> 186;
            case 81 -> 237;
            case 82 -> 92;
            case 83 -> 106;
            case 84 -> 227;
            case 85 -> 151;
            case 86 -> 115;
            case 87 -> 138;
            case 88 -> 80;
            case 89 -> 48;
            case 90 -> 200;
            case 91 -> 216;
            case 92 -> 222;
            case 93 -> 2;
            case 94 -> 74;
            case 95 -> 32;
            case 96 -> 247;
            case 97 -> 68;
            case 98 -> 171;
            case 99 -> 178;
            case 100 -> 63;
            case 101 -> 184;
            case 102 -> 150;
            case 103 -> 245;
            case 104 -> 145;
            case 105 -> 107;
            case 106 -> 61;
            case 107 -> 110;
            case 108 -> 154;
            case 109 -> 1;
            case 110 -> 213;
            case 111 -> 103;
            case 112 -> 24;
            case 113 -> 255;
            case 114 -> 141;
            case 115 -> 127;
            case 116 -> 190;
            case 117 -> 148;
            case 118 -> 210;
            case 119 -> 254;
            case 120 -> 194;
            case 121 -> 221;
            case 122 -> 66;
            case 123 -> 176;
            case 124 -> 98;
            case 125 -> 132;
            case 126 -> 117;
            case 127 -> 135;
            case 128 -> 120;
            case 129 -> 226;
            case 130 -> 75;
            case 131 -> 37;
            case 132 -> 240;
            case 133 -> 126;
            case 134 -> 175;
            case 135 -> 46;
            case 136 -> 51;
            case 137 -> 39;
            case 138 -> 193;
            case 139 -> 177;
            case 140 -> 113;
            case 141 -> 3;
            case 142 -> 205;
            case 143 -> 34;
            case 144 -> 81;
            case 145 -> 147;
            case 146 -> 102;
            case 147 -> 199;
            case 148 -> 21;
            case 149 -> 121;
            case 150 -> 163;
            case 151 -> 82;
            case 152 -> 224;
            case 153 -> 223;
            case 154 -> 58;
            case 155 -> 146;
            case 156 -> 57;
            case 157 -> 18;
            case 158 -> 220;
            case 159 -> 236;
            case 160 -> 17;
            case 161 -> 173;
            case 162 -> 225;
            case 163 -> 172;
            case 164 -> 246;
            case 165 -> 87;
            case 166 -> 217;
            case 167 -> 169;
            case 168 -> 7;
            case 169 -> 206;
            case 170 -> 45;
            case 171 -> 140;
            case 172 -> 253;
            case 173 -> 108;
            case 174 -> 119;
            case 175 -> 191;
            case 176 -> 27;
            case 177 -> 20;
            case 178 -> 159;
            case 179 -> 234;
            case 180 -> 105;
            case 181 -> 242;
            case 182 -> 137;
            case 183 -> 248;
            case 184 -> 65;
            case 185 -> 97;
            case 186 -> 62;
            case 187 -> 187;
            case 188 -> 250;
            case 189 -> 203;
            case 190 -> 15;
            case 191 -> 209;
            case 192 -> 229;
            case 193 -> 84;
            case 194 -> 156;
            case 195 -> 76;
            case 196 -> 162;
            case 197 -> 95;
            case 198 -> 152;
            case 199 -> 252;
            case 200 -> 40;
            case 201 -> 99;
            case 202 -> 35;
            case 203 -> 93;
            case 204 -> 128;
            case 205 -> 166;
            case 206 -> 133;
            case 207 -> 228;
            case 208 -> 73;
            case 209 -> 60;
            case 210 -> 38;
            case 211 -> 14;
            case 212 -> 47;
            case 213 -> 77;
            case 214 -> 235;
            case 215 -> 30;
            case 216 -> 167;
            case 217 -> 104;
            case 218 -> 182;
            case 219 -> 208;
            case 220 -> 91;
            case 221 -> 43;
            case 222 -> 238;
            case 223 -> 83;
            case 224 -> 125;
            case 225 -> 161;
            case 226 -> 230;
            case 227 -> 86;
            case 228 -> 233;
            case 229 -> 111;
            case 230 -> 71;
            case 231 -> 201;
            case 232 -> 42;
            case 233 -> 9;
            case 234 -> 211;
            case 235 -> 5;
            case 236 -> 23;
            case 237 -> 244;
            case 238 -> 54;
            case 239 -> 36;
            case 240 -> 180;
            case 241 -> 122;
            case 242 -> 218;
            case 243 -> 29;
            case 244 -> 22;
            case 245 -> 31;
            case 246 -> 78;
            case 247 -> 49;
            case 248 -> 204;
            case 249 -> 130;
            case 250 -> 249;
            case 251 -> 143;
            case 252 -> 165;
            case 253 -> 70;
            case 254 -> 112;
            default -> 94;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29652;
      if (o[var3] == null) {
         o[var3] = (int)(f[var3] ^ var1);
      }

      return o[var3];
   }

   public static final class HandPlacement {
      public final dev.purxiy.core.setting.NumberSetting V;
      public final dev.purxiy.core.setting.NumberSetting t;
      public final dev.purxiy.core.setting.NumberSetting i;
      public final dev.purxiy.core.setting.NumberSetting r;
      public final dev.purxiy.core.setting.NumberSetting I;
      public final dev.purxiy.core.setting.NumberSetting Y;
      public final dev.purxiy.core.setting.NumberSetting f;
      private static final String[] a;
      private static final String[] b;

      HandPlacement(HandMovementModule var1, String var2) {
         super();

         long var3 = 78717957625357L;

         int var10003 = 203027430 - (char)-15247;
         int var10004 = -203027430 - -((char)-25629);
         String var10002 = var2 + "_x";
         var10003 = 203027430 - (char)-15234;
         var10004 = 203027430 - (char)-26168;
         var10004 = 203027430 - (char)-15238;
         this.V = var1.number(var10002, "Sideways", "Towards the middle, or out", 0.0, -0.6, 0.6, 0.01, HandMovementModule.i);
         var10003 = 203027430 - (char)-15248;
         var10004 = 203027430 - (char)-3229;
         var10002 = var2 + "_y";
         var10003 = 203027430 - (char)-15227;
         var10004 = 203027430 - (char)-28400;
         var10004 = 203027430 - (char)-15249;
         this.t = var1.number(var10002, "Height", "Up, or down out of the way", 0.0, -0.6, 0.6, 0.01, HandMovementModule.i);
         var10003 = 203027430 - (char)-15236;
         var10004 = 203027430 - (char)-7015;
         var10002 = var2 + "_z";
         var10003 = 203027430 - (char)-15242;
         var10004 = -203027430 - -((char)-25687);
         var10004 = 203027430 - (char)-15240;
         this.i = var1.number(var10002, "Depth", "Closer, or further away", 0.0, -0.6, 0.6, 0.01, HandMovementModule.i);
         var10003 = 203027430 - (char)-15246;
         var10004 = -203027430 - -((char)-15985);
         var10002 = var2 + "_pitch";
         var10003 = 203027430 - (char)-15226;
         var10004 = 203027430 - (char)-17780;
         var10004 = 203027430 - (char)-15239;
         this.r = var1.number(var10002, "Tilt", "Tipped forwards or back", 0.0, -90.0, 90.0, 1.0, HandMovementModule.V);
         var10003 = 203027430 - (char)-15228;
         var10004 = 203027430 - (char)-13760;
         var10002 = var2 + "_yaw";
         var10003 = 203027430 - (char)-15237;
         var10004 = 203027430 - (char)-24011;
         var10004 = 203027430 - (char)-15233;
         this.I = var1.number(var10002, "Turn", "Turned in or out", 0.0, -90.0, 90.0, 1.0, HandMovementModule.V);
         var10003 = 203027430 - (char)-15235;
         var10004 = 203027430 - (char)-3107;
         var10002 = var2 + "_roll";
         var10003 = 203027430 - (char)-15231;
         var10004 = -203027430 - -((char)-26677);
         var10004 = 203027430 - (char)-15229;
         this.Y = var1.number(var10002, "Roll", "Rolled around your view", 0.0, -90.0, 90.0, 1.0, HandMovementModule.V);
         var10003 = 203027430 - (char)-15230;
         var10004 = -203027430 - -((char)-17658);
         var10002 = var2 + "_size";
         var10003 = 203027430 - (char)-15232;
         var10004 = 203027430 - (char)-29923;
         var10004 = 203027430 - (char)-15241;
         this.f = var1.number(var10002, "Size", "Smaller or larger", 1.0, 0.4, 1.6, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      }

      void visibleWhen(BooleanSupplier var1) {
         for (dev.purxiy.core.setting.NumberSetting var5 : this.all()) {
            var5.visibleWhen(var1);
         }
      }

      public dev.purxiy.core.setting.NumberSetting[] all() {
         return new dev.purxiy.core.setting.NumberSetting[]{this.V, this.t, this.i, this.r, this.I, this.Y, this.f};
      }

      public boolean matches(double[] var1) {
         dev.purxiy.core.setting.NumberSetting[] var2 = this.all();

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (Math.abs(var2[var3].get() - var1[var3]) > 1.0E-4) {
               return false;
            }
         }

         return true;
      }

      public void set(double[] var1) {
         dev.purxiy.core.setting.NumberSetting[] var2 = this.all();

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3].set(Double.valueOf(var1[var3]));
         }
      }

      public void reset() {
         for (dev.purxiy.core.setting.NumberSetting var4 : this.all()) {
            var4.reset();
         }
      }

      public boolean isDefault() {
         boolean var4 = false;
         for (dev.purxiy.core.setting.NumberSetting _f_var4 : this.all()) {
            if (!_f_var4.isDefault()) {
               return false;
            }
         }

         return true;
      }
      static {
         _vf_static: {
         String[] var5 = new String[21];
         int var3 = 0;
         String var2 = "f\b{ÀÜ\u0004\u008da¯d\u0004s\u0011G¥\u00108ØÁ\bó?T\u0083¥~Þ\u000b\u0080ñ¤\u00ad\u0004©\u001aíÕ\u0006s\u0013,j;K\u0004|¨0\u0092\u0017ÃAf`Úpqb\u001d\u0004LþÏ\u009f\u008dÝøív\u000e@ù^\u001a©Sö/§5x\u008b\u0003WY=v)\u008f`\u001f'¼ô\u0092-\u0095\u009cE÷\u0017Ïv=\\.hïfÓ~)\u00007êLð\u0091î\u0002zÆç\u009b\u0017\u009bP]>ÞQýÓ\u001cF\u0087\u0000X\u001bARÝûÀÛ\u0088²\u0094\u0011u\u0081\u009c: :TK¼U\u0093hÎ]\u0016\u0097Q\bæ}ë(pT-Q\u0005~#~\u0092³\u0002wÝ\u0004Êö\u009fÍ\u0006®>bkù\u0006\u0002rì\u0002\u00808";
         int var4 = "f\b{ÀÜ\u0004\u008da¯d\u0004s\u0011G¥\u00108ØÁ\bó?T\u0083¥~Þ\u000b\u0080ñ¤\u00ad\u0004©\u001aíÕ\u0006s\u0013,j;K\u0004|¨0\u0092\u0017ÃAf`Úpqb\u001d\u0004LþÏ\u009f\u008dÝøív\u000e@ù^\u001a©Sö/§5x\u008b\u0003WY=v)\u008f`\u001f'¼ô\u0092-\u0095\u009cE÷\u0017Ïv=\\.hïfÓ~)\u00007êLð\u0091î\u0002zÆç\u009b\u0017\u009bP]>ÞQýÓ\u001cF\u0087\u0000X\u001bARÝûÀÛ\u0088²\u0094\u0011u\u0081\u009c: :TK¼U\u0093hÎ]\u0016\u0097Q\bæ}ë(pT-Q\u0005~#~\u0092³\u0002wÝ\u0004Êö\u009fÍ\u0006®>bkù\u0006\u0002rì\u0002\u00808"
            .length();
         char var1 = 5;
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
                        case 0 -> 98;
                        case 1 -> 68;
                        case 2 -> 38;
                        case 3 -> 46;
                        case 4 -> 86;
                        case 5 -> 60;
                        default -> 9;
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
                        b = new String[21];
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

                     var2 = "\u008b6È>MhÈ°7ã¬W x\u0007\u0091\u001fÖÓýõÅ\u009el0ÿ\u0005»a¡7°";
                     var4 = "\u008b6È>MhÈ°7ã¬W x\u0007\u0091\u001fÖÓýõÅ\u009el0ÿ\u0005»a¡7°".length();
                     var1 = 26;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -1687) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 144;
               case 1 -> 9;
               case 2 -> 10;
               case 3 -> 82;
               case 4 -> 210;
               case 5 -> 77;
               case 6 -> 175;
               case 7 -> 61;
               case 8 -> 117;
               case 9 -> 172;
               case 10 -> 171;
               case 11 -> 162;
               case 12 -> 154;
               case 13 -> 183;
               case 14 -> 208;
               case 15 -> 47;
               case 16 -> 161;
               case 17 -> 130;
               case 18 -> 105;
               case 19 -> 80;
               case 20 -> 73;
               case 21 -> 246;
               case 22 -> 118;
               case 23 -> 249;
               case 24 -> 217;
               case 25 -> 15;
               case 26 -> 24;
               case 27 -> 85;
               case 28 -> 193;
               case 29 -> 111;
               case 30 -> 106;
               case 31 -> 114;
               case 32 -> 3;
               case 33 -> 27;
               case 34 -> 168;
               case 35 -> 137;
               case 36 -> 92;
               case 37 -> 207;
               case 38 -> 160;
               case 39 -> 229;
               case 40 -> 255;
               case 41 -> 39;
               case 42 -> 22;
               case 43 -> 64;
               case 44 -> 188;
               case 45 -> 108;
               case 46 -> 234;
               case 47 -> 198;
               case 48 -> 226;
               case 49 -> 135;
               case 50 -> 21;
               case 51 -> 31;
               case 52 -> 228;
               case 53 -> 91;
               case 54 -> 163;
               case 55 -> 164;
               case 56 -> 133;
               case 57 -> 205;
               case 58 -> 104;
               case 59 -> 131;
               case 60 -> 200;
               case 61 -> 7;
               case 62 -> 6;
               case 63 -> 139;
               case 64 -> 134;
               case 65 -> 35;
               case 66 -> 170;
               case 67 -> 251;
               case 68 -> 187;
               case 69 -> 125;
               case 70 -> 174;
               case 71 -> 238;
               case 72 -> 146;
               case 73 -> 18;
               case 74 -> 247;
               case 75 -> 147;
               case 76 -> 84;
               case 77 -> 142;
               case 78 -> 71;
               case 79 -> 156;
               case 80 -> 11;
               case 81 -> 74;
               case 82 -> 93;
               case 83 -> 78;
               case 84 -> 233;
               case 85 -> 237;
               case 86 -> 100;
               case 87 -> 254;
               case 88 -> 102;
               case 89 -> 148;
               case 90 -> 99;
               case 91 -> 240;
               case 92 -> 176;
               case 93 -> 253;
               case 94 -> 173;
               case 95 -> 120;
               case 96 -> 46;
               case 97 -> 177;
               case 98 -> 97;
               case 99 -> 222;
               case 100 -> 223;
               case 101 -> 28;
               case 102 -> 136;
               case 103 -> 215;
               case 104 -> 230;
               case 105 -> 30;
               case 106 -> 25;
               case 107 -> 167;
               case 108 -> 69;
               case 109 -> 66;
               case 110 -> 44;
               case 111 -> 96;
               case 112 -> 19;
               case 113 -> 165;
               case 114 -> 88;
               case 115 -> 48;
               case 116 -> 70;
               case 117 -> 95;
               case 118 -> 57;
               case 119 -> 206;
               case 120 -> 68;
               case 121 -> 214;
               case 122 -> 211;
               case 123 -> 141;
               case 124 -> 0;
               case 125 -> 38;
               case 126 -> 55;
               case 127 -> 75;
               case 128 -> 129;
               case 129 -> 191;
               case 130 -> 36;
               case 131 -> 178;
               case 132 -> 60;
               case 133 -> 12;
               case 134 -> 235;
               case 135 -> 13;
               case 136 -> 2;
               case 137 -> 89;
               case 138 -> 179;
               case 139 -> 8;
               case 140 -> 107;
               case 141 -> 94;
               case 142 -> 101;
               case 143 -> 121;
               case 144 -> 41;
               case 145 -> 113;
               case 146 -> 218;
               case 147 -> 140;
               case 148 -> 138;
               case 149 -> 197;
               case 150 -> 1;
               case 151 -> 153;
               case 152 -> 245;
               case 153 -> 4;
               case 154 -> 196;
               case 155 -> 110;
               case 156 -> 23;
               case 157 -> 159;
               case 158 -> 50;
               case 159 -> 143;
               case 160 -> 158;
               case 161 -> 225;
               case 162 -> 81;
               case 163 -> 181;
               case 164 -> 203;
               case 165 -> 216;
               case 166 -> 244;
               case 167 -> 231;
               case 168 -> 192;
               case 169 -> 51;
               case 170 -> 112;
               case 171 -> 128;
               case 172 -> 232;
               case 173 -> 63;
               case 174 -> 109;
               case 175 -> 219;
               case 176 -> 241;
               case 177 -> 98;
               case 178 -> 53;
               case 179 -> 79;
               case 180 -> 150;
               case 181 -> 40;
               case 182 -> 145;
               case 183 -> 204;
               case 184 -> 56;
               case 185 -> 152;
               case 186 -> 227;
               case 187 -> 242;
               case 188 -> 42;
               case 189 -> 90;
               case 190 -> 224;
               case 191 -> 59;
               case 192 -> 201;
               case 193 -> 124;
               case 194 -> 5;
               case 195 -> 169;
               case 196 -> 103;
               case 197 -> 122;
               case 198 -> 67;
               case 199 -> 190;
               case 200 -> 83;
               case 201 -> 87;
               case 202 -> 127;
               case 203 -> 184;
               case 204 -> 17;
               case 205 -> 151;
               case 206 -> 37;
               case 207 -> 243;
               case 208 -> 157;
               case 209 -> 86;
               case 210 -> 186;
               case 211 -> 16;
               case 212 -> 126;
               case 213 -> 76;
               case 214 -> 34;
               case 215 -> 166;
               case 216 -> 202;
               case 217 -> 49;
               case 218 -> 14;
               case 219 -> 119;
               case 220 -> 236;
               case 221 -> 212;
               case 222 -> 132;
               case 223 -> 54;
               case 224 -> 32;
               case 225 -> 72;
               case 226 -> 209;
               case 227 -> 52;
               case 228 -> 65;
               case 229 -> 239;
               case 230 -> 180;
               case 231 -> 123;
               case 232 -> 62;
               case 233 -> 252;
               case 234 -> 194;
               case 235 -> 185;
               case 236 -> 221;
               case 237 -> 155;
               case 238 -> 45;
               case 239 -> 43;
               case 240 -> 33;
               case 241 -> 20;
               case 242 -> 195;
               case 243 -> 199;
               case 244 -> 115;
               case 245 -> 58;
               case 246 -> 26;
               case 247 -> 182;
               case 248 -> 250;
               case 249 -> 116;
               case 250 -> 29;
               case 251 -> 220;
               case 252 -> 149;
               case 253 -> 248;
               case 254 -> 189;
               default -> 213;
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
   }
}
