package dev.purxiy.features.crosshair;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.loader.fabric.bridge.RenderBridge;

public final class CustomCrosshairModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final ModeSetting k;
   public final ModeSetting E;
   public final ModeSetting B;
   public final ModeSetting d;
   public final ModeSetting M;
   public final dev.purxiy.core.setting.NumberSetting b;
   public final dev.purxiy.core.setting.NumberSetting r;
   public final dev.purxiy.core.setting.NumberSetting z;
   public final dev.purxiy.core.setting.NumberSetting Q;
   public final dev.purxiy.core.setting.NumberSetting s;
   public final dev.purxiy.core.setting.NumberSetting N;
   public final dev.purxiy.core.setting.NumberSetting i;
   public final dev.purxiy.core.setting.NumberSetting x;
   public final dev.purxiy.core.setting.NumberSetting n;
   public final dev.purxiy.core.setting.NumberSetting u;
   public final dev.purxiy.core.setting.NumberSetting t;
   public final dev.purxiy.core.setting.NumberSetting v;
   public final BooleanSetting O;
   public final BooleanSetting g;
   public final BooleanSetting T;
   public final BooleanSetting C;
   public final BooleanSetting D;
   public final BooleanSetting a;
   public final ColorSetting A;
   public final ColorSetting S;
   public final ColorSetting U;
   public static int I;
   private static final String[] c;
   private static final String[] e;

   public CustomCrosshairModule() {
      super("custom_crosshair", "Custom Crosshair", "Your aim, in Purxiy colours. Make it yours.", "crosshair");

            int var2 = 0;
      int var1x = 0;
long var1 = 6176111832498L;
      long var3 = var1 ^ 78221654729335L;
      long var10001 = var1 ^ 39409733318462L;
      int var5 = (int)((var1 ^ 39409733318462L) >>> 32);
      int var6 = (int)((var1 ^ 39409733318462L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 112801926760072L;
      int var8 = (int)((var1 ^ 112801926760072L) >>> 48);
      int var9 = (int)((var1 ^ 112801926760072L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var1 ^ 50602886625373L;
      long var15 = var1 ^ 29345146985536L;
      int var21 = 51117300 + 5853;

      String[] var252 = new String[6];
      var252[0] = "Vesper";
      var252[1] = "Cross";
      var252[2] = "Halo";
      var252[3] = "Diamond";
      var252[4] = "Brackets";
      var252[5] = "Dot";
      this.k = this.mode("style", "Style", "Six signatures. One perfect centre.", "Vesper", var252);
      this.b = this.number("size", "Size", "Independent of HUD and GUI scale", 1.0, 0.6, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.r = this.number("thickness", "Thickness", "Bold strokes with a precise centre", 2.4, 1.0, 5.0, 0.2, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      String[] var257 = new String[4];
      var257[0] = "Purxiy";
      var257[1] = "Frost";
      var257[2] = "Rose";
      var257[3] = "Custom";
      this.E = this.mode("palette", "Palette", "Colours from the Purxiy night sky", "Purxiy", var257);
      String[] var260 = new String[3];
      var260[0] = "Off";
      var260[1] = "Breathe";
      var260[2] = "Orbit";
      this.B = this.mode("animation", "Idle animation", "The centre always stays still", "Breathe", var260);
      this.O = this.bool("advanced", "Advanced settings", "Shape, light, reactions and sound", false);
      int var22 = 51117300 + 5807;
      this.section("Shape & light");
      this.z = this.number("gap", "Centre gap", "Clear space around your aim", 3.5, 1.0, 10.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.Q = this.number("length", "Arm length", "Also changes the radius of closed shapes", 4.5, 2.0, 12.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.g = this.bool("dot", "Centre dot", "A fixed, bright aiming point", true);
      this.s = this.number("outline", "Outline", "Dark edge for bright backgrounds", 1.0, 0.0, 3.0, 0.25, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.N = this.number("glow", "Glow", "A soft violet halo around the strokes", 0.25, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.i = this.number("opacity", "Opacity", "Keep the crosshair clearly visible", 1.0, 0.25, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.A = this.color("primary", "Primary colour", "Inner stroke", -1782273, false).followsAccent();
      this.S = this.color("secondary", "Secondary colour", "Outer stroke and orbit", -3243009, false).followsAccent();
      int var23 = 51117300 + 5805;
      this.section("Motion & feedback");
      this.x = this.number("speed", "Animation speed", "Zero freezes the decorative animation", 1.0, 0.0, 3.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.n = this.number("breathing", "Breathing amount", "Gentle movement of the outer strokes", 0.3, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.u = this.number("spread", "Movement spread", "Visual response to walking; not weapon accuracy", 0.0, 0.0, 6.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.t = this.number("kick", "Attack pulse", "Outer strokes open as you swing", 1.5, 0.0, 6.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.T = this.bool("target_tint", "Target highlight", "Tint when aiming at a visible living entity", true);
      this.U = this.color("target_color", "Target colour", "Soft rose when a target is in your sights", -21809, false);
      this.C = this.bool("hit_marker", "Hit confirmation", "A brief sparkle on server-confirmed damage you deal", true);
      String[] var279 = new String[4];
      var279[0] = "Auto";
      var279[1] = "Ring";
      var279[2] = "Bar";
      var279[3] = "Off";
      this.d = this.mode("cooldown", "Attack indicator", "Auto follows Minecraft's crosshair indicator option", "Auto", var279);
      String[] var282 = new String[3];
      var282[0] = "Off";
      var282[1] = "Soft";
      var282[2] = "Chime";
      this.M = this.mode("sound", "Hit sound", "Only for confirmed hits; respects Client > Sound", "Off", var282);
      this.v = this.number("volume", "Hit volume", "Keep combat feedback subtle", 0.45, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      int var24 = 51117300 + 5788;
      this.section("Visibility");
      this.D = this.bool("third_person", "Third person", "Also show the reticle in third person", false);
      this.a = this.bool("hide_using", "Hide while using items", "Fade while eating, blocking or drawing a bow", false);
      boolean var17 = false;

      for (Setting var19 : this.settings()) {
         if (var17) {
            var19.visibleWhen(this.O::enabled);
         }

         if (var19 == this.O) {
            var17 = true;
         }
      }

      this.A.visibleWhen(() -> {
         long var4 = (long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48;
         boolean var6x = false;
         return this.O.enabled() && this.E.is(a(-936626220 + -((char)-27820), 936626220 + 19876, (int)var4));
      });
      this.S.visibleWhen(() -> {
         boolean var3x = false;
         return this.O.enabled() && this.E.is(a(-468182040 - -((char)-12347), -468182040 - -29291, (int)var11));
      });
      this.U.visibleWhen(() -> {
         boolean var3x = false;
         return this.O.enabled() && this.T.enabled();
      });
      this.v.visibleWhen(() -> {
         long var4 = (long)var8 << 48 | (long)var9 << 32 >>> 16 | (long)var10 << 48 >>> 48;
         boolean var6x = false;
         return this.O.enabled() && !this.M.is(a(-1110818250 - -4825, -1110818250 - -10637, (int)var4));
      });
      this.x.visibleWhen(() -> {
         boolean var3x = false;
         return this.O.enabled() && !this.B.is(a(1879281660 + 16331, 1879281660 + 24847, (int)var15));
      });
      this.n.visibleWhen(() -> {
         boolean var3x = false;
         return this.O.enabled() && this.B.is(a(1727895810 + 6275, -1727895810 + -6171, (int)var3));
      });
   }

   public void applyPreset(int var1) {
      long var2 = 108228391221566L;
      boolean var4 = this.O.enabled();
      this.settings().forEach(var0 -> var0.reset());
      this.O.set(Boolean.valueOf(var4));
      if (var1 == 0) {
         this.k.set("Cross");
         this.B.set("Off");
         this.b.set(Double.valueOf(0.85));
         this.N.set(Double.valueOf(0.0));
         this.t.set(Double.valueOf(0.0));
         this.T.set(Boolean.valueOf(false));
      } else if (var1 == 2) {
         int var6 = 489677520 - 23469;
         int var10 = 489677520 - 1538;
         int var14 = (int)var2;
         this.k.set("Halo");
         var6 = 489677520 - 23404;
         var10 = -489677520 - -9959;
         var14 = (int)var2;
         this.B.set("Orbit");
         this.N.set(Double.valueOf(0.55));
         this.u.set(Double.valueOf(2.0));
         this.t.set(Double.valueOf(3.0));
         var6 = 489677520 - 23492;
         var10 = -489677520 - -7092;
         var14 = (int)var2;
         this.M.set("Chime");
      }
   }

   public int primaryColor() {
      String var3 = this.E.get();

      return switch (var3) {
         case "Frost" -> -1967361;
         case "Rose" -> -9747;
         case "Custom" -> this.A.get();
         default -> dev.purxiy.ui.theme.ThemeUniforms.tint(-1782273);
      };
   }

   public int secondaryColor() {
      String var3 = this.E.get();

      return switch (var3) {
         case "Frost" -> -7946241;
         case "Rose" -> -32568;
         case "Custom" -> this.S.get();
         default -> dev.purxiy.ui.theme.ThemeUniforms.tint(-3243009);
      };
   }

   public void playHitSound() {
      if (!this.M.is("Off")) {
         String var3;
         if (this.M.is("Chime")) {
            var3 = "ORBIT_TICK";
         } else {
            int var4 = 198702120 + 31067;
            var3 = "CLICK";
         }

         FabricListener_W.play(var3, this.M.is("Chime") ? 1.45F : 1.15F, this.v.floatValue());
      }
   }

   @Override
   protected void onEnable() {
      CrosshairCameraDetached.reset();
   }

   @Override
   protected void onDisable() {
      CrosshairCameraDetached.reset();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      int var0 = 0;
      long var2 = 140362748344372L;
      int var4 = (int)((var2 ^ 136814696610042L) >>> 48);
      long var5 = (var2 ^ 136814696610042L) << 16 >>> 16;
      var1.own(RenderBridge.acquire(this.id()));
      var1.own(CrosshairCameraDetached.install(this, var1));
      var1.onHud(var3 -> {
         long var4x = (long)var0 << 48 | var5 << 16 >>> 16;
         if (RenderBridge.drawing()) {
            CrosshairCameraDetached.render();
         }
      });
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new CrosshairScreen(this)));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new CrosshairHelper_Y(this);
   }
   static {
      String[] var5 = new String[119];
      int var3 = 0;
      String var2 = "HE\u001a £\u0094´IE©\u0082þ\u008d\u0004á7\u0013\u009aãY\u00ad\u000f\u0005fÿ\u0088Íúë\u0093\u0006²ö\r1éQ\u0013\\ÓÊ\u008afä`sbüÐ\u0017\r\u0003\u001dx\u0015\u0003+\u008f÷3í,¸ojÐäîx\u0087ÏÆ»\u0003\t\u009c\u0089e©\u0018ÿq}yÙñ\u0000R|\u0093K\u0016zÿ`\u000b½*\u008eS\u0012Éô´Û\tãú¶ËN\u001b¯ ¼\u0001DYHTÔ%|ów´<\u0006\"õ3üÂ÷4\u008f\u0095\u0089I\u0006Ï\u0086\u0018ÕAÒ\u0006!\u008frâ\u0006¯\u0007iwÕå\u0013WÈ\tÜ\u009eëÉ&»\u008dð¸\n.\u009aþ\u008bi^r!ÿ\u0094+ò/W©+\f£¼!yX_\u000b\u0093-g\b\u00055 \u0018B]«\u0083¿¼n·V½ù¥}\u009fâªÑ¢#ÀG\u0017)«]$á4ÐFH\u0012:@1\u0090¦æ+Öà¥ð\u0015Z`¬#ødàÛE¯_ì\u007fí½ÍÃ)½W\u000exk\r\\ZG\u008aÑ¢\u0011\\<z&\u0004\u0083\u0012\u001bÑ\u0006s\u0095ï \u0010\u0093\rc¨Î\u0083ºë5ùÐRKäý\u0006\u0098ÌÉÒ\u008f\u0080\u0004%ÛjQ\u0004¡dQ×\u0004`ÚtÄ\u0007\rûhÞ\u0013ÄÔ\u0005\u001bô)mî\u001f~\u009a\u0013QÐ§Þ¹\u0089¬ÚHJk&\u0004-,v#\u0012\u0014\u001bÇü`SÔ\u0003PM\u0004ç\u009eßM\b7à\u0088NÍ#\u00ad\u0095\u0011«DëßÒµs.WO\u0017\u001c+£ñ\u0004\u0016\t,*<ÿ\u0092úº\u0092Ð\r8WQC8RcSß)Á3£\u000e¬{¨\u0082\n\u0086þÑ×\u007f%8T|(RJ^{Ìê^.ýáÅþ5=÷\u0005µ§ÉÈ\u0096\u0099ØÆÕ |VÚ\u0097Ç©»¸gF\u00adÓ!M\n\u0005\u0084ë\u0091\u0096ÉE\u0089Þ£\u0005^\f§»å\u0010\u0097\u0000¤\u0013Ü\u0091²¬=ßT0\u009bñb<\u00039{Q\u0004/â\u0080\u0007\u000346Ô\nñö1C«°9¹i\u001a\fàt¥%®ÜÆÇéLÒÀ\u0006Hî/Â\u008a2\bGâ\u008d¿\u00adùL\u0098\n\u001b3\u0082÷\u0015·kÆÅë\u0004Æ\u007f\u0095r\u0011\u001c$\u0092±¾|\u009aù\u0087ª\r\u0006xØ\u0086\u0005\u000e\f\u0089=·1\u0095½¯3\u0013\u000b3È\u0005æû3\u008cª\u00053ö\u0010y\u0095\u0005É¢S~c\u0007Í¢¥À\u001bÁw\f¡\u001b©È/\u001eö\u000fïU\u0012ã\t>Ö©)þ4(\u0097\u0007\n¡A>\u0088Q4.5/K%\f\u0012\u0095µó$\u007f\u0015\u009f{g²\u001d4,þ\u0082A«¯¨Êa»/Î\u001d\u001e!»\u0090\u009bG\u00824ªÎ\u0004Q#\tú\fÎ\u001fÙ\u0099Ð¾Þ\u009a\u0089ÈÚÄ#×[µ³\u0088_àÜËBýúe\u009bVs`\u0098õô\u008cÂ ùñÌç=xÛ`zç´e\tq{\u0004\u001d\u009fs\\æ\u009c\u0005t)Â\u0091C!h\u001fD²&ÂçYºs.\u0005\u0003\u009f1Qm\u000fÆ\u00adðý-Õ!Í\u0084\u001er»É\u0084g\nn\u0007ÒG÷YÇ\u0010\u009cx \u001cÅ3\"@CÃÛÈÞ\nªý|üäÖ{ÌôW\u001b\u0092 ÈV\t¥ue\u001fÀ\u0016å\u008d`³¾û\u001320Ýífÿï¨é\u0098\u0006\u007fD1Ï\u0005\u0012È\u0088ðq\u001bì2Ýz:F\u0083\u00811#²q\u009aól\noBT½J\u0089\u0084Äqïj\u0003T»D\u0006yÝ\t¤Nþ/îÄ<\u0015ÁqÞ §UñâJ&\u0092ÄáoÜ|Ug±jâT ª;#¾z`j\u007féð#\u0000\u009c#6\u0003\u0086Ô3\u0094\u0010ÏtÂVûå\u0095EE~=¨wºf@\tl\u0093¶ªezO¾k\u0007víö)qü:\u0005^\u0094\u0081aû\u0004ývÖS\u0010x\u0006[Ú0ÙO¼à\u0085\u0095Áµ^?\u0006\u0006\u0083\u0099& \u008c÷\u0005\u0098&ü7S\u0007.v¤/\u0013¤v\u0010ß\u001a\u009a¢Ô\u0015\u0082´N\u001b\u009f\u0010µ<G\u0015\u001cW\u009dëB\u0095\r*Y°îü  ³ö\u000eK0sOK××\u000f\rÌ)\"\u0004\u001e\u0098\u0092Y\"®\u0086\u009cÕ@ÔÏ\u0018\u0081§Ú®p¯f´Î\u0015\u0087\u00993DÛ=æØy°\u007fàÌß\u008bÔ\u0010*úVxiM\u0089ÛFU¾\u001b\u0096\u0093íÇ\u0005.*\u000f¬\u0081+YN\u0095E\u000bA¦ÉâÞ\"¬\u00003³xûY\u0015\"²]Pè}\n´âÀ ³åÛõ&\u0080zð¹\u0099\u00996\u0013!ò@\b¡\u0013\u0002\u0000\u0098p\u009b\u009e¶þ\u0087\u0019\u008cp\u0087\rò¿i; §d¹\u0084±æP\u008c\u008f\u000fö\u001eÐ±\u0005æ\u000fTö&²ªJÅù\u0005¢å2ìÃ\u0007E$\u000b\u0011yèB\t\u0016x_µþ³7»a\u0007sC\u0083Én&{\u00037e´\u0006\u0006÷¡YSâ\f£xg(OGM\u0083Ål¬3\b\r\\\u0094¾~\u009d\u0082Å\u0007äåý]8ê\u0013$\u008dd~\u008d:J\rð×¦¡;üB?ö| \u0017¾%UÜ\u0002v\u008c\u0014\u0092v \u0090×½ÉÛQ\nH\u0004B\u0081£ËãÊ\u0004¬\u0004Ðp\t\u0006\n8\u001cínÙ\u0096:2çc\u001dó[Ë\u0092éw×N\u0016Xb\u0099`\u0082\u0091\u008d\u0002{\u0014[uõ\u00adÆg²üKª\u0016®\u0081þ\u00ad-ob\u0000x/rc}UÁ´µÈÜ\\\u0087,\u0007&8Ýê¤\u008b+\u000fç½`ìãUY\n\u0095ÆZ\u008d4g6\u0005ýøñ57 Å|²õôv\u0005~[GjQ¼ã(£zÍªp\u0094:,æH\u0000²\u0098\fRìÞ\u0006Î28CE\u0000\t'õ¡_³ªnCÓ\u0010§^\u0086Ø\u0098èE£S\u001a\u0099\u0088\"æUÞ\u000b+Ìã\u000f\u001fzþÜ?\u0001k\u0010Ä\u00ad:#$ÿæp¬\u0002\u0005\u009dÈ¾(\u0015\u0003ì\u009cS\u0003\u001d8V%}´Â\u008c~\u0011\u0012ð&£Ô\b\u0017ã³Þ=ÊÜ¶¶¶\b\u0090\u0099¤v\u0087{\u0087E\u0082·\u0080Y\u0098<\u0004\u0015\u008e±Ù\"Òl2×½\u0005lÒ%\u0003ÿ/r\u0004\u001ePál\u0002íööø\u008f\u0003·%@\u0013t\r\u008fJ\n0\u009c'W\u0082\u0011\u0004âEÃù\u008fdqÍë\u00ad*\u00ad\u0096Q\u0014&\u0088\u000b\u0090u7jB\b[\u0000-¾p\u0082qÚ¸ÜðÔ\u0007\r¥Qbñ%\f=\u0095\u0095µ'q\u008b\u0001ÝqÍÕw\u001c\u0092ÅN\u001b\u0085\u0082lÍÉaÔ\u0004\u0082\u008aMC\u008d\u0013ÙSu$\u0005\u001cåÏ\bâ\u0007oT1\u0081\u008fÛ[";
      int var4 = "HE\u001a £\u0094´IE©\u0082þ\u008d\u0004á7\u0013\u009aãY\u00ad\u000f\u0005fÿ\u0088Íúë\u0093\u0006²ö\r1éQ\u0013\\ÓÊ\u008afä`sbüÐ\u0017\r\u0003\u001dx\u0015\u0003+\u008f÷3í,¸ojÐäîx\u0087ÏÆ»\u0003\t\u009c\u0089e©\u0018ÿq}yÙñ\u0000R|\u0093K\u0016zÿ`\u000b½*\u008eS\u0012Éô´Û\tãú¶ËN\u001b¯ ¼\u0001DYHTÔ%|ów´<\u0006\"õ3üÂ÷4\u008f\u0095\u0089I\u0006Ï\u0086\u0018ÕAÒ\u0006!\u008frâ\u0006¯\u0007iwÕå\u0013WÈ\tÜ\u009eëÉ&»\u008dð¸\n.\u009aþ\u008bi^r!ÿ\u0094+ò/W©+\f£¼!yX_\u000b\u0093-g\b\u00055 \u0018B]«\u0083¿¼n·V½ù¥}\u009fâªÑ¢#ÀG\u0017)«]$á4ÐFH\u0012:@1\u0090¦æ+Öà¥ð\u0015Z`¬#ødàÛE¯_ì\u007fí½ÍÃ)½W\u000exk\r\\ZG\u008aÑ¢\u0011\\<z&\u0004\u0083\u0012\u001bÑ\u0006s\u0095ï \u0010\u0093\rc¨Î\u0083ºë5ùÐRKäý\u0006\u0098ÌÉÒ\u008f\u0080\u0004%ÛjQ\u0004¡dQ×\u0004`ÚtÄ\u0007\rûhÞ\u0013ÄÔ\u0005\u001bô)mî\u001f~\u009a\u0013QÐ§Þ¹\u0089¬ÚHJk&\u0004-,v#\u0012\u0014\u001bÇü`SÔ\u0003PM\u0004ç\u009eßM\b7à\u0088NÍ#\u00ad\u0095\u0011«DëßÒµs.WO\u0017\u001c+£ñ\u0004\u0016\t,*<ÿ\u0092úº\u0092Ð\r8WQC8RcSß)Á3£\u000e¬{¨\u0082\n\u0086þÑ×\u007f%8T|(RJ^{Ìê^.ýáÅþ5=÷\u0005µ§ÉÈ\u0096\u0099ØÆÕ |VÚ\u0097Ç©»¸gF\u00adÓ!M\n\u0005\u0084ë\u0091\u0096ÉE\u0089Þ£\u0005^\f§»å\u0010\u0097\u0000¤\u0013Ü\u0091²¬=ßT0\u009bñb<\u00039{Q\u0004/â\u0080\u0007\u000346Ô\nñö1C«°9¹i\u001a\fàt¥%®ÜÆÇéLÒÀ\u0006Hî/Â\u008a2\bGâ\u008d¿\u00adùL\u0098\n\u001b3\u0082÷\u0015·kÆÅë\u0004Æ\u007f\u0095r\u0011\u001c$\u0092±¾|\u009aù\u0087ª\r\u0006xØ\u0086\u0005\u000e\f\u0089=·1\u0095½¯3\u0013\u000b3È\u0005æû3\u008cª\u00053ö\u0010y\u0095\u0005É¢S~c\u0007Í¢¥À\u001bÁw\f¡\u001b©È/\u001eö\u000fïU\u0012ã\t>Ö©)þ4(\u0097\u0007\n¡A>\u0088Q4.5/K%\f\u0012\u0095µó$\u007f\u0015\u009f{g²\u001d4,þ\u0082A«¯¨Êa»/Î\u001d\u001e!»\u0090\u009bG\u00824ªÎ\u0004Q#\tú\fÎ\u001fÙ\u0099Ð¾Þ\u009a\u0089ÈÚÄ#×[µ³\u0088_àÜËBýúe\u009bVs`\u0098õô\u008cÂ ùñÌç=xÛ`zç´e\tq{\u0004\u001d\u009fs\\æ\u009c\u0005t)Â\u0091C!h\u001fD²&ÂçYºs.\u0005\u0003\u009f1Qm\u000fÆ\u00adðý-Õ!Í\u0084\u001er»É\u0084g\nn\u0007ÒG÷YÇ\u0010\u009cx \u001cÅ3\"@CÃÛÈÞ\nªý|üäÖ{ÌôW\u001b\u0092 ÈV\t¥ue\u001fÀ\u0016å\u008d`³¾û\u001320Ýífÿï¨é\u0098\u0006\u007fD1Ï\u0005\u0012È\u0088ðq\u001bì2Ýz:F\u0083\u00811#²q\u009aól\noBT½J\u0089\u0084Äqïj\u0003T»D\u0006yÝ\t¤Nþ/îÄ<\u0015ÁqÞ §UñâJ&\u0092ÄáoÜ|Ug±jâT ª;#¾z`j\u007féð#\u0000\u009c#6\u0003\u0086Ô3\u0094\u0010ÏtÂVûå\u0095EE~=¨wºf@\tl\u0093¶ªezO¾k\u0007víö)qü:\u0005^\u0094\u0081aû\u0004ývÖS\u0010x\u0006[Ú0ÙO¼à\u0085\u0095Áµ^?\u0006\u0006\u0083\u0099& \u008c÷\u0005\u0098&ü7S\u0007.v¤/\u0013¤v\u0010ß\u001a\u009a¢Ô\u0015\u0082´N\u001b\u009f\u0010µ<G\u0015\u001cW\u009dëB\u0095\r*Y°îü  ³ö\u000eK0sOK××\u000f\rÌ)\"\u0004\u001e\u0098\u0092Y\"®\u0086\u009cÕ@ÔÏ\u0018\u0081§Ú®p¯f´Î\u0015\u0087\u00993DÛ=æØy°\u007fàÌß\u008bÔ\u0010*úVxiM\u0089ÛFU¾\u001b\u0096\u0093íÇ\u0005.*\u000f¬\u0081+YN\u0095E\u000bA¦ÉâÞ\"¬\u00003³xûY\u0015\"²]Pè}\n´âÀ ³åÛõ&\u0080zð¹\u0099\u00996\u0013!ò@\b¡\u0013\u0002\u0000\u0098p\u009b\u009e¶þ\u0087\u0019\u008cp\u0087\rò¿i; §d¹\u0084±æP\u008c\u008f\u000fö\u001eÐ±\u0005æ\u000fTö&²ªJÅù\u0005¢å2ìÃ\u0007E$\u000b\u0011yèB\t\u0016x_µþ³7»a\u0007sC\u0083Én&{\u00037e´\u0006\u0006÷¡YSâ\f£xg(OGM\u0083Ål¬3\b\r\\\u0094¾~\u009d\u0082Å\u0007äåý]8ê\u0013$\u008dd~\u008d:J\rð×¦¡;üB?ö| \u0017¾%UÜ\u0002v\u008c\u0014\u0092v \u0090×½ÉÛQ\nH\u0004B\u0081£ËãÊ\u0004¬\u0004Ðp\t\u0006\n8\u001cínÙ\u0096:2çc\u001dó[Ë\u0092éw×N\u0016Xb\u0099`\u0082\u0091\u008d\u0002{\u0014[uõ\u00adÆg²üKª\u0016®\u0081þ\u00ad-ob\u0000x/rc}UÁ´µÈÜ\\\u0087,\u0007&8Ýê¤\u008b+\u000fç½`ìãUY\n\u0095ÆZ\u008d4g6\u0005ýøñ57 Å|²õôv\u0005~[GjQ¼ã(£zÍªp\u0094:,æH\u0000²\u0098\fRìÞ\u0006Î28CE\u0000\t'õ¡_³ªnCÓ\u0010§^\u0086Ø\u0098èE£S\u001a\u0099\u0088\"æUÞ\u000b+Ìã\u000f\u001fzþÜ?\u0001k\u0010Ä\u00ad:#$ÿæp¬\u0002\u0005\u009dÈ¾(\u0015\u0003ì\u009cS\u0003\u001d8V%}´Â\u008c~\u0011\u0012ð&£Ô\b\u0017ã³Þ=ÊÜ¶¶¶\b\u0090\u0099¤v\u0087{\u0087E\u0082·\u0080Y\u0098<\u0004\u0015\u008e±Ù\"Òl2×½\u0005lÒ%\u0003ÿ/r\u0004\u001ePál\u0002íööø\u008f\u0003·%@\u0013t\r\u008fJ\n0\u009c'W\u0082\u0011\u0004âEÃù\u008fdqÍë\u00ad*\u00ad\u0096Q\u0014&\u0088\u000b\u0090u7jB\b[\u0000-¾p\u0082qÚ¸ÜðÔ\u0007\r¥Qbñ%\f=\u0095\u0095µ'q\u008b\u0001ÝqÍÕw\u001c\u0092ÅN\u001b\u0085\u0082lÍÉaÔ\u0004\u0082\u008aMC\u008d\u0013ÙSu$\u0005\u001cåÏ\bâ\u0007oT1\u0081\u008fÛ["
         .length();
      char var1 = '3';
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
                     case 0 -> 121;
                     case 1 -> 52;
                     case 2 -> 33;
                     case 3 -> 58;
                     case 4 -> 30;
                     case 5 -> 35;
                     default -> 72;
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
                     c = var5;
                     e = new String[119];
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

                  var2 = "\rºK},\u008c.uQ\\ðLó½QÊ¼x¡6\u009dë\u0080ì¿^«t\u0092T\u0000Í\b@j¤©øØß\"1i\u0019ýC\u001b>\u0007";
                  var4 = "\rºK},\u008c.uQ\\ðLó½QÊ¼x¡6\u009dë\u0080ì¿^«t\u0092T\u0000Í\b@j¤©øØß\"1i\u0019ýC\u001b>\u0007".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -16886) & 65535;
      if (e[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 245;
            case 1 -> 212;
            case 2 -> 9;
            case 3 -> 178;
            case 4 -> 1;
            case 5 -> 111;
            case 6 -> 203;
            case 7 -> 158;
            case 8 -> 182;
            case 9 -> 221;
            case 10 -> 157;
            case 11 -> 161;
            case 12 -> 57;
            case 13 -> 140;
            case 14 -> 187;
            case 15 -> 2;
            case 16 -> 90;
            case 17 -> 5;
            case 18 -> 109;
            case 19 -> 130;
            case 20 -> 195;
            case 21 -> 73;
            case 22 -> 135;
            case 23 -> 112;
            case 24 -> 201;
            case 25 -> 190;
            case 26 -> 32;
            case 27 -> 45;
            case 28 -> 123;
            case 29 -> 95;
            case 30 -> 94;
            case 31 -> 206;
            case 32 -> 101;
            case 33 -> 87;
            case 34 -> 249;
            case 35 -> 142;
            case 36 -> 198;
            case 37 -> 35;
            case 38 -> 69;
            case 39 -> 146;
            case 40 -> 170;
            case 41 -> 215;
            case 42 -> 145;
            case 43 -> 244;
            case 44 -> 119;
            case 45 -> 151;
            case 46 -> 163;
            case 47 -> 128;
            case 48 -> 176;
            case 49 -> 139;
            case 50 -> 216;
            case 51 -> 98;
            case 52 -> 85;
            case 53 -> 103;
            case 54 -> 78;
            case 55 -> 38;
            case 56 -> 127;
            case 57 -> 34;
            case 58 -> 51;
            case 59 -> 213;
            case 60 -> 209;
            case 61 -> 227;
            case 62 -> 23;
            case 63 -> 58;
            case 64 -> 194;
            case 65 -> 132;
            case 66 -> 0;
            case 67 -> 155;
            case 68 -> 154;
            case 69 -> 20;
            case 70 -> 150;
            case 71 -> 241;
            case 72 -> 255;
            case 73 -> 122;
            case 74 -> 233;
            case 75 -> 231;
            case 76 -> 147;
            case 77 -> 41;
            case 78 -> 89;
            case 79 -> 247;
            case 80 -> 80;
            case 81 -> 36;
            case 82 -> 238;
            case 83 -> 15;
            case 84 -> 74;
            case 85 -> 251;
            case 86 -> 76;
            case 87 -> 17;
            case 88 -> 65;
            case 89 -> 13;
            case 90 -> 243;
            case 91 -> 136;
            case 92 -> 168;
            case 93 -> 193;
            case 94 -> 153;
            case 95 -> 82;
            case 96 -> 229;
            case 97 -> 177;
            case 98 -> 196;
            case 99 -> 6;
            case 100 -> 230;
            case 101 -> 222;
            case 102 -> 52;
            case 103 -> 173;
            case 104 -> 234;
            case 105 -> 86;
            case 106 -> 33;
            case 107 -> 171;
            case 108 -> 63;
            case 109 -> 156;
            case 110 -> 235;
            case 111 -> 75;
            case 112 -> 226;
            case 113 -> 66;
            case 114 -> 104;
            case 115 -> 67;
            case 116 -> 219;
            case 117 -> 113;
            case 118 -> 117;
            case 119 -> 143;
            case 120 -> 49;
            case 121 -> 166;
            case 122 -> 164;
            case 123 -> 131;
            case 124 -> 137;
            case 125 -> 25;
            case 126 -> 43;
            case 127 -> 47;
            case 128 -> 108;
            case 129 -> 174;
            case 130 -> 79;
            case 131 -> 133;
            case 132 -> 250;
            case 133 -> 77;
            case 134 -> 93;
            case 135 -> 99;
            case 136 -> 188;
            case 137 -> 114;
            case 138 -> 162;
            case 139 -> 134;
            case 140 -> 192;
            case 141 -> 175;
            case 142 -> 169;
            case 143 -> 138;
            case 144 -> 252;
            case 145 -> 254;
            case 146 -> 40;
            case 147 -> 48;
            case 148 -> 110;
            case 149 -> 248;
            case 150 -> 144;
            case 151 -> 191;
            case 152 -> 83;
            case 153 -> 84;
            case 154 -> 10;
            case 155 -> 55;
            case 156 -> 180;
            case 157 -> 37;
            case 158 -> 26;
            case 159 -> 96;
            case 160 -> 149;
            case 161 -> 214;
            case 162 -> 59;
            case 163 -> 50;
            case 164 -> 105;
            case 165 -> 14;
            case 166 -> 28;
            case 167 -> 106;
            case 168 -> 30;
            case 169 -> 197;
            case 170 -> 240;
            case 171 -> 224;
            case 172 -> 242;
            case 173 -> 246;
            case 174 -> 97;
            case 175 -> 115;
            case 176 -> 64;
            case 177 -> 102;
            case 178 -> 172;
            case 179 -> 218;
            case 180 -> 160;
            case 181 -> 27;
            case 182 -> 8;
            case 183 -> 165;
            case 184 -> 16;
            case 185 -> 88;
            case 186 -> 202;
            case 187 -> 121;
            case 188 -> 179;
            case 189 -> 228;
            case 190 -> 207;
            case 191 -> 4;
            case 192 -> 62;
            case 193 -> 126;
            case 194 -> 210;
            case 195 -> 125;
            case 196 -> 181;
            case 197 -> 239;
            case 198 -> 54;
            case 199 -> 68;
            case 200 -> 200;
            case 201 -> 29;
            case 202 -> 44;
            case 203 -> 159;
            case 204 -> 46;
            case 205 -> 124;
            case 206 -> 184;
            case 207 -> 22;
            case 208 -> 223;
            case 209 -> 53;
            case 210 -> 186;
            case 211 -> 19;
            case 212 -> 185;
            case 213 -> 107;
            case 214 -> 56;
            case 215 -> 92;
            case 216 -> 167;
            case 217 -> 81;
            case 218 -> 183;
            case 219 -> 220;
            case 220 -> 232;
            case 221 -> 71;
            case 222 -> 118;
            case 223 -> 11;
            case 224 -> 39;
            case 225 -> 91;
            case 226 -> 148;
            case 227 -> 189;
            case 228 -> 120;
            case 229 -> 12;
            case 230 -> 60;
            case 231 -> 217;
            case 232 -> 237;
            case 233 -> 61;
            case 234 -> 236;
            case 235 -> 24;
            case 236 -> 31;
            case 237 -> 152;
            case 238 -> 42;
            case 239 -> 199;
            case 240 -> 208;
            case 241 -> 141;
            case 242 -> 72;
            case 243 -> 7;
            case 244 -> 116;
            case 245 -> 205;
            case 246 -> 70;
            case 247 -> 21;
            case 248 -> 211;
            case 249 -> 204;
            case 250 -> 3;
            case 251 -> 18;
            case 252 -> 253;
            case 253 -> 129;
            case 254 -> 225;
            default -> 100;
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
}
