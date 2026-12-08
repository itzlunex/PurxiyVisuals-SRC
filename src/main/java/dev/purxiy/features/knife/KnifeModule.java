package dev.purxiy.features.knife;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinListener_YU;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinOwnedSoundIdentity;
import java.util.List;
import net.minecraft.class_10444;
import net.minecraft.class_11566;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import net.minecraft.class_742;
import net.minecraft.class_811;
import net.minecraft.class_898;

public final class KnifeModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting U;
   public final dev.purxiy.core.setting.ModeSetting F;
   private final dev.purxiy.core.setting.ModeSetting[] j;
   public final dev.purxiy.core.setting.IntSetting h;
   public final dev.purxiy.core.setting.IntSetting g;
   public final dev.purxiy.core.setting.BooleanSetting p;
   public final dev.purxiy.core.setting.NumberSetting A;
   public final dev.purxiy.core.setting.BooleanSetting r;
   public final dev.purxiy.core.setting.NumberSetting q;
   public final dev.purxiy.core.setting.NumberSetting x;
   public final dev.purxiy.core.setting.BooleanSetting D;
   public final dev.purxiy.core.setting.NumberSetting C;
   public final dev.purxiy.core.setting.BooleanSetting R;
   public final dev.purxiy.core.setting.BooleanSetting J;
   public final dev.purxiy.core.setting.BooleanSetting H;
   public final dev.purxiy.core.setting.ModeSetting B;
   public final dev.purxiy.core.setting.NumberSetting w;
   public final dev.purxiy.core.setting.BooleanSetting d;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final dev.purxiy.core.setting.ModeSetting z;
   public final dev.purxiy.core.setting.NumberSetting P;
   public final dev.purxiy.core.setting.BooleanSetting c;
   public final dev.purxiy.core.setting.BooleanSetting n;
   public final dev.purxiy.core.setting.BooleanSetting t;
   private static final String[] a;
   private static final String[] b;

   public KnifeModule() {
      super("knives", "Knives", "Five iconic knives and three blades for both hands", "sword");

            boolean var3x = false;
long var1 = 17517801914293L;
      long var3 = var1 ^ 6673685000019L;
      long var10001 = var1 ^ 92452471283109L;
      int var5 = (int)((var1 ^ 92452471283109L) >>> 48);
      int var6 = (int)((var1 ^ 92452471283109L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 53533135266548L;
      long var14 = var1 ^ 35193845066110L;
      int var25 = -1369681500 + -425;

      this.U = this.mode("model", "Knife", "Five sculpted blades, each with tricks of its own", "Karambit", KnifeModels.u);
      String[] var231 = new String[4];
      var231[0] = "Signature";
      var231[1] = "Obsidian";
      var231[2] = "Doppler";
      var231[3] = "Gold";
      this.F = this.mode("finish", "Finish", "The blade's metal and handle accents", "Signature", var231);
      this.j = new dev.purxiy.core.setting.ModeSetting[5];
      this.h = this.add(new dev.purxiy.core.setting.IntSetting("inspect_key", "Inspect key", "Play a trick; press again to chain the next", 73));
      this.g = this.add(new dev.purxiy.core.setting.IntSetting("slash_key", "Slash key", "Slash the air; it hits nothing"));
      dev.purxiy.loader.fabric.module.FeatureModule var26 = this.section("Animation");
      this.p = var26.bool("auto_inspect", "Idle tricks", "Plays with your blade while you stand still", true);
      this.A = this.number("interval", "Trick interval", "Seconds of idle time between tricks", 12.0, 5.0, 30.0, 1.0, var2 -> {
         long var10000x = Math.round(var2);
         int var10001x = -1694604030 - -368;
         int var10002x = -1694604030 - -186;
         int var10003x = (int)var14;
         return var10000x + " s";
      });
      this.r = this.bool("walk_tricks", "Walking tricks", "Keeps playing with your blade as you move", true);
      this.q = this.number("walk_pause", "Pause between", "None: each trick flows straight into the next", 0.0, 0.0, 6.0, 0.1, _l_var3x -> {
         int var0 = 0;
         long var5x = (long)var0 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48;
         boolean var7x = false;
         double var10000x = _l_var3x;
         double var10001x = 0.05;
         if (var0 >= 0) {
            if (_l_var3x < 0.05) {
               return a(1793692950 + 15660, -1793692950 + -15626, (int)var5x);
            }

            var10000x = _l_var3x;
            if (var0 < 0) {
               return String.valueOf(_l_var3x) + a(1793692950 + 15659, 1793692950 - 3362, (int)var5x);
            }

            var10001x = 1.0;
         }

         var10000x %= var10001x;
         var10001x = 0.0;
         if (var6 > 0) {
            if (var10000x == 0.0) {
               return String.valueOf(Math.round(_l_var3x)) + a(1793692950 + 15659, 1793692950 - 3362, (int)var5x);
            }

            var10000x = _l_var3x;
            var10001x = 10.0;
         }

         return String.valueOf((double)Math.round(var10000x * var10001x) / 10.0) + a(1793692950 + 15659, 1793692950 - 3362, (int)var5x);
      });
      this.x = this.number("flow_tempo", "Tempo on the move", "How fast the tricks play as you move", 1.25, 1.0, 1.6, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.D = this.bool("air_slashes", "Air slashes", "Tricks may slash the air in front of you", true);
      this.C = this.number("speed", "Animation speed", "Tempo of every trick and the draw", 1.0, 0.65, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.R = this.bool("draw", "Draw animation", "A flourish when you equip a sword", true);
      this.J = this.bool("two_handed", "Two-handed tricks", "Your other hand joins in while it holds nothing", true);
      dev.purxiy.loader.fabric.module.FeatureModule var27 = this.section("Sound");
      this.H = var27.bool("sounds", "Trick sounds", "Clean steel sounds for every flip, spin and catch", true);
      String[] var250 = new String[3];
      var250[0] = "Knife";
      var250[1] = "Knife and sword";
      var250[2] = "Sword";
      this.B = this.mode("attack_sounds", "Attack sounds", "A swish on every attack, a cut when it hits", "Knife", var250);
      this.w = this.number("volume", "Volume", "Of the knife's sounds", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      dev.purxiy.loader.fabric.module.FeatureModule var28 = this.section("Placement");
      this.d = var28.bool("offhand", "Off-hand knives", "Replace swords in your other hand too", true);
      this.l = this.number("size", "Knife size", "Scale around the grip", 1.0, 0.7, 1.3, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.z = this.mode("weapon", "Weapon", "A knife, or a blade held in both hands", "Knife", z(var3));
      dev.purxiy.loader.fabric.module.FeatureModule var29 = this.section("Two-handed blade");
      this.P = var29.number(
         "arms_fov",
         "Arms field of view",
         "How wide your arms and the blade are drawn: wider shows more of your arms",
         100.0,
         70.0,
         120.0,
         1.0,
         var0 -> Math.round(var0) + "°"
      );
      this.c = this.bool("slash_arcs", "Slash arcs", "The blade leaves an arc of light as it swings", true);
      this.n = this.bool("hit_effects", "Hit effects", "A cut of light and sparks on every hit", true);
      this.t = this.bool("walk_effects", "Walking effects", "Petals, embers or wisps drift off the blade as you move", true);
      this.A.visibleWhen(this.p::enabled);
      this.q.visibleWhen(this.r::enabled);
      this.x.visibleWhen(this.r::enabled);
      this.w.visibleWhen(() -> {
         return this.H.enabled() || !this.B.is(a(-1981909470 - -14255, 1981909470 - 7839, (int)var8));
      });

      for (int var16 = 0; var16 < this.j.length; var16++) {
         dev.purxiy.core.setting.ModeSetting[] var10000 = this.j;
         String var226 = KnifeCamos.settingId(var16);
         String var260 = KnifeModels.u[var16];
         String var261 = var260 + " camo";
         var10000[var16] = this.add(new dev.purxiy.core.setting.ModeSetting(var226, var261, "Remembered for this knife", "Original", KnifeCamos.choices(var16)));
      }

      this.F.visibleWhen(() -> {
         return this.camo() == null || this.great();
      });

      for (dev.purxiy.core.setting.Setting var19 : new dev.purxiy.core.setting.Setting[]{this.J, this.d, this.l}) {
         var19.visibleWhen(() -> {
            return !this.great();
         });
      }

      for (dev.purxiy.core.setting.Setting var24 : new dev.purxiy.core.setting.Setting[]{this.P, this.c, this.n, this.t}) {
         var24.visibleWhen(this::great);
      }
   }

   private static String[] z(long var0) {
      String[] var2 = new String[dev.purxiy.features.knife.KnifeISO88591.B.length + 1];
      var2[0] = "Knife";
      System.arraycopy(dev.purxiy.features.knife.KnifeISO88591.B, 0, var2, 1, dev.purxiy.features.knife.KnifeISO88591.B.length);
      return var2;
   }

   public boolean great() {
      return dev.purxiy.features.knife.KnifeISO88591.index(this.z.get()) >= 0;
   }

   public dev.purxiy.core.setting.ModeSetting camoSetting(int var1) {
      return this.j[var1];
   }

   public dev.purxiy.core.setting.ModeSetting camoSetting() {
      return this.camoSetting(KnifeModels.index(this.U.get()));
   }

   public KnifeCamos.Camo camo() {
      return KnifeCamos.find(KnifeModels.index(this.U.get()), this.camoSetting().get());
   }

   public KnifeModels.Model geometry() {
      return KnifeModels.get(KnifeModels.index(this.U.get()), this.F.get(), this.camoSetting().get());
   }

   public boolean collectionSetting(dev.purxiy.core.setting.Setting<?> var1) {
      if (var1 != this.U && var1 != this.F && var1 != this.z) {
         for (dev.purxiy.core.setting.ModeSetting var5 : this.j) {
            if (var5 == var1) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   protected void onDisable() {
      dev.purxiy.features.knife.KnifeSounds3.reset();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_811 var3 = null;
      long var2 = 1509944828087L;
      int var4 = (int)((var2 ^ 59049955883916L) >>> 56);
      long var5 = (var2 ^ 59049955883916L) << 8 >>> 8;
      String[] var10002 = new String[146];
      var10002[0] = "assets/purxiy/knife/tricks.txt";
      var10002[1] = "assets/purxiy/sounds/knife/catch_1.ogg";
      var10002[2] = "assets/purxiy/sounds/knife/catch_2.ogg";
      var10002[3] = "assets/purxiy/sounds/knife/catch_3.ogg";
      var10002[4] = "assets/purxiy/sounds/knife/clack_1.ogg";
      var10002[5] = "assets/purxiy/sounds/knife/clack_2.ogg";
      var10002[6] = "assets/purxiy/sounds/knife/clack_3.ogg";
      var10002[7] = "assets/purxiy/sounds/knife/click_1.ogg";
      var10002[8] = "assets/purxiy/sounds/knife/click_2.ogg";
      var10002[9] = "assets/purxiy/sounds/knife/click_3.ogg";
      var10002[10] = "assets/purxiy/sounds/knife/crit_1.ogg";
      var10002[11] = "assets/purxiy/sounds/knife/crit_2.ogg";
      var10002[12] = "assets/purxiy/sounds/knife/crit_3.ogg";
      var10002[13] = "assets/purxiy/sounds/knife/draw_1.ogg";
      var10002[14] = "assets/purxiy/sounds/knife/draw_2.ogg";
      var10002[15] = "assets/purxiy/sounds/knife/draw_3.ogg";
      var10002[16] = "assets/purxiy/sounds/knife/hit_1.ogg";
      var10002[17] = "assets/purxiy/sounds/knife/hit_2.ogg";
      var10002[18] = "assets/purxiy/sounds/knife/hit_3.ogg";
      var10002[19] = "assets/purxiy/sounds/knife/latch_1.ogg";
      var10002[20] = "assets/purxiy/sounds/knife/latch_2.ogg";
      var10002[21] = "assets/purxiy/sounds/knife/latch_3.ogg";
      var10002[22] = "assets/purxiy/sounds/knife/ring_1.ogg";
      var10002[23] = "assets/purxiy/sounds/knife/ring_2.ogg";
      var10002[24] = "assets/purxiy/sounds/knife/ring_3.ogg";
      var10002[25] = "assets/purxiy/sounds/knife/ringcatch_1.ogg";
      var10002[26] = "assets/purxiy/sounds/knife/ringcatch_2.ogg";
      var10002[27] = "assets/purxiy/sounds/knife/ringcatch_3.ogg";
      var10002[28] = "assets/purxiy/sounds/knife/slash_1.ogg";
      var10002[29] = "assets/purxiy/sounds/knife/slash_2.ogg";
      var10002[30] = "assets/purxiy/sounds/knife/slash_3.ogg";
      var10002[31] = "assets/purxiy/sounds/knife/swing_1.ogg";
      var10002[32] = "assets/purxiy/sounds/knife/swing_2.ogg";
      var10002[33] = "assets/purxiy/sounds/knife/swing_3.ogg";
      var10002[34] = "assets/purxiy/sounds/knife/swish_1.ogg";
      var10002[35] = "assets/purxiy/sounds/knife/swish_2.ogg";
      var10002[36] = "assets/purxiy/sounds/knife/swish_3.ogg";
      var10002[37] = "assets/purxiy/sounds/knife/tap_1.ogg";
      var10002[38] = "assets/purxiy/sounds/knife/tap_2.ogg";
      var10002[39] = "assets/purxiy/sounds/knife/tap_3.ogg";
      var10002[40] = "assets/purxiy/sounds/knife/toss_1.ogg";
      var10002[41] = "assets/purxiy/sounds/knife/toss_2.ogg";
      var10002[42] = "assets/purxiy/sounds/knife/toss_3.ogg";
      var10002[43] = "assets/purxiy/sounds/knife/whoosh_1.ogg";
      var10002[44] = "assets/purxiy/sounds/knife/whoosh_2.ogg";
      var10002[45] = "assets/purxiy/sounds/knife/whoosh_3.ogg";
      var10002[46] = "assets/purxiy/sounds/wield/blade_draw_1.ogg";
      var10002[47] = "assets/purxiy/sounds/wield/blade_draw_2.ogg";
      var10002[48] = "assets/purxiy/sounds/wield/blade_draw_3.ogg";
      var10002[49] = "assets/purxiy/sounds/wield/blade_hit_1.ogg";
      var10002[50] = "assets/purxiy/sounds/wield/blade_hit_2.ogg";
      var10002[51] = "assets/purxiy/sounds/wield/blade_hit_3.ogg";
      var10002[52] = "assets/purxiy/sounds/wield/blade_swish_1.ogg";
      var10002[53] = "assets/purxiy/sounds/wield/blade_swish_2.ogg";
      var10002[54] = "assets/purxiy/sounds/wield/blade_swish_3.ogg";
      var10002[55] = "assets/purxiy/sounds/wield/crit_1.ogg";
      var10002[56] = "assets/purxiy/sounds/wield/crit_2.ogg";
      var10002[57] = "assets/purxiy/sounds/wield/crit_3.ogg";
      var10002[58] = "assets/purxiy/sounds/wield/flick_1.ogg";
      var10002[59] = "assets/purxiy/sounds/wield/flick_2.ogg";
      var10002[60] = "assets/purxiy/sounds/wield/flick_3.ogg";
      var10002[61] = "assets/purxiy/sounds/wield/glint_1.ogg";
      var10002[62] = "assets/purxiy/sounds/wield/glint_2.ogg";
      var10002[63] = "assets/purxiy/sounds/wield/glint_3.ogg";
      var10002[64] = "assets/purxiy/sounds/wield/grip_1.ogg";
      var10002[65] = "assets/purxiy/sounds/wield/grip_2.ogg";
      var10002[66] = "assets/purxiy/sounds/wield/grip_3.ogg";
      var10002[67] = "assets/purxiy/sounds/wield/heavy_draw_1.ogg";
      var10002[68] = "assets/purxiy/sounds/wield/heavy_draw_2.ogg";
      var10002[69] = "assets/purxiy/sounds/wield/heavy_draw_3.ogg";
      var10002[70] = "assets/purxiy/sounds/wield/heavy_hit_1.ogg";
      var10002[71] = "assets/purxiy/sounds/wield/heavy_hit_2.ogg";
      var10002[72] = "assets/purxiy/sounds/wield/heavy_hit_3.ogg";
      var10002[73] = "assets/purxiy/sounds/wield/heavy_swish_1.ogg";
      var10002[74] = "assets/purxiy/sounds/wield/heavy_swish_2.ogg";
      var10002[75] = "assets/purxiy/sounds/wield/heavy_swish_3.ogg";
      var10002[76] = "assets/purxiy/sounds/wield/tool_grab_1.ogg";
      var10002[77] = "assets/purxiy/sounds/wield/tool_grab_2.ogg";
      var10002[78] = "assets/purxiy/sounds/wield/tool_grab_3.ogg";
      var10002[79] = "assets/purxiy/sounds/wield/tool_swish_1.ogg";
      var10002[80] = "assets/purxiy/sounds/wield/tool_swish_2.ogg";
      var10002[81] = "assets/purxiy/sounds/wield/tool_swish_3.ogg";
      var10002[82] = "assets/purxiy/textures/knife/camos/autotronic.png";
      var10002[83] = "assets/purxiy/textures/knife/camos/autotronic.png.mcmeta";
      var10002[84] = "assets/purxiy/textures/knife/camos/autotronic_swatch.png";
      var10002[85] = "assets/purxiy/textures/knife/camos/black_laminate.png";
      var10002[86] = "assets/purxiy/textures/knife/camos/black_laminate.png.mcmeta";
      var10002[87] = "assets/purxiy/textures/knife/camos/black_laminate_swatch.png";
      var10002[88] = "assets/purxiy/textures/knife/camos/candy.png";
      var10002[89] = "assets/purxiy/textures/knife/camos/candy.png.mcmeta";
      var10002[90] = "assets/purxiy/textures/knife/camos/candy_swatch.png";
      var10002[91] = "assets/purxiy/textures/knife/camos/case_hardened.png";
      var10002[92] = "assets/purxiy/textures/knife/camos/case_hardened.png.mcmeta";
      var10002[93] = "assets/purxiy/textures/knife/camos/case_hardened_swatch.png";
      var10002[94] = "assets/purxiy/textures/knife/camos/chroma.png";
      var10002[95] = "assets/purxiy/textures/knife/camos/chroma.png.mcmeta";
      var10002[96] = "assets/purxiy/textures/knife/camos/chroma_swatch.png";
      var10002[97] = "assets/purxiy/textures/knife/camos/cod_damascus.png";
      var10002[98] = "assets/purxiy/textures/knife/camos/cod_damascus.png.mcmeta";
      var10002[99] = "assets/purxiy/textures/knife/camos/cod_damascus_swatch.png";
      var10002[100] = "assets/purxiy/textures/knife/camos/cod_gold.png";
      var10002[101] = "assets/purxiy/textures/knife/camos/cod_gold.png.mcmeta";
      var10002[102] = "assets/purxiy/textures/knife/camos/cod_gold_swatch.png";
      var10002[103] = "assets/purxiy/textures/knife/camos/crimson_web.png";
      var10002[104] = "assets/purxiy/textures/knife/camos/crimson_web.png.mcmeta";
      var10002[105] = "assets/purxiy/textures/knife/camos/crimson_web_swatch.png";
      var10002[106] = "assets/purxiy/textures/knife/camos/damascus_steel.png";
      var10002[107] = "assets/purxiy/textures/knife/camos/damascus_steel.png.mcmeta";
      var10002[108] = "assets/purxiy/textures/knife/camos/damascus_steel_swatch.png";
      var10002[109] = "assets/purxiy/textures/knife/camos/doppler.png";
      var10002[110] = "assets/purxiy/textures/knife/camos/doppler.png.mcmeta";
      var10002[111] = "assets/purxiy/textures/knife/camos/doppler_swatch.png";
      var10002[112] = "assets/purxiy/textures/knife/camos/fade.png";
      var10002[113] = "assets/purxiy/textures/knife/camos/fade.png.mcmeta";
      var10002[114] = "assets/purxiy/textures/knife/camos/fade_swatch.png";
      var10002[115] = "assets/purxiy/textures/knife/camos/gemstone.png";
      var10002[116] = "assets/purxiy/textures/knife/camos/gemstone.png.mcmeta";
      var10002[117] = "assets/purxiy/textures/knife/camos/gemstone_swatch.png";
      var10002[118] = "assets/purxiy/textures/knife/camos/ice_shard.png";
      var10002[119] = "assets/purxiy/textures/knife/camos/ice_shard.png.mcmeta";
      var10002[120] = "assets/purxiy/textures/knife/camos/ice_shard_swatch.png";
      var10002[121] = "assets/purxiy/textures/knife/camos/interstellar.png";
      var10002[122] = "assets/purxiy/textures/knife/camos/interstellar.png.mcmeta";
      var10002[123] = "assets/purxiy/textures/knife/camos/interstellar_swatch.png";
      var10002[124] = "assets/purxiy/textures/knife/camos/lore.png";
      var10002[125] = "assets/purxiy/textures/knife/camos/lore.png.mcmeta";
      var10002[126] = "assets/purxiy/textures/knife/camos/lore_swatch.png";
      var10002[127] = "assets/purxiy/textures/knife/camos/marble_fade.png";
      var10002[128] = "assets/purxiy/textures/knife/camos/marble_fade.png.mcmeta";
      var10002[129] = "assets/purxiy/textures/knife/camos/marble_fade_swatch.png";
      var10002[130] = "assets/purxiy/textures/knife/camos/orion.png";
      var10002[131] = "assets/purxiy/textures/knife/camos/orion.png.mcmeta";
      var10002[132] = "assets/purxiy/textures/knife/camos/orion_swatch.png";
      var10002[133] = "assets/purxiy/textures/knife/camos/sapphire.png";
      var10002[134] = "assets/purxiy/textures/knife/camos/sapphire.png.mcmeta";
      var10002[135] = "assets/purxiy/textures/knife/camos/sapphire_swatch.png";
      var10002[136] = "assets/purxiy/textures/knife/camos/slaughter.png";
      var10002[137] = "assets/purxiy/textures/knife/camos/slaughter.png.mcmeta";
      var10002[138] = "assets/purxiy/textures/knife/camos/slaughter_swatch.png";
      var10002[139] = "assets/purxiy/textures/knife/camos/tiger_tooth.png";
      var10002[140] = "assets/purxiy/textures/knife/camos/tiger_tooth.png.mcmeta";
      var10002[141] = "assets/purxiy/textures/knife/camos/tiger_tooth_swatch.png";
      var10002[142] = "assets/purxiy/textures/knife/white.png";
      var10002[143] = "assets/purxiy/wield/greatsword.txt";
      var10002[144] = "assets/purxiy/wield/katana.txt";
      var10002[145] = "assets/purxiy/wield/scythe.txt";
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of(var10002)));
      int var7 = -1883606970 + -((char)-24728);
      var1.own(MixinOwnedSoundIdentity.install(var1, "assets/purxiy/sound-events-knife.json"));
      int var8 = -1883606970 + -((char)-24758);
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/knife_preview.fsh",
               "shaders/core/knife_preview.vsh",
               "shaders/core/wield_arc.fsh",
               "shaders/core/wield_arc.vsh",
               "shaders/include/theme.glsl",
               "shaders/include/tint.glsl",
               "shaders/include/wield.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.knife.KnifeSounds3.install(this, var1);
      var1.own(
         dev.purxiy.loader.fabric.bridge.MixinListener_J.install(
            new dev.purxiy.loader.fabric.bridge.MixinListener_J.h() {
               @Override
               public boolean update(class_10444 var1, class_1799 var2, class_811 var3, class_11566 var4) {
                  return KnifeSignature.update(var1, var2, var3, var4);
               }

               @Override
               public void submit(
                  dev.purxiy.loader.fabric.bridge.MixinListener_J.v var1, class_811 var2, class_4587 var3, class_11659 var4, int var5, int var6, boolean var7, int var8
               ) {
                  KnifeSignature.submit(var1, var2, var3, var4, var5, var6, var7, var8);
               }
            }
         )
      );
      var1.own(
         MixinListener_YU.install(
            new MixinListener_YU.b() {
               @Override
               public boolean render(
                  class_742 var1, class_1268 var2, class_1799 var3, float var4, float var5, class_4587 var6, class_11659 var7, int var8, class_898 var9
               ) {
                  return dev.purxiy.features.knife.KnifeKnifeDrawn.render(var1, var2, var3, var4, var5, var6, var7, var8, var9);
               }
            }
         )
      );
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(KnifeSounds3::tick));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var0 -> {
         dev.purxiy.features.knife.KnifeSounds3.reset();
         KnifeDraw.reset();
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((_l_var3, var4x, var5x) -> {
         int var0 = 0;
         long var6 = (long)var0 << 56 | var5 << 8 >>> 8;
         if (var5x == 1 && class_310.method_1551().field_1755 == null) {
            dev.purxiy.features.knife.KnifeSounds3.onKey(_l_var3);
         }
      }));
      var1.own(MixinListener_Y1.VIEW.subscribe(0, (var0, var1x, var2x, _l_var3) -> KnifePipeline3.level(var0, var1x, var2x)));
      var1.onFrame(var0 -> KnifePipeline3.frame());
      var1.own(MixinListener_Y1.HAND_COMPOSITE.subscribe(20, KnifePipeline3::composite));
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new KnifeHelper_G(this)));
      var1.own(KnifeSounds3::uninstall);
      var1.own(KnifePipeline3::releaseResources);
      var1.own(KnifePipeline2::releaseResources);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_YW.install(new dev.purxiy.loader.fabric.bridge.MixinListener_YW.e() {
         @Override
         public boolean replaces(class_1799 var1, class_1268 var2) {
            return dev.purxiy.features.knife.KnifeSounds3.replaces(var1, var2);
         }

         @Override
         public boolean inspect() {
            return dev.purxiy.features.knife.KnifeSounds3.inspect();
         }

         @Override
         public boolean slash() {
            return dev.purxiy.features.knife.KnifeSounds3.slash();
         }

         @Override
         public void onSwing() {
            dev.purxiy.features.knife.KnifeSounds3.onSwing();
         }

         @Override
         public void attackStarts() {
            dev.purxiy.features.knife.KnifeSounds3.attackStarts();
         }

         @Override
         public void attackSwings() {
            dev.purxiy.features.knife.KnifeSounds3.attackSwings();
         }

         @Override
         public void onAttack(class_1657 var1, class_1297 var2) {
            dev.purxiy.features.knife.KnifeSounds3.onAttack(var1, var2);
         }

         @Override
         public boolean mutes(class_6880<class_3414> var1, double var2, double var4, double var6) {
            return dev.purxiy.features.knife.KnifeSounds3.mutes(var1, var2, var4, var6);
         }

         @Override
         public boolean inspecting() {
            return dev.purxiy.features.knife.KnifeSounds3.inspecting();
         }
      }));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new KnifeHelper_U(this);
   }
   static {
      String[] var5 = new String[247];
      int var3 = 0;
      String var2 = "®¸H\u0013Ãé(g«Cª\u009ej=_\u0013 ò\u0018¿Aª\u009a\n\u0007O\u001fær\u0082h\u0004\u0019\u001c`=V\u0016\u001eû\u008av\u0083(\u007f¹û\u0014óÏÝ¾ïÍì?ä\u001e9÷¹\u0093ØÜÛ\u0004'\u001cüuäOn®«û Í\u0014Ì1é\u0011½%=µ:²\u008dÝáá\u0092\u0093\u008d\u0084\u008e~Ã{³ÿj\u001e\u000f\u0082T\u009c3\u0011Ò\u001aÈÛKEæ\u0003!ÛÐ\u001a\u0004Ý_Æ`s3J\tO \u00ad&\u008eP<\u0081V-ræWß \u001fe\u0011x)\u001fàïs\u0095\u0013\u0001\u0016\u0010þvþ²x\u0012\u0012uý\t\u008cbÛ\u0084\u0083©~\u0088ëbZ§\u0017\u008a\u00ad:\u0001I½-}.ÿ\u009fQ\\õ}\u0081A%\u0096\u0085\u0013\u0011Û\u0019\u0003ÔµBz¼ë%Æ¬Æ\u0014Zª\bà\u0092¦y_â¤Û\u0092\u0087bÓ\u0086\u008e½\u009fåÂ¬È'\u0011\u0005l¼VðÄ\f¾£\u0081.-\u0097òj\u0080'Ñ;$Çÿeûfô\u009cÄ=7x\u00100ì\u0014)Iµ5Wä«)¹\u009cµ'\u0092pR¶ÿïôôL$Lî\u0014ÙH°YL\u0085&o2Ò¨H¡Â¤DuÊïì1$¤0¬\u009a\u000eâòe\u0017¥0\u000fP\"©ö³[×ÉÁ8\u0094ðÛ\u0080á\tdë\u0014\u0083\t#\bý\u00ad\u001e7i9P¬¡ª\u0010:\u0004FÄê¿Î\u0089¿l¡\u0005w\u008cµ\u0092\u0017Â42)\u0087\u0011¥\u008d¦y\u009d÷=àp3\u009bY\u0014=ê\u0099\u0082&-68ÂÍÓé \u0093«\u00ad\u0083\u008a\u009eCg£|hnO\u008c\\]2)ò\nÂ+Õ\u008bI\u00146Í[ÿ\fºÓÍ²¿\u008c¨\u0091×é\u009b#,\u008d®,ÑO±¹l\u0099\"ì²¢¸F£\u0003ä|}Íò\u000b\u00015.YÊº\u0007q´:\u001d\u0001àÛ\u0093E\u0087\u0003OÛ\u001d:û`â\b\u0096\u008a\u0082\u000bþÎ\u0000/?\u000bòß\u007f:Nþò§©!íèI¹\u009b\u008c{\u008fîsõ'\n,àªøU\u0004\b\r\u0015~\u0017$\u0016é\u008co ý\u0084\r\u00983ÕÑ'>.L\u0095Ó\u001cÕ\\L´g\u0083RQ\u008b\u008bÈJa¾ù\u000fó\u0015Ú\u0010à\n\u0002ÀÂ0\u001b³ðÌ5\u0012k\rê§¡ÄfQ~\"\u0005 Âüá\u001d&Õª'Q.¡\u0095n\u001cb\\º´¹\u0084\u0083[àwý¬þ \u0013½à\u00033ñ\u0019\u001fy\u0010*\u001di>k3ä\u0095\u0001¶ê]\rñ\u000f\u0091>Äøv\np`Ï\u00ad@\u008ep&Û\u001c·wR\\ñ\u0083 ñ\u0086\u0016\u0095kúBÖÕ\u008c\b\u0099/©Î©6¶\u007f+´Ñ\u000b>«L%Ó\nÕ\u009eLìg\u008fX:\u009b[\u0092)\u000f\u0097¾¦Ù+\"÷À³¹GÅ\u0019e\u001eMé\u00906\u001b\u0014&R\u008e×Õ01V|d SòU°¸¢ÜÄ\u0087y²nã\u0001Å¢\f{\u0010\u0010#X\u0097\u000fíì Û\u0015\u008e¨*\nÎ±ôW\u00ad\u0000%\u001c\u0016\u009a¹ÝÑiÏþ0*äâ\u0001Xê\u0080\rJ\u000fæ>*ø«\rÁj¨Qôhß¸7®da²¸\u0015\u0097\u001e»\u0089Ü\u0094Úe½w\n\u008e<3ãûxµ\u0084æÊrö\u0091(\rë´Ã·¹W\u008eÑ©ÍàaÐØ¾©l=\u0093&ðìP',´\u0095\u0089_z~\u0082s\u008bÀQ¹©W5¤¹\u0083!t\u0002ë\u000bI.\u007f\u009fò°\u001d²íÚ½\b²ËÕJ\u0086\u0003\u008e\u008b%\u0010\f\u009f\u00859;w=@\b×÷Å\u0010ª¶\u009eFÏ)»xÅPì\u0004b\u008aÃ¢\u00973\u001eÍ>\u00023*\u0019Õ¾¾\u001d\\óÑÐ\u0095ÅD\u0087fâx\u0097\u009fî\u0012\u009f\u0003F¬q\u0017\u009aÜÇØx§F¾cr-»CîÕ½%ï\u0019`'Æo\u0088·¿Y(Ý:UU\u001eaS0\u008bD0=Ê\u001eÛwTaýÇØ\u0093°ì\u00adi:*£ØpÑ\u0085jêãò£¨Kû|Á®ùt\u0086µ¨AÀðÔê>ï|õ\u0091?°ÏUL93\fíLò\u000eX=;õ®\fÝ¯!Þ¸4\u0094?\u000b9|±\u0097\n\u0081kÈµ\u0007¶\u0005ï\u0091,¥À\u001eúâ¤²\u0012ZÖ0Tà^òÅ¤\u0093°\u0081\u000e\u0001½´·]&\u009c°H\u0000525Ï\u0088d\u0015F)\u0098\u007f½@hþ21S\u0098KÒÈã\"\u0004³U®f!h\u0096¶ÚÈÚ\u009bs;Ù\u008bÅôÙqÙ³¼¤\u0011r\u008f\u00adY\u0093N\u000bD\u00108\u00adÜ\u0099£+ô\u0087\u009d+\u008cÇ\füK\u00149Ø\u0089´î`ââIâ\b\u009d \n/9\u0012ò\u009a\u0092§öFeÀ²\u0099Ô\u001bÖÙ·o\u0093er\u0082+üÀ\u0002\u001c\u008a\b\u0001[\u008eÄ\u000enþ#ÍÐr\u008aR°\bK³6\"È»\u0016æ\u009cúÇKd*2\u001f÷4Ç¬ñG<-\u00128FÍCé2\u0093é\u00adË\u008a\u0097DL©H\u0094°©nÂ\u0018\u0080Ïä].\u0010Í\u001c8\u0001/hRá´¹÷Ø\u001c\u0086\u0004\u0002\u0006¦mF\u0006¨À[\u0007|ö\u008bø\u0014-MããçF$Uö\u0011Xq¹I!A\u001a¤_\u007f\u001fü%7iÊáóìc 0-6Þs ¥Q\u0084\u0016äàêÖC\u0006D\u0085C tå%Ðö\u0087Ú:Ð\u0017@L§V\u0002õ®¬a^¼×v¸\u0093¥-à«ã{ó\u0018\u0095dÙ'¥_@/æâAXâ\u0080\fJ/æ:*x«\u001aËb¸í®\u0086\u00ad'`<Às¼Ü,\u0093\u009bóñVst+HrJ_\u0099w)\u0017\u009f\u0006jÄ\u0016]C\u008a%-¹83Ííéç\u0093S\u00ad\u009c\u008a}C\u001b£óh\u009fO²\\\u009a2Ñò\u0002ÌØË%ô\u000f!ZÐ%;aú(\u0095\u008eâ\u008bòÞ\u0081-\u000fKóÝµ+ª\u0084\u0017ÑWöS\\Þ¤Tãa\u001bDÈu¢Z,K³ôrTÅÚâõóa\u0088\u0013ÿpKÅù¤ÞÖ\u0086h\u008fYÿÔú\u0002J\\\u0001Ï4¿Å\f7¿\u0012\\Ü0o83¶ûÒµÑæ`r£\u0091\u0082\r¾´i·ìW$ÑüÍJa\u0085Ø\u0014©9=9&¥ìÿ3e®\u0081\u0014 çþ\u009fÉ/\u008dy\u000bØJÊ\u0080Ü=+OZtODbØ\u0016µmi[\u0012\u0085P\u0004Á\u0010$ãÆ!j{\u0019aÜ5\t\"lå¼Nf\u0014ñc\u0016U\u008b££-\u0010\b\u009f\u00059+w?@H×ÿÅ\u0011\u00ad\u009c\u0094R3ó]\u0006\\\u0015Sn\u009eia\u0096$Ì\u0005\u001b\u0088*¢\u009b\"\u0081\u0096[Øÿ¡%\u0015µ?²-Ýõá\u0010\u0093Ý\u0084\u0084~\u0082{\u009bÿo\u001e¯\u0082@\u009c±\u0011\u0082\rßÖ\u0010½h\u001c²8¢&4\u009d\u001b·©}eõ\u0002\u0011\u009fÔÌt\u008b:º×K\u001b+\"Ð\u0088£\u0093ÀM\u0092Ì\u0006Æ\u009fQì'\u0000¢&×vSã²¶F£{\u0011^\u0007Ö\u009a¨Ùün¿g&§Ùq\b«BºÝ\u0080JÀ \u0099\u009d:ïõ\rð¹\u0084Ðª\r\u0080ãÚ·Ëê\u00981\u0012íß¹1¼vÍ`\u0016Ó4Eh½³\u0096·sOU\u0091]çs0\u009a¢áï4ã\u0007þÈ\u0094·\b>,\u0006\u0095¥H×\u001f&WX&?\\F½\u0004C$Ù|^¥ÊØØ\u0003B\u008c±\u001aÏg\u008fôÿ#Ý\u001fZ\u0015\u0011[´\u0012ª\u0082ih^+°¢\u008bP»\u0081'jJâ\u0096ªí»¯Ã>èÛü9Â\u0095\u0007æî#Øü\u000e\u0083\u008942Åøâ®\u008aìZ\u0094\u00999a\u001e±ÇüsÏ4W)5Ó\u0099\u0094&,åD\u001d1\u0098^ä\u001eD\u000f|E=\u0013¯|t\r¦è}Ø\u0082\u008fÎ\u00073%\u0014#·\b°JêÄ³\u001aRCd*\fP\u001c\u000eIJy\u0013\u0081ÍïOÂ\u0007JT\u0082\u001aL¢Ë\u0015Ìn O°×\u0082¹Ð\u008bS;ÁÂy¬É-\u0084Å\u0019ö\u0086\u0001\u00ad«\u001eJç,ûÞ\u0013\u0090b\u009b\u009am\u008c\u009a\u0090[¸ýLN\u0005Y¼Ä\u0007\u0084&E)5!l¯Ý¯\u0015Z}½\u0090Y\u0000\u009fËce\u008dîìoÂ¹VÈÁ\u0088ê0\u000eõÄ¡´©Ð3¿\u0092jV\u0087A rºá\u0088Ê.·ÐH;ÈÆ ãl\u008bX©ÇÁ\\\u008a0Y\u0018ª\u0081}y\u0015í÷Ä\t;\u0093o\\w rûÍÆ\u001aØÆÄ¥\u0013\u001f]ÇÎÿ\u0082\u0093\u001brê\u0098@ÌW\u0080ÂèÆ9\\\t1þê\u0084\u0000«\u008b·.\u0084Íy\u0001\u0080L\u00adÐYã ÖtÐSü¼\u0019\u0089´Kjæën\u001aÛ+Eºò\u0086-÷Q¿¾Q\u0006H©6\u001b\u008fþõ\u00155òüð0Áð\u0007ðõ \u009fÕR\u0003q\u0018ÙÖã\u0016\u0088f£w|ð\u000e\u009céÚ\u0089\u0093\u0090^ø©Îëâ\u0084æ,¿:K\u008e¡Ú2©À¨\u001cß\b«[ÛÄ¤n«#`Ú-\u009a\u0004ê»%\u0080qÈâíø\u000f¤é\u008a¼Ó¿3^£æàBê¢\u0098&\u0094\u0080ý\u0010\u0091+>;Zc\u0081ç`¦¢{\u008b\u0099NÝÛ\u000f°q\nÏ\u0003¤ÒË\u000ew>÷UzçîÍ/H84æ\u00adå\u009fµ!\f¼\u0080\u00833üxos\u0094!QW\u0007^Ï\u008cGùÒ\u0093+á\u0013¤\u0086ZÖÊÔ\u001eªàÙ\u0019\u00988T¿¹î;$\u0013¹#h£ëº\u0090§ýæ\u0010Îã9!\u001b\u001dgÓ²ð\b$6\u0017|É\u0001áÃ%y°²\u0012\u009cÉÃcÖÃ\u0005\u008e\u009f?áS÷úâ¾\u001e\u008aq\u000ezÏ°÷\u0099\u0089ØVsa\u0093\u0097\u0086\u000f_f\u00887p>\u0080Ù\u0082\u001bf¯(Qù&ÊäÄ\u0098R\u0098\u001aIí\u0086b&s*|ñD®\u00944ÐÇ¯4L\u0004=¯6\u0082ç\u0003\u000fdþ\u0081Bv& A\u0099,ù\u000eo\u009bCÜ·mÉC+Ü®\u000bÉ\u0080{QÚæâ^èô\u008có 'õ\u0083¡}©é%w\u0099s7¤mÄ÷6Q\u0019Ü\u001cu\u0091\u001aùÓ#\u009b&2q\u008a\u0097ÓFRGÒ\u00004\t-\u009e\u001e'&ºnÊÉ\u0093²\"\fê.\u00823o\u0088ÿ¥4$\u009ae\u0011í\u0097qK¬Ýª*8t^o®ò\u009aÃ\u00152I\u0083´t\\\u0005ÛúÕðeè\u0093ógÀÍÙ\u0018\u00828(ðÐÆÖ,~7tî\u0090\\\u0090£TÀº\u0083\u0097û´4j\u000b£ãP|$\u0005\u0093º\u0087Àµ&;#ú`\u0095\u0087âªòú\u0081©\u000fÛóÏµiªÌ\u0017ØW×SxÞ Gne#_\u0002ôl\u0003Ë$\u000fct²Ò\"\u0006Jìd\u00ad°Á.YG×»%`Ls\u0087Uá>Z/\u0018¿\u0083)e_\u009f;*R\u00ad×±0½Víd\u0012S´Ux¸»Üç\u0087\u001d²þä\u0080È\u001eæÌMÇ\u008f¬å\u0005ä\u0086\u0096¸4Ì;ù\u000e\u0017Hì>S\u000e¥ÒkÜ¥\u001c\u0010,&\u008a\u009aÌWSa:véaâÚcµ~\u0002\u0004Ð\u009cûÑ>\u008f\u000bHã½\\+\u000fè\u000fî\u0087ÂÜÅÝ\u000fÖÄ¨Â>\u0001a\u0094Ós©\u0002Íxò$ÒTÇ\u008e2Z\u0016\u0011l\u008dRGu\u0006¼t\\\u001e\u0097\"°\u0005£lÍ\u000f\rÅ5¸\u001e ú]Vy8\b,\u009c\u0081Y»{-Á\nç·Ã\u0018m½\u008cv0w=\u0096P\u0007Ò,®!g\u009fäí\u001d?\u008b¬ß\u000f3Ì§\u0089\u0091ËQ\u001eõ1Gü×®§c@ð/i>°ÃÜóË$×+%\u0093\u009b\u009cf-íd\u001c5¸Þà\u000eÄ\rl\u0005?\u001bï}|-§ì@U©\u0086ß²*\u0088~èu6Xô\u0096\u009a\u0018ØSAÄ\u0087G\u0006×.ï{Ü®:l|õxk×¡\u000e\u0090s©f+Mç\u0081±\u008es\u0017y¡>ä[\u0086\u0092jî.by\u0085ç»6¬\u0081\b4Ë\r)û\u008bÐ®ìêsHÐ(Û¤Â¯ \u0002Ñ\u0098öçzNôÁ\u0080¹\u0092\u001f\u000bY¯j@k\u009a{Puó\u0014Âáç\u00805Ø\u00ad6ï\u00ad`±Æ½\u0088í¿\u0012(´:xR±k÷ÌG¢\u0090£Ç¬4a\"\u009eÿÛáú¾w\u009eZ\u001bêO·\u008b'ÞÜdDP#¯TCsÒ\u0005õ\u008f¹j\u0010\u000ep&|\u009e¤\u008a2å¨IúÕAC\u0007hO\u0012góÆh\u0015C\nMãFÒ\bÏZ5ò$â»\u0088\bù\u0015p,[\u000b8o\u009b\u008a\u009f¸\n²u\u008dÄ&¾\u0001J$\u0083\u000f »ªØ\u008aínSßÞ0K\u001a\u0088\u0001L\u0092Ö\u0006Ô?\u0091vàïO\u000eïÞ²F\u00109_\u0085v´\u0004\u001dÐù´\u0090Iä\u0016r×ðÛßÚB`0ûÓ§¶\u0000r²õ^ J\u0096a\u0095\u0096£\u0081\u0087JËÑ½Wãþ÷\u0099µÏ;\u0017åÆ¼ö&Ã6åÂvÓ\u009e }«p\u00831\u009e4gM|µnô\u008c+]Ü)/\u001ao&¤\u0094uô±²«\u0010! Æ\u0004\u001d\u008cÌùì\u008cñ¿1\f\u0013ªQ Åè¦·\u0084\u00ad\u001aJ|4\u0095ô\u000ek4\u0085%\u0000\u0016\u009dÆyS\u007f0A©÷ÃÁ\u0096*f\u008e\\Íjû\fÊMà+¨[\u0081(°\u0085\r\u001b\u001eØ7)adÈI\u0000Fè·\u0013Í:\"UBa\u0014bÒ5whúì\u0007¿\u000b\u0089a.õÎ\u0095\u0017ç,è6\bñ\u0014è\u0004NNãþ&òíÃ¹²¼\u0006Ín\u0016\u00124}h½¹|§\u0093\u00150ã³°Ï\u0094M²5Ò+´\u0096ñÍ3$ *eH1\rì*Í\u001f\u0017L=\u007f\u0098\u0001\u0001\u0094ë\u0002a¡ni\u007fr»@\u0088\u0011\u0083¦=u\u0082Y?BäôzEòÈ7\u008bVìÎWRº\u0010ù\u00adàC#\u0086qn\u000f\f@83\u007f\u0091:ê\u008b©Õ\u0087\u0001ø>\u009eEûëÇÿÔæw%Î\u009chw+Æm\t4/\u0090ò\u008b$H²\u0094RXÁ[bÅãg\u008aÓ¿hCÆøÄþÚ\u009eî\u001fda8\b\u0093\u0001Ê\u0094`¸\u0005Å\t¤¾i\u0081dÖ1e\u00890éÝ ¿Þ|\u008bÕß\u0015$T»db2m\u0087\fIºQ ÿÌ3mÂ\u001fãëbüÎ·\u009aNÑå#Q\u009d\n\u008bð\u00958\u009a2ø\u009b\u0082w\u009ae\u0003öÎq\u0006Øÿõê\u0000|Á.\u0081þH(ÜÝWON[rcPí\u0088\u0095V\bÛR\u00880*\u009e\u0081¾d²\u0004V®;\u0017Ö\u007fÞ%PôP0¥ÙB\u0004¦\u0095j\u0093\u008cÓ(A}ßz#\u0083\u0090Ô !\u001c:\u0002Åhñ·á¢ÝÄë¸EíR²¼E;z¸Þ\u009ax÷-j\u001f$\u0098:\u008eC\u001bã3&ÈkÆ\u009bç\u009dî\u0007\u0016pÞï\u0099¼\u0086[ié\u0099\u0005¯;DV±Á?ê&_Òv^\u0004@ÐR´åIJ\u0016§Ð@Ñ\u0098&ò\u0086\u001fe/\u0015g\u0016ÃS\u000fK²\u009aSLF\u0014\u008e*z¿Òó\u0090õBäæ3\u0003\u0090_üù+ôõ\u0082_\u0012¶ð\u0089J?¶èGCÎ<Í\u0017áÄ6ò Ç¹\u0098*\u0016P_\u000e!Jt\u0013 ÍÛOD\u0007\u009aT\u0098\u001a\u000f¢£\tÆ~\u008cÁn=U²¶\u001e\u0092Ì\n¿K\u009d\u008f*L%7]\u008e6Õ\f1Ñ|\u0094 Mò\u0096°Ç¨ÙÔ\u009a#h\u001cúV\u0087\u0006\u0004d27NøH\u009d!ê\u0093\u0082\u009aÙÑA\r±\u0094\u0005òí6¤E\u0016Áä\u0010,É ¤\u0000^\u008b\u009b+ÝÊd¯³\u001bcÝMz\bö:¦°\u0001Îì-9\u0017\u009cê\u008dÜ3³#ß,Ô\f\u0007×RòIÊþÌ\u0001Ô\\â\u009d\u0085 \u0087\u00941ìLÚ\nh\u0002@\u008f\u0016cý\\\u0083ÿ^\u0080\u00956æ\u00adEf·Áø\u001258\u0000\u0093\u0092Ûc%|»Q)Å+\t¥\u001dóùo¤R\u0003\u008dõsV1\u0099ìëüLs\t)\u000fú\u000fÙ\u0092°´x\u0002;)%Þ\u007fFë\u0002ö\u0010\u0084¬?J\u0011vÌÜ-P5\u0016G\u0080©¥ù\r½\u0015\u009f-kM\u0003¢Ë©ÂÁ4ýq\"*\u008eÎ\u0081\u0083\u009eß\f\r¾OÂWy+\u008eÜêãª©\u008dùE\u009b\u001aÈK\u0007èb5\u0005\u0015~Ô=HÌ\u0003\rÚP\u001e³ë+Øn4\u0019|¾\u008b\u001dúó\u0005Ð\u000fÅ\u0017\u0087\få?\u009d&\u0012}y×Ø/Ã)\u008c\u0081#\u008blo\fo©¤\u008fK¥\u0088$A¤\u0010nøÂé:\u0092Óè7ÍË4\u00ad³º>]\u001aA\u0094.ÿúÔ<oY\u0005WÏé\u0086ÀÕí\nbF×þÄ\u0098#H\u001f\u0087\u0005'K\u009aiLô\u0082µ\u009eã\u001dh\u0010\u00185\u0016p\u0005\u0001(Æ\u001bY\u0006ñòÖ÷X\u0004'!\r¹¥ý?ï½S\u0018µõ\u0089P#¾¯Gé\t\u007f`ZÀò\u009aêhÈê°Ð_i:\u0080.?\\2}\u00862Ô\u008c\u0011Áx\u0096 \râ\u009e²ÆèùÜ\u009e\"è<êR\u0085\u0086Dt:5O¸h\u0095%ì\u0016£\u009f.T\bf\u0085\u0099&Dà\u00882% \u0081\u00994ù\roûCÐ·ìÉs+Ú®ËÉ\u0098{RÚ\u0086âRèt\u0089Í±9/\u008c\u0018*÷&<Ê\u001a]\u0089 a^\u0082d\u008fzÎ¡Ë\u0080²\u0080Jñ\u000b\u007fÔ##æÐã\u0090\u0019F|\u0097\u0007íÌ ß2çÙa?æl\u008c×?U8\\8e\u0012\u0012c\u0083ÍÉ\u0082A§ý,sqÊ\u009câ\u009bBòÊv\u001fzÓÔË\u0012yl³È\u0082\u0017\u000bÓþ,D£\u0015ph\u0085]ê\u0005ò\u007f¨Ðû\bËÊéEÜêÆï\u0087©þÊÐÈD?Üó\u00108Aü§¡\u0003\u009f\u009dHG9(q\u0098*ÙÎk\u0083Ãß§\rËOlW¬+4Ü½ã@©Ðùî\u009boÈå\u0007=b\u008f\u0012C|5Õ\u0001wÌjÌÛ\u009f\\µÀJ\u0095§0Ð\u00064\u001e\u0094öM£\"ß{ß\u0000ý\u0001û\u0002XÓu\u001cóÕöùòd]-;s\u001dÁp.ÉF¤Ì^\u0012\u009b\u0018Ý¬dc³\u0082cîM\u001c\b::?°2Î\u008a-õ\u0017\u0005ê¾ÜU³äÂ§ÖEð¾Î\u008aÿ4*/Ux®Å^è\u0091³\u009d©E\nFS|¡\u001f(\u0002G\u001dZü\u001f\u0091\u001c7\u001bó\u007f6«É-\u001f¯\u0088\u0013©ßU\u0006Ù³÷ß|\u0001\u001agØ3fíg\u0082È5\u001eý¯ôõ\u0017hüÓ£C]±\u0014\u0012\u0006l&\u0006Ë]}a$|Þ!tûx@á\u001a\u0088\u0088\u0081\rÑã{É£\u0080ö¤á\u001eY\u008a{°\b\t\f¼Ç3\u0088Í\u008c½[<;ÝÉ\u0014ætã`i²\f\u0097 K?\u0011\u0010÷Ú2¯âGçàâ\u009dÞ\u009b\u009eÚ\u009btúb\n¸,Y×\u001aêÓïr\u0004\u00adhÿ\u0096%Ê\u0099Ä7Rm\u001a÷íQbÜsu|\u001aDÓ\u0094\u009bÐ.¨\u009aA]×¡uÇA\u009fÆXg°\u0018\u000b\u008eßiãÁ\u0005Á\u0005\f{ë\u0002q$\u0006,Ãòóqñ&r¯Óñ°µFìf2\u0013°]ø¹«üå\u0083]2öô\u0081Ê>¦ÍEJ\u0084\u0005ÏZæ\u0004AÆ\u0004\u009eå\u0017á\u0005Èmñ\u0014¼*Ô\u0097\u0007ö*U\u0015ð\f±^Àôö\u008cjZÝWZ¨\u0016§\u009d ½ë®ïQ°\u008b3\u0086\t¹\"\u0089¢¨éu\u000e~\u0082Ûs÷p\u0014s£\u000b\u0080}|þ*Dí\u0015¹h¼]Í\u0005\u0016\u007f4Ðh\b¹Ê§E\u0015êÿï ©\u001aÊZËÏ4X£ü\u001bö`aê\u0094àò%Càõ\u0018t\u0088ÞKuÆq.\u0011+0ÑÍª¥´ö×k6ÔD.°W\u008e¸ï\u009bVíqI;\u0017ê\u007fY% ôN0fÙ:\u0004©\u0095\u008b\u0093°Ó¯A\u008dßd#@\u0090¬ .\u001cÛ\u0002ùhv·\u0011¢ÃÄ(¸=í]²]4\u0004\u0012:³\u0002Ïh¤¨\u009f'H«\u0094qX¥[îÅrg¸Óùh\u008bÆáÄÝÚúî\u0093dð8%\u0092Cûå6Ï\u0014T\u0088¥\u0088\u000fÒ²²ïÔF·µÎ\u0096>\"\u0084*A\u0006\u009br Å+75ÓQç.6N\u0096\u0093|ÝPM5G³VW\u000bKØRc½¹oû\u0019Û\u0091À:\u0006ÆBð\u0006ªûÛÎQÏ\u008b§\u0011ôl\u0081\u009a&Wâ\u008f$ÒcÇh2\u0086\u0016\u008alþR)uË¼Í\\)\u0097Ä°Ù£÷Í|\r·=m\u0016\u009dû\u0099vá\u000b^õyÙ\u0013ØHãÑb:9RF×Ì0\u0012V\u0018d¬ScU\u0082¿îÖ\u001c{:T?}2w\u008a\u001aõñ\u00056¾GUÀã±¹\u001b£ý\u0082U\u0095Ø5_Éë\u0017á§ÈúBn×&5Ä;\u009c\u00ad\u0018åY\u0012\u0084\u009df\u008c\"\u0083ð»\u008ek0/GP$³\u0006ÂàÄ\u0098\u0015ýQÚ5\u0014;Ä\tÒ\u0090¡ü²\u0093Ý\u0004Õ&pÇ\u0093ü¸\u0014GØF´\u0017`Ýâ©èþ\u008dÃP:Wõµê¸¢\u001cÅQ\u0099yÀ+\u0007h}K:ï3`bÆÇ\u0088¢¿û(\u0089:ßREkiÌ\u0094¢ê£\u0088¬Ýa\u001f\u009eXÛ\u0015ú wMZaê\u0003¹`,®\bÁÞü3-n\u008bWZv¤M-+KöôÚTÐÚ@õ§a\u0002\u0013®paÅ¼¤vÖ\u0093h-Y«Ôp\u0002\u001b\\+Ïfºr\rÿuÆçÑ.-ê E- ÜÞ)âN\u0085+\u0001_?1\u00ad&\\\u0098Ìr¦ñÈß\u008a¸+\u0080ê\u0093»Ø¥AÑÛ\"Q&Û\u0004Ió\u00191®ð\u0005\u0010:\",ù~ªâ/\u0001pyáÀ\u0089MÂÔ&ü\u0099%Gmu©d¾Ü\u008d5\u001ey5\u0010H\u0010½É'%[¬¢(!ÄW~\u0019\u001e]¥ö\u0093Loö\u008f\u001eí¥ °Î\u009d\u0089é\u009f\u0092,¤ºzAýwëà\u0082\u001aÌ \u0016ìM!\u0015\u0080=\nµ\\\u00801YÂ¥Fcç\u0010xB\u001d\u0080êÈÓ\u0007\u00adÏ Ð}Ð\u001d#\u0006?Ù\u0080jcP\u0006\u0011\u008a]\u0094*³\t`\u0084¯\"sÁÏ\u009aÂ&\u0095)/!/¯µ¯\u0018ZÜ½¤Y\u0086\u009f\u001bc\u007f\u008d\u00adì\u0007Â´ViÀ¼ë»1(ß\u001a×Þ¼\b\u0095\u001fÄØB\u0007Dý3×ÿgû&ô\u0094Ä<7X\u00104ì\u0093#S¥Ë\rBÙ¿î/\u0011\u0011\u0086\u0090k\u001asÂìpÔºRöe:¬\\7\u0006ò\u001f\u009a\u000bái3\u009ewNê\u0003Ö0\u0080¨¿Ê\u0001fÎÙg\u001a-â\u001cgû\u001bª»\u0099\u0083\u0097ÂIP7\u008bdYÅ\u0091zg6jf¹¡yf\u001eÜS)b+\u0007¬}\u0091e¹üm1\u0002ù¶\u00008\u0012³\u0089æ-=çúN\u0000\u009d\u000eLÄ\u0011\u008d>ù\u0083<39<\u0096Pë tÖ\"to\u0013é¨¶E\u008c\u0006>\u001f1ÜÈ\u008d«î!ÓÛpôñ`ÿ\u0091CÅ´O'\tÔ\u009e\r\u001d\u0017/ ø\u00181um³N)_%\u0090ü\u008f\u009b;ø7EH\u0007Ö\u0016å,®1\u001e¶ß7¹§\u00828é\u0085\u0089\u0098¾\u008b?\u001fïHc²\u0098&¸ø\u008a\u001b\u009bè#GÊG\u0086\u001eï-ï\u00116²Ú·\u0019·\u0096:kÅÙ\u0087±\u0095\u007fâ\u000e9ÞhFK&äv\u0001ÊêÒ\r\u0000\u000f¯>\u0003ø\u008e\rej<Qfh\u008d¸}®-a\u008a½.\u0096\u009f!õ;ñúx,\u009cg\u000eè\u000b\u00961\u0088\u0088¾Î!æÊÎí\u0012-^D\u0089Õ\u0083å$²{S÷\u007fâ§\u0018àE_SdTy!\u0090\u009fæ7é\u0084 \u0094Þ\u0019\u008byß\u0080$æ»2bømÞ\fbº4 SÌ¦mp\u001fµë¨ü\u0097·±N´å\u008fQ\b\n9\u0081ÀPUb³Ïô\u0090¸:\u0004ó\u0014\u001e\u0018\n\u00170\n¿ÃLGó\u009eü4ßÄf\u009c\u0006\u0018\u0090Y¼\u0084Hf6\"Óú[\u009eÊjb5»s¯¢\u0001ð\u0092¥ZªÊ×q³\u009d¨ÅçjæD\u000eWPg©H\u0017\u009dX<`À\u0091\u001cø\bO[GÄ7nÙ#.Úä\u009a=ê\u009c%dqTâ~ø}¤§\u008auÓ\u00864j \u001d\u0004¼mÜ8V»\u0011Ù\u0002ëÀ[}Ex¥\u0095Ï¥-\b\u009b¼\u001f°mÂ\r \u0006Y®h\u0084~\u008d/\u001e\u0086^Ô\u0001\u0011px  ËâF²Ýè\u009aÜò\"e<[R³\u0086\u0082tâ5T¸\u000b\u0095Ië\u0093³3Ã@ê\u001e^Ù2\u00816Ï@d\fF\n\u0098\u001b½Ìho2\u0003SÞK\u001aÈú\"'³1®ê!ù\u0096\u0084Ú\u008eÚSs3Ô¨Û ]\u0086½¢®ë\n¡ê\u0091m\u0084T*\b(ÐöJ,W©\u0087#:?¾=\u0015p÷ñ\u009dßm\u009bÜÞ!\u000b:Ps\u001a\u000bß1\u0002ä|Q\u00adôsk\u0081\u0091.Ë<ü=\u0002£\u008aÿ\u0001¥\u008e\u001b\u000e\u0095þ\\Ê5xg®UîÒ*\u008f\u009d=G\u0003ZÛCeé.\u0015\u008d\u0015]\\.ê*¿ØpÉ\u0088ß¼\u0018?%\u0082\u008a\u0087\\jðZÊ+®ÀH\u001cÃ\b([«Äªnj#XÚ*\u009aäê§%\u0003q¸âãøÎ¤Ñ\u008a»Ó_<_·pG\u0086èþ%\u001f)~!\u0005¯ð¯°ZÉ½\u0006YÒ\u009f\u0091c.\u008d\u0087ìBÂ\u001cV|Ä\u0000ïë\u009a\u0017ø]¤_5'FyÌå\u0012ì\u00183¬¹c\b\u0082\u0014î£\u001cÕ:\u0081?Ç2 \u008aðõ¬\u0005\u009d¾2Unäwº¾GÈ\u0005R5\u0087\u001a+íEm(\u008b`2\u0016h_\t!ªt\u000f NÛ?D\t\u009d\u009f\u00922óÿE\u0087_%3h\u0092©à\u008e\u0014Ï\u0003{H#³\t\"5Ïà²àÛòùz?a7×ág8&\u008c\u0094Ë<ÖX,4k\u0093ÓS»ËÎB¡¿á/ð\u0011º\u0090ì\u001a\u0083Âòp\u0007¹?ßny·\u0018oGÝÎ\u0093Ñ££zbXÕ\u000b\u009fåg\u00137NÞ®[§h&\u0088¶\u008cÒ[Ñ;`É£æ\u0082ã¾ii\fì $?ü\u0010JÚ\u0085¯\u0014G-é)\u008f5 (\u0080¿9ø\u0001\u0082$\u009a\u000f\u0003»ÎØ\u0006íÿSêÔ|[.Òþ\"(\u0091ÝþO{[Ôc\u0084í\u0012\u0095\u001c\u0000½]í\fpm\u008aøÇhÜ\rµ=óSp1?¹%ÔßQ\"\u0096÷\u007fæD,\u0086Í\u0007s\u001f\u000b\ny8U¡mÞ]÷âPÎÔ\u009c|ä\u0005.¹¹³\né\u0091ÆÜ^\u0097J\u0093v\u009e\tí³@ Aâ\u0095ã\u001d&Xò\u0096Z\u0018ÀSBÄçG\n×¯èAÖ¸Æö\u009a\u0083á/hëòwÏ\u001dÕïå\u0005£\u00adéó,þ\u007fBë\u0082ö\u0000\u0084®?\n\u0011~ÌÚ'z%î\u001dæÛ+®½\u0019C\u0087ÚKSwëlUÄ\u0010ZW2\u001då\u0011´\u001a:\u009a\u0098.\u0098n,éê;\\#©_¡\u0006¿\u0011ê\u009a\u001eJÀ\u0093ü\u0001\n\u0016Ö\u0094\u0080\u008fW¡Ö\u001bÇ&\u009cz\u000eK\u000bâ1\u0006\u0088oÎ\u001bæ\u008dÎ\u0005\u00120^ç\u0089½\u0084{)í\u0091\u0092®8XéøZ\u0000F\u009d\u008e,\f«\u001cqI¥yî\u0081rï¸ÂùJ\u008b\u0082áLÝËæË\u0083-~ZÊÓLfÁ\u0088,WÆ\u0011W\u001c\u001d(^¾?\n\u00905tLðUJ\náM2\u0091\u0098¯\u0017?i·wXAÔÞ¥5¡\u0018\u0015Â\u0003á[D\u009c]Kg\u009dH\u0001²(H\u0084\u008b¸=\u00adÊá<´\u0087¸lRyDt¹\u0011&ï\u008c`\u0095Æ9\u0088}¿\u0000(ö:0U²aÆ09Df=\u0000\u001e\u0082wo\u007f\u0080ÞI:OXÅ\u0096þ&Qá·8<\u008c×ËTÖU,\u0095k Ùß«ç\u0094¾Ób¶õT\n¥ÐÃ;+\u0094c\u008d#,\"'\u008bòìZWÀºBùçà\n#¯vA\u0005¸¼öÕ\u009f\u000f?Xe¿\u0097b\u0015å/õ\u0096m\u007f\u0086ÀI\u001en¹P3ÀíHç§S+\u009cZ}]\u001dô÷\u0090\u0001\f¾ô\u000fÜÝá\u0083\u0098ï\u0005\u0096Â'Ï¡,+³ørÕÅêâóó¡\u0088\u000bÿsK¥ù¨ÞW\u0086X\u008f_ÿ\u0014ð\u0013@D\\\u009c\u0000ÕCAç\u0016\bi\u009f\u0096\u00079ÕV'Î.R\u0095\u0010\u001c\u00ad\\C´\u0086\u0083nQ\f\u008b8J\u007f¾:\u000f\u008b\u0015Õ\u0010\u0001\n>ÀE0ï¼ìÄnâöÄ\u001aõ\u0017Ûj{có)\u008a+\nTÞ1aÀÁä<ÀÒ\u007f3Ó¿0TÈÕä¦0¿L9f\u00946¼Él\f¦ ?«Õ,ahiÚA\u009cÛ\\e\u0019\u0084\u001aH\\\u001e%e`1\bì\u008aÍ\u000b\u0017Î=/\u0098\u000b\u0001Õë*a¤nÉ\u007ff»Â\u0088R\u009e¹<Ph¡\u0093\u008f\u0086/m\u0097\t~y\u00adúhÑ¹¯À\u0081\u0096.@ä?q:\u009cóö\u0097Æ\u0085¥Å\u008a\u00883Í\u0095ì¥á¬y{D-FE3\u0098\u0011\u0093\nìÀBöÎ\u00adXD4d2ë\u0096&\u008fÿ`=\u0010×JF\u008e\u009d\u001eë\u0007ÿWµ§yê½b\u0087gÁ0æ¼7¤À\u008d\u0006oª\u0005ñ¡QúG¤\u0091åÔ\u0086676Åw%ênÖ\u009d\u0080\u001d¿|\u0001°Î\u0003gA-\u0089\u001c\nû¶ª\u000e\u00995\u0097\u0014I\u008a7Ðd2Áø}Ù¸x\u0006ß-â\u001a\u0083\u009fÛVK|\u00905\u000b*\u009fê\u0002?Ì4=È+\u0019\u001e²OËí³6&\u009cj<\u0092qmÀ§\u00ad8\f\u00855\u0088)\u0093Ù!ä=p\u0003\u0091%ã\u0088á\u0015ö)\u008e\u007f\u007f@0þ915\u0092mÂ±¹tv;\u0002ÞÂofy\u008f¯qï\u0085c\u000b\u0098*ÍÑ$>NL\u0099Ó\u009dÕlL²gDXC\u009bt\u0092Ì\u000f+¾1ÙÙ>£Òh\u0012IMq\u008f$\u0099bèñ}+\u0000é¹\u0012à\u0099µ9\u00adÎk¼\u000e¾<v8\u0085ô¸\u0080¹'·¾\u009dâ\u0018:i\u001fÜ\fV\u000f\u0014:q_\u001f\u0097wò+@w\u0090\n\u008f\u0006\u001eº?ØA¤R2\u008d¬L¡e\u0080\u0001ï\u008f\u0012}è¿Ypq\u008eðÚ\u007f¢Ll©jÆ\bË\u001e+°i\u008b)»®'\u008fJ^\u0096=íI¯\u009d>#Û\u00859í\u0095âæR#Eõö\u0098\u008a\u0007Í£\u0007.Q\u0013\u0013ikÿ\rCìÖzàX¶I\u008câ\u0001@Á*FÖUÞ`P\\P%¥{BP¦\u0018`È\u009c\u0005râ\u0013î=\u0089©Î:H\u0019/wñ~féÆV>rz.$ Ú\fb\u00895û\u0014Fî\u000e\u009d\u0080w\u0093WGûË\u0004Õ4+`\u0012\u0086¼Øa¢È\u0006Ð\u0090\"õ!º\u00adû\u0081\u0019\u0095V7\u0094iÓ\u009c\u0007êÜ¥â\u0083Üã \u001e¹Và\r2 OF8_B0h \u0090\u0010Ø\u0089KkÇÂ'®Û;nÙìú<æ¼¤`AÔän8\u007f¼ç\u0089}³\u0087/G:\u0000Î\u0082£gí¨\u008d3\u0099";
      int var4 = "®¸H\u0013Ãé(g«Cª\u009ej=_\u0013 ò\u0018¿Aª\u009a\n\u0007O\u001fær\u0082h\u0004\u0019\u001c`=V\u0016\u001eû\u008av\u0083(\u007f¹û\u0014óÏÝ¾ïÍì?ä\u001e9÷¹\u0093ØÜÛ\u0004'\u001cüuäOn®«û Í\u0014Ì1é\u0011½%=µ:²\u008dÝáá\u0092\u0093\u008d\u0084\u008e~Ã{³ÿj\u001e\u000f\u0082T\u009c3\u0011Ò\u001aÈÛKEæ\u0003!ÛÐ\u001a\u0004Ý_Æ`s3J\tO \u00ad&\u008eP<\u0081V-ræWß \u001fe\u0011x)\u001fàïs\u0095\u0013\u0001\u0016\u0010þvþ²x\u0012\u0012uý\t\u008cbÛ\u0084\u0083©~\u0088ëbZ§\u0017\u008a\u00ad:\u0001I½-}.ÿ\u009fQ\\õ}\u0081A%\u0096\u0085\u0013\u0011Û\u0019\u0003ÔµBz¼ë%Æ¬Æ\u0014Zª\bà\u0092¦y_â¤Û\u0092\u0087bÓ\u0086\u008e½\u009fåÂ¬È'\u0011\u0005l¼VðÄ\f¾£\u0081.-\u0097òj\u0080'Ñ;$Çÿeûfô\u009cÄ=7x\u00100ì\u0014)Iµ5Wä«)¹\u009cµ'\u0092pR¶ÿïôôL$Lî\u0014ÙH°YL\u0085&o2Ò¨H¡Â¤DuÊïì1$¤0¬\u009a\u000eâòe\u0017¥0\u000fP\"©ö³[×ÉÁ8\u0094ðÛ\u0080á\tdë\u0014\u0083\t#\bý\u00ad\u001e7i9P¬¡ª\u0010:\u0004FÄê¿Î\u0089¿l¡\u0005w\u008cµ\u0092\u0017Â42)\u0087\u0011¥\u008d¦y\u009d÷=àp3\u009bY\u0014=ê\u0099\u0082&-68ÂÍÓé \u0093«\u00ad\u0083\u008a\u009eCg£|hnO\u008c\\]2)ò\nÂ+Õ\u008bI\u00146Í[ÿ\fºÓÍ²¿\u008c¨\u0091×é\u009b#,\u008d®,ÑO±¹l\u0099\"ì²¢¸F£\u0003ä|}Íò\u000b\u00015.YÊº\u0007q´:\u001d\u0001àÛ\u0093E\u0087\u0003OÛ\u001d:û`â\b\u0096\u008a\u0082\u000bþÎ\u0000/?\u000bòß\u007f:Nþò§©!íèI¹\u009b\u008c{\u008fîsõ'\n,àªøU\u0004\b\r\u0015~\u0017$\u0016é\u008co ý\u0084\r\u00983ÕÑ'>.L\u0095Ó\u001cÕ\\L´g\u0083RQ\u008b\u008bÈJa¾ù\u000fó\u0015Ú\u0010à\n\u0002ÀÂ0\u001b³ðÌ5\u0012k\rê§¡ÄfQ~\"\u0005 Âüá\u001d&Õª'Q.¡\u0095n\u001cb\\º´¹\u0084\u0083[àwý¬þ \u0013½à\u00033ñ\u0019\u001fy\u0010*\u001di>k3ä\u0095\u0001¶ê]\rñ\u000f\u0091>Äøv\np`Ï\u00ad@\u008ep&Û\u001c·wR\\ñ\u0083 ñ\u0086\u0016\u0095kúBÖÕ\u008c\b\u0099/©Î©6¶\u007f+´Ñ\u000b>«L%Ó\nÕ\u009eLìg\u008fX:\u009b[\u0092)\u000f\u0097¾¦Ù+\"÷À³¹GÅ\u0019e\u001eMé\u00906\u001b\u0014&R\u008e×Õ01V|d SòU°¸¢ÜÄ\u0087y²nã\u0001Å¢\f{\u0010\u0010#X\u0097\u000fíì Û\u0015\u008e¨*\nÎ±ôW\u00ad\u0000%\u001c\u0016\u009a¹ÝÑiÏþ0*äâ\u0001Xê\u0080\rJ\u000fæ>*ø«\rÁj¨Qôhß¸7®da²¸\u0015\u0097\u001e»\u0089Ü\u0094Úe½w\n\u008e<3ãûxµ\u0084æÊrö\u0091(\rë´Ã·¹W\u008eÑ©ÍàaÐØ¾©l=\u0093&ðìP',´\u0095\u0089_z~\u0082s\u008bÀQ¹©W5¤¹\u0083!t\u0002ë\u000bI.\u007f\u009fò°\u001d²íÚ½\b²ËÕJ\u0086\u0003\u008e\u008b%\u0010\f\u009f\u00859;w=@\b×÷Å\u0010ª¶\u009eFÏ)»xÅPì\u0004b\u008aÃ¢\u00973\u001eÍ>\u00023*\u0019Õ¾¾\u001d\\óÑÐ\u0095ÅD\u0087fâx\u0097\u009fî\u0012\u009f\u0003F¬q\u0017\u009aÜÇØx§F¾cr-»CîÕ½%ï\u0019`'Æo\u0088·¿Y(Ý:UU\u001eaS0\u008bD0=Ê\u001eÛwTaýÇØ\u0093°ì\u00adi:*£ØpÑ\u0085jêãò£¨Kû|Á®ùt\u0086µ¨AÀðÔê>ï|õ\u0091?°ÏUL93\fíLò\u000eX=;õ®\fÝ¯!Þ¸4\u0094?\u000b9|±\u0097\n\u0081kÈµ\u0007¶\u0005ï\u0091,¥À\u001eúâ¤²\u0012ZÖ0Tà^òÅ¤\u0093°\u0081\u000e\u0001½´·]&\u009c°H\u0000525Ï\u0088d\u0015F)\u0098\u007f½@hþ21S\u0098KÒÈã\"\u0004³U®f!h\u0096¶ÚÈÚ\u009bs;Ù\u008bÅôÙqÙ³¼¤\u0011r\u008f\u00adY\u0093N\u000bD\u00108\u00adÜ\u0099£+ô\u0087\u009d+\u008cÇ\füK\u00149Ø\u0089´î`ââIâ\b\u009d \n/9\u0012ò\u009a\u0092§öFeÀ²\u0099Ô\u001bÖÙ·o\u0093er\u0082+üÀ\u0002\u001c\u008a\b\u0001[\u008eÄ\u000enþ#ÍÐr\u008aR°\bK³6\"È»\u0016æ\u009cúÇKd*2\u001f÷4Ç¬ñG<-\u00128FÍCé2\u0093é\u00adË\u008a\u0097DL©H\u0094°©nÂ\u0018\u0080Ïä].\u0010Í\u001c8\u0001/hRá´¹÷Ø\u001c\u0086\u0004\u0002\u0006¦mF\u0006¨À[\u0007|ö\u008bø\u0014-MããçF$Uö\u0011Xq¹I!A\u001a¤_\u007f\u001fü%7iÊáóìc 0-6Þs ¥Q\u0084\u0016äàêÖC\u0006D\u0085C tå%Ðö\u0087Ú:Ð\u0017@L§V\u0002õ®¬a^¼×v¸\u0093¥-à«ã{ó\u0018\u0095dÙ'¥_@/æâAXâ\u0080\fJ/æ:*x«\u001aËb¸í®\u0086\u00ad'`<Às¼Ü,\u0093\u009bóñVst+HrJ_\u0099w)\u0017\u009f\u0006jÄ\u0016]C\u008a%-¹83Ííéç\u0093S\u00ad\u009c\u008a}C\u001b£óh\u009fO²\\\u009a2Ñò\u0002ÌØË%ô\u000f!ZÐ%;aú(\u0095\u008eâ\u008bòÞ\u0081-\u000fKóÝµ+ª\u0084\u0017ÑWöS\\Þ¤Tãa\u001bDÈu¢Z,K³ôrTÅÚâõóa\u0088\u0013ÿpKÅù¤ÞÖ\u0086h\u008fYÿÔú\u0002J\\\u0001Ï4¿Å\f7¿\u0012\\Ü0o83¶ûÒµÑæ`r£\u0091\u0082\r¾´i·ìW$ÑüÍJa\u0085Ø\u0014©9=9&¥ìÿ3e®\u0081\u0014 çþ\u009fÉ/\u008dy\u000bØJÊ\u0080Ü=+OZtODbØ\u0016µmi[\u0012\u0085P\u0004Á\u0010$ãÆ!j{\u0019aÜ5\t\"lå¼Nf\u0014ñc\u0016U\u008b££-\u0010\b\u009f\u00059+w?@H×ÿÅ\u0011\u00ad\u009c\u0094R3ó]\u0006\\\u0015Sn\u009eia\u0096$Ì\u0005\u001b\u0088*¢\u009b\"\u0081\u0096[Øÿ¡%\u0015µ?²-Ýõá\u0010\u0093Ý\u0084\u0084~\u0082{\u009bÿo\u001e¯\u0082@\u009c±\u0011\u0082\rßÖ\u0010½h\u001c²8¢&4\u009d\u001b·©}eõ\u0002\u0011\u009fÔÌt\u008b:º×K\u001b+\"Ð\u0088£\u0093ÀM\u0092Ì\u0006Æ\u009fQì'\u0000¢&×vSã²¶F£{\u0011^\u0007Ö\u009a¨Ùün¿g&§Ùq\b«BºÝ\u0080JÀ \u0099\u009d:ïõ\rð¹\u0084Ðª\r\u0080ãÚ·Ëê\u00981\u0012íß¹1¼vÍ`\u0016Ó4Eh½³\u0096·sOU\u0091]çs0\u009a¢áï4ã\u0007þÈ\u0094·\b>,\u0006\u0095¥H×\u001f&WX&?\\F½\u0004C$Ù|^¥ÊØØ\u0003B\u008c±\u001aÏg\u008fôÿ#Ý\u001fZ\u0015\u0011[´\u0012ª\u0082ih^+°¢\u008bP»\u0081'jJâ\u0096ªí»¯Ã>èÛü9Â\u0095\u0007æî#Øü\u000e\u0083\u008942Åøâ®\u008aìZ\u0094\u00999a\u001e±ÇüsÏ4W)5Ó\u0099\u0094&,åD\u001d1\u0098^ä\u001eD\u000f|E=\u0013¯|t\r¦è}Ø\u0082\u008fÎ\u00073%\u0014#·\b°JêÄ³\u001aRCd*\fP\u001c\u000eIJy\u0013\u0081ÍïOÂ\u0007JT\u0082\u001aL¢Ë\u0015Ìn O°×\u0082¹Ð\u008bS;ÁÂy¬É-\u0084Å\u0019ö\u0086\u0001\u00ad«\u001eJç,ûÞ\u0013\u0090b\u009b\u009am\u008c\u009a\u0090[¸ýLN\u0005Y¼Ä\u0007\u0084&E)5!l¯Ý¯\u0015Z}½\u0090Y\u0000\u009fËce\u008dîìoÂ¹VÈÁ\u0088ê0\u000eõÄ¡´©Ð3¿\u0092jV\u0087A rºá\u0088Ê.·ÐH;ÈÆ ãl\u008bX©ÇÁ\\\u008a0Y\u0018ª\u0081}y\u0015í÷Ä\t;\u0093o\\w rûÍÆ\u001aØÆÄ¥\u0013\u001f]ÇÎÿ\u0082\u0093\u001brê\u0098@ÌW\u0080ÂèÆ9\\\t1þê\u0084\u0000«\u008b·.\u0084Íy\u0001\u0080L\u00adÐYã ÖtÐSü¼\u0019\u0089´Kjæën\u001aÛ+Eºò\u0086-÷Q¿¾Q\u0006H©6\u001b\u008fþõ\u00155òüð0Áð\u0007ðõ \u009fÕR\u0003q\u0018ÙÖã\u0016\u0088f£w|ð\u000e\u009céÚ\u0089\u0093\u0090^ø©Îëâ\u0084æ,¿:K\u008e¡Ú2©À¨\u001cß\b«[ÛÄ¤n«#`Ú-\u009a\u0004ê»%\u0080qÈâíø\u000f¤é\u008a¼Ó¿3^£æàBê¢\u0098&\u0094\u0080ý\u0010\u0091+>;Zc\u0081ç`¦¢{\u008b\u0099NÝÛ\u000f°q\nÏ\u0003¤ÒË\u000ew>÷UzçîÍ/H84æ\u00adå\u009fµ!\f¼\u0080\u00833üxos\u0094!QW\u0007^Ï\u008cGùÒ\u0093+á\u0013¤\u0086ZÖÊÔ\u001eªàÙ\u0019\u00988T¿¹î;$\u0013¹#h£ëº\u0090§ýæ\u0010Îã9!\u001b\u001dgÓ²ð\b$6\u0017|É\u0001áÃ%y°²\u0012\u009cÉÃcÖÃ\u0005\u008e\u009f?áS÷úâ¾\u001e\u008aq\u000ezÏ°÷\u0099\u0089ØVsa\u0093\u0097\u0086\u000f_f\u00887p>\u0080Ù\u0082\u001bf¯(Qù&ÊäÄ\u0098R\u0098\u001aIí\u0086b&s*|ñD®\u00944ÐÇ¯4L\u0004=¯6\u0082ç\u0003\u000fdþ\u0081Bv& A\u0099,ù\u000eo\u009bCÜ·mÉC+Ü®\u000bÉ\u0080{QÚæâ^èô\u008có 'õ\u0083¡}©é%w\u0099s7¤mÄ÷6Q\u0019Ü\u001cu\u0091\u001aùÓ#\u009b&2q\u008a\u0097ÓFRGÒ\u00004\t-\u009e\u001e'&ºnÊÉ\u0093²\"\fê.\u00823o\u0088ÿ¥4$\u009ae\u0011í\u0097qK¬Ýª*8t^o®ò\u009aÃ\u00152I\u0083´t\\\u0005ÛúÕðeè\u0093ógÀÍÙ\u0018\u00828(ðÐÆÖ,~7tî\u0090\\\u0090£TÀº\u0083\u0097û´4j\u000b£ãP|$\u0005\u0093º\u0087Àµ&;#ú`\u0095\u0087âªòú\u0081©\u000fÛóÏµiªÌ\u0017ØW×SxÞ Gne#_\u0002ôl\u0003Ë$\u000fct²Ò\"\u0006Jìd\u00ad°Á.YG×»%`Ls\u0087Uá>Z/\u0018¿\u0083)e_\u009f;*R\u00ad×±0½Víd\u0012S´Ux¸»Üç\u0087\u001d²þä\u0080È\u001eæÌMÇ\u008f¬å\u0005ä\u0086\u0096¸4Ì;ù\u000e\u0017Hì>S\u000e¥ÒkÜ¥\u001c\u0010,&\u008a\u009aÌWSa:véaâÚcµ~\u0002\u0004Ð\u009cûÑ>\u008f\u000bHã½\\+\u000fè\u000fî\u0087ÂÜÅÝ\u000fÖÄ¨Â>\u0001a\u0094Ós©\u0002Íxò$ÒTÇ\u008e2Z\u0016\u0011l\u008dRGu\u0006¼t\\\u001e\u0097\"°\u0005£lÍ\u000f\rÅ5¸\u001e ú]Vy8\b,\u009c\u0081Y»{-Á\nç·Ã\u0018m½\u008cv0w=\u0096P\u0007Ò,®!g\u009fäí\u001d?\u008b¬ß\u000f3Ì§\u0089\u0091ËQ\u001eõ1Gü×®§c@ð/i>°ÃÜóË$×+%\u0093\u009b\u009cf-íd\u001c5¸Þà\u000eÄ\rl\u0005?\u001bï}|-§ì@U©\u0086ß²*\u0088~èu6Xô\u0096\u009a\u0018ØSAÄ\u0087G\u0006×.ï{Ü®:l|õxk×¡\u000e\u0090s©f+Mç\u0081±\u008es\u0017y¡>ä[\u0086\u0092jî.by\u0085ç»6¬\u0081\b4Ë\r)û\u008bÐ®ìêsHÐ(Û¤Â¯ \u0002Ñ\u0098öçzNôÁ\u0080¹\u0092\u001f\u000bY¯j@k\u009a{Puó\u0014Âáç\u00805Ø\u00ad6ï\u00ad`±Æ½\u0088í¿\u0012(´:xR±k÷ÌG¢\u0090£Ç¬4a\"\u009eÿÛáú¾w\u009eZ\u001bêO·\u008b'ÞÜdDP#¯TCsÒ\u0005õ\u008f¹j\u0010\u000ep&|\u009e¤\u008a2å¨IúÕAC\u0007hO\u0012góÆh\u0015C\nMãFÒ\bÏZ5ò$â»\u0088\bù\u0015p,[\u000b8o\u009b\u008a\u009f¸\n²u\u008dÄ&¾\u0001J$\u0083\u000f »ªØ\u008aínSßÞ0K\u001a\u0088\u0001L\u0092Ö\u0006Ô?\u0091vàïO\u000eïÞ²F\u00109_\u0085v´\u0004\u001dÐù´\u0090Iä\u0016r×ðÛßÚB`0ûÓ§¶\u0000r²õ^ J\u0096a\u0095\u0096£\u0081\u0087JËÑ½Wãþ÷\u0099µÏ;\u0017åÆ¼ö&Ã6åÂvÓ\u009e }«p\u00831\u009e4gM|µnô\u008c+]Ü)/\u001ao&¤\u0094uô±²«\u0010! Æ\u0004\u001d\u008cÌùì\u008cñ¿1\f\u0013ªQ Åè¦·\u0084\u00ad\u001aJ|4\u0095ô\u000ek4\u0085%\u0000\u0016\u009dÆyS\u007f0A©÷ÃÁ\u0096*f\u008e\\Íjû\fÊMà+¨[\u0081(°\u0085\r\u001b\u001eØ7)adÈI\u0000Fè·\u0013Í:\"UBa\u0014bÒ5whúì\u0007¿\u000b\u0089a.õÎ\u0095\u0017ç,è6\bñ\u0014è\u0004NNãþ&òíÃ¹²¼\u0006Ín\u0016\u00124}h½¹|§\u0093\u00150ã³°Ï\u0094M²5Ò+´\u0096ñÍ3$ *eH1\rì*Í\u001f\u0017L=\u007f\u0098\u0001\u0001\u0094ë\u0002a¡ni\u007fr»@\u0088\u0011\u0083¦=u\u0082Y?BäôzEòÈ7\u008bVìÎWRº\u0010ù\u00adàC#\u0086qn\u000f\f@83\u007f\u0091:ê\u008b©Õ\u0087\u0001ø>\u009eEûëÇÿÔæw%Î\u009chw+Æm\t4/\u0090ò\u008b$H²\u0094RXÁ[bÅãg\u008aÓ¿hCÆøÄþÚ\u009eî\u001fda8\b\u0093\u0001Ê\u0094`¸\u0005Å\t¤¾i\u0081dÖ1e\u00890éÝ ¿Þ|\u008bÕß\u0015$T»db2m\u0087\fIºQ ÿÌ3mÂ\u001fãëbüÎ·\u009aNÑå#Q\u009d\n\u008bð\u00958\u009a2ø\u009b\u0082w\u009ae\u0003öÎq\u0006Øÿõê\u0000|Á.\u0081þH(ÜÝWON[rcPí\u0088\u0095V\bÛR\u00880*\u009e\u0081¾d²\u0004V®;\u0017Ö\u007fÞ%PôP0¥ÙB\u0004¦\u0095j\u0093\u008cÓ(A}ßz#\u0083\u0090Ô !\u001c:\u0002Åhñ·á¢ÝÄë¸EíR²¼E;z¸Þ\u009ax÷-j\u001f$\u0098:\u008eC\u001bã3&ÈkÆ\u009bç\u009dî\u0007\u0016pÞï\u0099¼\u0086[ié\u0099\u0005¯;DV±Á?ê&_Òv^\u0004@ÐR´åIJ\u0016§Ð@Ñ\u0098&ò\u0086\u001fe/\u0015g\u0016ÃS\u000fK²\u009aSLF\u0014\u008e*z¿Òó\u0090õBäæ3\u0003\u0090_üù+ôõ\u0082_\u0012¶ð\u0089J?¶èGCÎ<Í\u0017áÄ6ò Ç¹\u0098*\u0016P_\u000e!Jt\u0013 ÍÛOD\u0007\u009aT\u0098\u001a\u000f¢£\tÆ~\u008cÁn=U²¶\u001e\u0092Ì\n¿K\u009d\u008f*L%7]\u008e6Õ\f1Ñ|\u0094 Mò\u0096°Ç¨ÙÔ\u009a#h\u001cúV\u0087\u0006\u0004d27NøH\u009d!ê\u0093\u0082\u009aÙÑA\r±\u0094\u0005òí6¤E\u0016Áä\u0010,É ¤\u0000^\u008b\u009b+ÝÊd¯³\u001bcÝMz\bö:¦°\u0001Îì-9\u0017\u009cê\u008dÜ3³#ß,Ô\f\u0007×RòIÊþÌ\u0001Ô\\â\u009d\u0085 \u0087\u00941ìLÚ\nh\u0002@\u008f\u0016cý\\\u0083ÿ^\u0080\u00956æ\u00adEf·Áø\u001258\u0000\u0093\u0092Ûc%|»Q)Å+\t¥\u001dóùo¤R\u0003\u008dõsV1\u0099ìëüLs\t)\u000fú\u000fÙ\u0092°´x\u0002;)%Þ\u007fFë\u0002ö\u0010\u0084¬?J\u0011vÌÜ-P5\u0016G\u0080©¥ù\r½\u0015\u009f-kM\u0003¢Ë©ÂÁ4ýq\"*\u008eÎ\u0081\u0083\u009eß\f\r¾OÂWy+\u008eÜêãª©\u008dùE\u009b\u001aÈK\u0007èb5\u0005\u0015~Ô=HÌ\u0003\rÚP\u001e³ë+Øn4\u0019|¾\u008b\u001dúó\u0005Ð\u000fÅ\u0017\u0087\få?\u009d&\u0012}y×Ø/Ã)\u008c\u0081#\u008blo\fo©¤\u008fK¥\u0088$A¤\u0010nøÂé:\u0092Óè7ÍË4\u00ad³º>]\u001aA\u0094.ÿúÔ<oY\u0005WÏé\u0086ÀÕí\nbF×þÄ\u0098#H\u001f\u0087\u0005'K\u009aiLô\u0082µ\u009eã\u001dh\u0010\u00185\u0016p\u0005\u0001(Æ\u001bY\u0006ñòÖ÷X\u0004'!\r¹¥ý?ï½S\u0018µõ\u0089P#¾¯Gé\t\u007f`ZÀò\u009aêhÈê°Ð_i:\u0080.?\\2}\u00862Ô\u008c\u0011Áx\u0096 \râ\u009e²ÆèùÜ\u009e\"è<êR\u0085\u0086Dt:5O¸h\u0095%ì\u0016£\u009f.T\bf\u0085\u0099&Dà\u00882% \u0081\u00994ù\roûCÐ·ìÉs+Ú®ËÉ\u0098{RÚ\u0086âRèt\u0089Í±9/\u008c\u0018*÷&<Ê\u001a]\u0089 a^\u0082d\u008fzÎ¡Ë\u0080²\u0080Jñ\u000b\u007fÔ##æÐã\u0090\u0019F|\u0097\u0007íÌ ß2çÙa?æl\u008c×?U8\\8e\u0012\u0012c\u0083ÍÉ\u0082A§ý,sqÊ\u009câ\u009bBòÊv\u001fzÓÔË\u0012yl³È\u0082\u0017\u000bÓþ,D£\u0015ph\u0085]ê\u0005ò\u007f¨Ðû\bËÊéEÜêÆï\u0087©þÊÐÈD?Üó\u00108Aü§¡\u0003\u009f\u009dHG9(q\u0098*ÙÎk\u0083Ãß§\rËOlW¬+4Ü½ã@©Ðùî\u009boÈå\u0007=b\u008f\u0012C|5Õ\u0001wÌjÌÛ\u009f\\µÀJ\u0095§0Ð\u00064\u001e\u0094öM£\"ß{ß\u0000ý\u0001û\u0002XÓu\u001cóÕöùòd]-;s\u001dÁp.ÉF¤Ì^\u0012\u009b\u0018Ý¬dc³\u0082cîM\u001c\b::?°2Î\u008a-õ\u0017\u0005ê¾ÜU³äÂ§ÖEð¾Î\u008aÿ4*/Ux®Å^è\u0091³\u009d©E\nFS|¡\u001f(\u0002G\u001dZü\u001f\u0091\u001c7\u001bó\u007f6«É-\u001f¯\u0088\u0013©ßU\u0006Ù³÷ß|\u0001\u001agØ3fíg\u0082È5\u001eý¯ôõ\u0017hüÓ£C]±\u0014\u0012\u0006l&\u0006Ë]}a$|Þ!tûx@á\u001a\u0088\u0088\u0081\rÑã{É£\u0080ö¤á\u001eY\u008a{°\b\t\f¼Ç3\u0088Í\u008c½[<;ÝÉ\u0014ætã`i²\f\u0097 K?\u0011\u0010÷Ú2¯âGçàâ\u009dÞ\u009b\u009eÚ\u009btúb\n¸,Y×\u001aêÓïr\u0004\u00adhÿ\u0096%Ê\u0099Ä7Rm\u001a÷íQbÜsu|\u001aDÓ\u0094\u009bÐ.¨\u009aA]×¡uÇA\u009fÆXg°\u0018\u000b\u008eßiãÁ\u0005Á\u0005\f{ë\u0002q$\u0006,Ãòóqñ&r¯Óñ°µFìf2\u0013°]ø¹«üå\u0083]2öô\u0081Ê>¦ÍEJ\u0084\u0005ÏZæ\u0004AÆ\u0004\u009eå\u0017á\u0005Èmñ\u0014¼*Ô\u0097\u0007ö*U\u0015ð\f±^Àôö\u008cjZÝWZ¨\u0016§\u009d ½ë®ïQ°\u008b3\u0086\t¹\"\u0089¢¨éu\u000e~\u0082Ûs÷p\u0014s£\u000b\u0080}|þ*Dí\u0015¹h¼]Í\u0005\u0016\u007f4Ðh\b¹Ê§E\u0015êÿï ©\u001aÊZËÏ4X£ü\u001bö`aê\u0094àò%Càõ\u0018t\u0088ÞKuÆq.\u0011+0ÑÍª¥´ö×k6ÔD.°W\u008e¸ï\u009bVíqI;\u0017ê\u007fY% ôN0fÙ:\u0004©\u0095\u008b\u0093°Ó¯A\u008dßd#@\u0090¬ .\u001cÛ\u0002ùhv·\u0011¢ÃÄ(¸=í]²]4\u0004\u0012:³\u0002Ïh¤¨\u009f'H«\u0094qX¥[îÅrg¸Óùh\u008bÆáÄÝÚúî\u0093dð8%\u0092Cûå6Ï\u0014T\u0088¥\u0088\u000fÒ²²ïÔF·µÎ\u0096>\"\u0084*A\u0006\u009br Å+75ÓQç.6N\u0096\u0093|ÝPM5G³VW\u000bKØRc½¹oû\u0019Û\u0091À:\u0006ÆBð\u0006ªûÛÎQÏ\u008b§\u0011ôl\u0081\u009a&Wâ\u008f$ÒcÇh2\u0086\u0016\u008alþR)uË¼Í\\)\u0097Ä°Ù£÷Í|\r·=m\u0016\u009dû\u0099vá\u000b^õyÙ\u0013ØHãÑb:9RF×Ì0\u0012V\u0018d¬ScU\u0082¿îÖ\u001c{:T?}2w\u008a\u001aõñ\u00056¾GUÀã±¹\u001b£ý\u0082U\u0095Ø5_Éë\u0017á§ÈúBn×&5Ä;\u009c\u00ad\u0018åY\u0012\u0084\u009df\u008c\"\u0083ð»\u008ek0/GP$³\u0006ÂàÄ\u0098\u0015ýQÚ5\u0014;Ä\tÒ\u0090¡ü²\u0093Ý\u0004Õ&pÇ\u0093ü¸\u0014GØF´\u0017`Ýâ©èþ\u008dÃP:Wõµê¸¢\u001cÅQ\u0099yÀ+\u0007h}K:ï3`bÆÇ\u0088¢¿û(\u0089:ßREkiÌ\u0094¢ê£\u0088¬Ýa\u001f\u009eXÛ\u0015ú wMZaê\u0003¹`,®\bÁÞü3-n\u008bWZv¤M-+KöôÚTÐÚ@õ§a\u0002\u0013®paÅ¼¤vÖ\u0093h-Y«Ôp\u0002\u001b\\+Ïfºr\rÿuÆçÑ.-ê E- ÜÞ)âN\u0085+\u0001_?1\u00ad&\\\u0098Ìr¦ñÈß\u008a¸+\u0080ê\u0093»Ø¥AÑÛ\"Q&Û\u0004Ió\u00191®ð\u0005\u0010:\",ù~ªâ/\u0001pyáÀ\u0089MÂÔ&ü\u0099%Gmu©d¾Ü\u008d5\u001ey5\u0010H\u0010½É'%[¬¢(!ÄW~\u0019\u001e]¥ö\u0093Loö\u008f\u001eí¥ °Î\u009d\u0089é\u009f\u0092,¤ºzAýwëà\u0082\u001aÌ \u0016ìM!\u0015\u0080=\nµ\\\u00801YÂ¥Fcç\u0010xB\u001d\u0080êÈÓ\u0007\u00adÏ Ð}Ð\u001d#\u0006?Ù\u0080jcP\u0006\u0011\u008a]\u0094*³\t`\u0084¯\"sÁÏ\u009aÂ&\u0095)/!/¯µ¯\u0018ZÜ½¤Y\u0086\u009f\u001bc\u007f\u008d\u00adì\u0007Â´ViÀ¼ë»1(ß\u001a×Þ¼\b\u0095\u001fÄØB\u0007Dý3×ÿgû&ô\u0094Ä<7X\u00104ì\u0093#S¥Ë\rBÙ¿î/\u0011\u0011\u0086\u0090k\u001asÂìpÔºRöe:¬\\7\u0006ò\u001f\u009a\u000bái3\u009ewNê\u0003Ö0\u0080¨¿Ê\u0001fÎÙg\u001a-â\u001cgû\u001bª»\u0099\u0083\u0097ÂIP7\u008bdYÅ\u0091zg6jf¹¡yf\u001eÜS)b+\u0007¬}\u0091e¹üm1\u0002ù¶\u00008\u0012³\u0089æ-=çúN\u0000\u009d\u000eLÄ\u0011\u008d>ù\u0083<39<\u0096Pë tÖ\"to\u0013é¨¶E\u008c\u0006>\u001f1ÜÈ\u008d«î!ÓÛpôñ`ÿ\u0091CÅ´O'\tÔ\u009e\r\u001d\u0017/ ø\u00181um³N)_%\u0090ü\u008f\u009b;ø7EH\u0007Ö\u0016å,®1\u001e¶ß7¹§\u00828é\u0085\u0089\u0098¾\u008b?\u001fïHc²\u0098&¸ø\u008a\u001b\u009bè#GÊG\u0086\u001eï-ï\u00116²Ú·\u0019·\u0096:kÅÙ\u0087±\u0095\u007fâ\u000e9ÞhFK&äv\u0001ÊêÒ\r\u0000\u000f¯>\u0003ø\u008e\rej<Qfh\u008d¸}®-a\u008a½.\u0096\u009f!õ;ñúx,\u009cg\u000eè\u000b\u00961\u0088\u0088¾Î!æÊÎí\u0012-^D\u0089Õ\u0083å$²{S÷\u007fâ§\u0018àE_SdTy!\u0090\u009fæ7é\u0084 \u0094Þ\u0019\u008byß\u0080$æ»2bømÞ\fbº4 SÌ¦mp\u001fµë¨ü\u0097·±N´å\u008fQ\b\n9\u0081ÀPUb³Ïô\u0090¸:\u0004ó\u0014\u001e\u0018\n\u00170\n¿ÃLGó\u009eü4ßÄf\u009c\u0006\u0018\u0090Y¼\u0084Hf6\"Óú[\u009eÊjb5»s¯¢\u0001ð\u0092¥ZªÊ×q³\u009d¨ÅçjæD\u000eWPg©H\u0017\u009dX<`À\u0091\u001cø\bO[GÄ7nÙ#.Úä\u009a=ê\u009c%dqTâ~ø}¤§\u008auÓ\u00864j \u001d\u0004¼mÜ8V»\u0011Ù\u0002ëÀ[}Ex¥\u0095Ï¥-\b\u009b¼\u001f°mÂ\r \u0006Y®h\u0084~\u008d/\u001e\u0086^Ô\u0001\u0011px  ËâF²Ýè\u009aÜò\"e<[R³\u0086\u0082tâ5T¸\u000b\u0095Ië\u0093³3Ã@ê\u001e^Ù2\u00816Ï@d\fF\n\u0098\u001b½Ìho2\u0003SÞK\u001aÈú\"'³1®ê!ù\u0096\u0084Ú\u008eÚSs3Ô¨Û ]\u0086½¢®ë\n¡ê\u0091m\u0084T*\b(ÐöJ,W©\u0087#:?¾=\u0015p÷ñ\u009dßm\u009bÜÞ!\u000b:Ps\u001a\u000bß1\u0002ä|Q\u00adôsk\u0081\u0091.Ë<ü=\u0002£\u008aÿ\u0001¥\u008e\u001b\u000e\u0095þ\\Ê5xg®UîÒ*\u008f\u009d=G\u0003ZÛCeé.\u0015\u008d\u0015]\\.ê*¿ØpÉ\u0088ß¼\u0018?%\u0082\u008a\u0087\\jðZÊ+®ÀH\u001cÃ\b([«Äªnj#XÚ*\u009aäê§%\u0003q¸âãøÎ¤Ñ\u008a»Ó_<_·pG\u0086èþ%\u001f)~!\u0005¯ð¯°ZÉ½\u0006YÒ\u009f\u0091c.\u008d\u0087ìBÂ\u001cV|Ä\u0000ïë\u009a\u0017ø]¤_5'FyÌå\u0012ì\u00183¬¹c\b\u0082\u0014î£\u001cÕ:\u0081?Ç2 \u008aðõ¬\u0005\u009d¾2Unäwº¾GÈ\u0005R5\u0087\u001a+íEm(\u008b`2\u0016h_\t!ªt\u000f NÛ?D\t\u009d\u009f\u00922óÿE\u0087_%3h\u0092©à\u008e\u0014Ï\u0003{H#³\t\"5Ïà²àÛòùz?a7×ág8&\u008c\u0094Ë<ÖX,4k\u0093ÓS»ËÎB¡¿á/ð\u0011º\u0090ì\u001a\u0083Âòp\u0007¹?ßny·\u0018oGÝÎ\u0093Ñ££zbXÕ\u000b\u009fåg\u00137NÞ®[§h&\u0088¶\u008cÒ[Ñ;`É£æ\u0082ã¾ii\fì $?ü\u0010JÚ\u0085¯\u0014G-é)\u008f5 (\u0080¿9ø\u0001\u0082$\u009a\u000f\u0003»ÎØ\u0006íÿSêÔ|[.Òþ\"(\u0091ÝþO{[Ôc\u0084í\u0012\u0095\u001c\u0000½]í\fpm\u008aøÇhÜ\rµ=óSp1?¹%ÔßQ\"\u0096÷\u007fæD,\u0086Í\u0007s\u001f\u000b\ny8U¡mÞ]÷âPÎÔ\u009c|ä\u0005.¹¹³\né\u0091ÆÜ^\u0097J\u0093v\u009e\tí³@ Aâ\u0095ã\u001d&Xò\u0096Z\u0018ÀSBÄçG\n×¯èAÖ¸Æö\u009a\u0083á/hëòwÏ\u001dÕïå\u0005£\u00adéó,þ\u007fBë\u0082ö\u0000\u0084®?\n\u0011~ÌÚ'z%î\u001dæÛ+®½\u0019C\u0087ÚKSwëlUÄ\u0010ZW2\u001då\u0011´\u001a:\u009a\u0098.\u0098n,éê;\\#©_¡\u0006¿\u0011ê\u009a\u001eJÀ\u0093ü\u0001\n\u0016Ö\u0094\u0080\u008fW¡Ö\u001bÇ&\u009cz\u000eK\u000bâ1\u0006\u0088oÎ\u001bæ\u008dÎ\u0005\u00120^ç\u0089½\u0084{)í\u0091\u0092®8XéøZ\u0000F\u009d\u008e,\f«\u001cqI¥yî\u0081rï¸ÂùJ\u008b\u0082áLÝËæË\u0083-~ZÊÓLfÁ\u0088,WÆ\u0011W\u001c\u001d(^¾?\n\u00905tLðUJ\náM2\u0091\u0098¯\u0017?i·wXAÔÞ¥5¡\u0018\u0015Â\u0003á[D\u009c]Kg\u009dH\u0001²(H\u0084\u008b¸=\u00adÊá<´\u0087¸lRyDt¹\u0011&ï\u008c`\u0095Æ9\u0088}¿\u0000(ö:0U²aÆ09Df=\u0000\u001e\u0082wo\u007f\u0080ÞI:OXÅ\u0096þ&Qá·8<\u008c×ËTÖU,\u0095k Ùß«ç\u0094¾Ób¶õT\n¥ÐÃ;+\u0094c\u008d#,\"'\u008bòìZWÀºBùçà\n#¯vA\u0005¸¼öÕ\u009f\u000f?Xe¿\u0097b\u0015å/õ\u0096m\u007f\u0086ÀI\u001en¹P3ÀíHç§S+\u009cZ}]\u001dô÷\u0090\u0001\f¾ô\u000fÜÝá\u0083\u0098ï\u0005\u0096Â'Ï¡,+³ørÕÅêâóó¡\u0088\u000bÿsK¥ù¨ÞW\u0086X\u008f_ÿ\u0014ð\u0013@D\\\u009c\u0000ÕCAç\u0016\bi\u009f\u0096\u00079ÕV'Î.R\u0095\u0010\u001c\u00ad\\C´\u0086\u0083nQ\f\u008b8J\u007f¾:\u000f\u008b\u0015Õ\u0010\u0001\n>ÀE0ï¼ìÄnâöÄ\u001aõ\u0017Ûj{có)\u008a+\nTÞ1aÀÁä<ÀÒ\u007f3Ó¿0TÈÕä¦0¿L9f\u00946¼Él\f¦ ?«Õ,ahiÚA\u009cÛ\\e\u0019\u0084\u001aH\\\u001e%e`1\bì\u008aÍ\u000b\u0017Î=/\u0098\u000b\u0001Õë*a¤nÉ\u007ff»Â\u0088R\u009e¹<Ph¡\u0093\u008f\u0086/m\u0097\t~y\u00adúhÑ¹¯À\u0081\u0096.@ä?q:\u009cóö\u0097Æ\u0085¥Å\u008a\u00883Í\u0095ì¥á¬y{D-FE3\u0098\u0011\u0093\nìÀBöÎ\u00adXD4d2ë\u0096&\u008fÿ`=\u0010×JF\u008e\u009d\u001eë\u0007ÿWµ§yê½b\u0087gÁ0æ¼7¤À\u008d\u0006oª\u0005ñ¡QúG¤\u0091åÔ\u0086676Åw%ênÖ\u009d\u0080\u001d¿|\u0001°Î\u0003gA-\u0089\u001c\nû¶ª\u000e\u00995\u0097\u0014I\u008a7Ðd2Áø}Ù¸x\u0006ß-â\u001a\u0083\u009fÛVK|\u00905\u000b*\u009fê\u0002?Ì4=È+\u0019\u001e²OËí³6&\u009cj<\u0092qmÀ§\u00ad8\f\u00855\u0088)\u0093Ù!ä=p\u0003\u0091%ã\u0088á\u0015ö)\u008e\u007f\u007f@0þ915\u0092mÂ±¹tv;\u0002ÞÂofy\u008f¯qï\u0085c\u000b\u0098*ÍÑ$>NL\u0099Ó\u009dÕlL²gDXC\u009bt\u0092Ì\u000f+¾1ÙÙ>£Òh\u0012IMq\u008f$\u0099bèñ}+\u0000é¹\u0012à\u0099µ9\u00adÎk¼\u000e¾<v8\u0085ô¸\u0080¹'·¾\u009dâ\u0018:i\u001fÜ\fV\u000f\u0014:q_\u001f\u0097wò+@w\u0090\n\u008f\u0006\u001eº?ØA¤R2\u008d¬L¡e\u0080\u0001ï\u008f\u0012}è¿Ypq\u008eðÚ\u007f¢Ll©jÆ\bË\u001e+°i\u008b)»®'\u008fJ^\u0096=íI¯\u009d>#Û\u00859í\u0095âæR#Eõö\u0098\u008a\u0007Í£\u0007.Q\u0013\u0013ikÿ\rCìÖzàX¶I\u008câ\u0001@Á*FÖUÞ`P\\P%¥{BP¦\u0018`È\u009c\u0005râ\u0013î=\u0089©Î:H\u0019/wñ~féÆV>rz.$ Ú\fb\u00895û\u0014Fî\u000e\u009d\u0080w\u0093WGûË\u0004Õ4+`\u0012\u0086¼Øa¢È\u0006Ð\u0090\"õ!º\u00adû\u0081\u0019\u0095V7\u0094iÓ\u009c\u0007êÜ¥â\u0083Üã \u001e¹Và\r2 OF8_B0h \u0090\u0010Ø\u0089KkÇÂ'®Û;nÙìú<æ¼¤`AÔän8\u007f¼ç\u0089}³\u0087/G:\u0000Î\u0082£gí¨\u008d3\u0099"
         .length();
      char var1 = '+';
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
                     case 0 -> 124;
                     case 1 -> 57;
                     case 2 -> 44;
                     case 3 -> 91;
                     case 4 -> 38;
                     case 5 -> 90;
                     default -> 65;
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
                     b = new String[247];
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

                  var2 = " ì\u0089\u0099û¸/MK\u0006¶6é((»$¶%o\u009f\u0095\u0004gX ÿ M¯¡ëµÿ\u009e±g\rb\u0010f\u0014\u001cß¥\u009e\u009a\u0004^\u001a°TÂ&¼@\n\f\u008b\n!\u001b\u008aÌ\u008eoî\u0003ÏÔ2\nZ \tU\u0094f+NÑö°»B(\u0017\u008eý\u009e\"\u0095";
                  var4 = " ì\u0089\u0099û¸/MK\u0006¶6é((»$¶%o\u009f\u0095\u0004gX ÿ M¯¡ëµÿ\u009e±g\rb\u0010f\u0014\u001cß¥\u009e\u009a\u0004^\u001a°TÂ&¼@\n\f\u008b\n!\u001b\u008aÌ\u008eoî\u0003ÏÔ2\nZ \tU\u0094f+NÑö°»B(\u0017\u008eý\u009e\"\u0095"
                     .length();
                  var1 = '5';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 28866) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 125;
            case 1 -> 34;
            case 2 -> 78;
            case 3 -> 218;
            case 4 -> 131;
            case 5 -> 59;
            case 6 -> 53;
            case 7 -> 122;
            case 8 -> 175;
            case 9 -> 158;
            case 10 -> 30;
            case 11 -> 72;
            case 12 -> 225;
            case 13 -> 183;
            case 14 -> 71;
            case 15 -> 46;
            case 16 -> 255;
            case 17 -> 1;
            case 18 -> 151;
            case 19 -> 129;
            case 20 -> 57;
            case 21 -> 222;
            case 22 -> 77;
            case 23 -> 176;
            case 24 -> 64;
            case 25 -> 241;
            case 26 -> 13;
            case 27 -> 2;
            case 28 -> 66;
            case 29 -> 127;
            case 30 -> 138;
            case 31 -> 4;
            case 32 -> 163;
            case 33 -> 143;
            case 34 -> 147;
            case 35 -> 140;
            case 36 -> 191;
            case 37 -> 124;
            case 38 -> 189;
            case 39 -> 193;
            case 40 -> 172;
            case 41 -> 152;
            case 42 -> 95;
            case 43 -> 251;
            case 44 -> 110;
            case 45 -> 25;
            case 46 -> 74;
            case 47 -> 179;
            case 48 -> 236;
            case 49 -> 45;
            case 50 -> 139;
            case 51 -> 164;
            case 52 -> 205;
            case 53 -> 203;
            case 54 -> 48;
            case 55 -> 159;
            case 56 -> 171;
            case 57 -> 85;
            case 58 -> 117;
            case 59 -> 10;
            case 60 -> 224;
            case 61 -> 168;
            case 62 -> 106;
            case 63 -> 88;
            case 64 -> 228;
            case 65 -> 215;
            case 66 -> 84;
            case 67 -> 216;
            case 68 -> 249;
            case 69 -> 244;
            case 70 -> 136;
            case 71 -> 16;
            case 72 -> 33;
            case 73 -> 253;
            case 74 -> 126;
            case 75 -> 51;
            case 76 -> 52;
            case 77 -> 55;
            case 78 -> 195;
            case 79 -> 107;
            case 80 -> 9;
            case 81 -> 6;
            case 82 -> 87;
            case 83 -> 56;
            case 84 -> 128;
            case 85 -> 186;
            case 86 -> 148;
            case 87 -> 98;
            case 88 -> 76;
            case 89 -> 113;
            case 90 -> 39;
            case 91 -> 20;
            case 92 -> 114;
            case 93 -> 79;
            case 94 -> 160;
            case 95 -> 201;
            case 96 -> 111;
            case 97 -> 180;
            case 98 -> 219;
            case 99 -> 68;
            case 100 -> 102;
            case 101 -> 61;
            case 102 -> 44;
            case 103 -> 96;
            case 104 -> 38;
            case 105 -> 93;
            case 106 -> 100;
            case 107 -> 211;
            case 108 -> 12;
            case 109 -> 65;
            case 110 -> 243;
            case 111 -> 247;
            case 112 -> 146;
            case 113 -> 60;
            case 114 -> 101;
            case 115 -> 165;
            case 116 -> 185;
            case 117 -> 233;
            case 118 -> 82;
            case 119 -> 167;
            case 120 -> 36;
            case 121 -> 0;
            case 122 -> 7;
            case 123 -> 198;
            case 124 -> 115;
            case 125 -> 133;
            case 126 -> 35;
            case 127 -> 83;
            case 128 -> 157;
            case 129 -> 226;
            case 130 -> 94;
            case 131 -> 123;
            case 132 -> 109;
            case 133 -> 174;
            case 134 -> 28;
            case 135 -> 120;
            case 136 -> 14;
            case 137 -> 86;
            case 138 -> 223;
            case 139 -> 206;
            case 140 -> 91;
            case 141 -> 119;
            case 142 -> 161;
            case 143 -> 200;
            case 144 -> 134;
            case 145 -> 50;
            case 146 -> 150;
            case 147 -> 73;
            case 148 -> 229;
            case 149 -> 54;
            case 150 -> 232;
            case 151 -> 149;
            case 152 -> 23;
            case 153 -> 103;
            case 154 -> 199;
            case 155 -> 108;
            case 156 -> 92;
            case 157 -> 112;
            case 158 -> 154;
            case 159 -> 99;
            case 160 -> 202;
            case 161 -> 118;
            case 162 -> 41;
            case 163 -> 235;
            case 164 -> 192;
            case 165 -> 5;
            case 166 -> 104;
            case 167 -> 3;
            case 168 -> 204;
            case 169 -> 162;
            case 170 -> 237;
            case 171 -> 63;
            case 172 -> 238;
            case 173 -> 153;
            case 174 -> 116;
            case 175 -> 32;
            case 176 -> 90;
            case 177 -> 141;
            case 178 -> 18;
            case 179 -> 181;
            case 180 -> 207;
            case 181 -> 239;
            case 182 -> 187;
            case 183 -> 188;
            case 184 -> 246;
            case 185 -> 220;
            case 186 -> 145;
            case 187 -> 132;
            case 188 -> 210;
            case 189 -> 8;
            case 190 -> 230;
            case 191 -> 15;
            case 192 -> 227;
            case 193 -> 178;
            case 194 -> 47;
            case 195 -> 31;
            case 196 -> 184;
            case 197 -> 254;
            case 198 -> 182;
            case 199 -> 40;
            case 200 -> 240;
            case 201 -> 22;
            case 202 -> 214;
            case 203 -> 62;
            case 204 -> 209;
            case 205 -> 166;
            case 206 -> 196;
            case 207 -> 37;
            case 208 -> 49;
            case 209 -> 81;
            case 210 -> 173;
            case 211 -> 190;
            case 212 -> 169;
            case 213 -> 43;
            case 214 -> 75;
            case 215 -> 144;
            case 216 -> 248;
            case 217 -> 177;
            case 218 -> 11;
            case 219 -> 252;
            case 220 -> 137;
            case 221 -> 70;
            case 222 -> 24;
            case 223 -> 80;
            case 224 -> 170;
            case 225 -> 29;
            case 226 -> 213;
            case 227 -> 197;
            case 228 -> 245;
            case 229 -> 221;
            case 230 -> 105;
            case 231 -> 242;
            case 232 -> 155;
            case 233 -> 58;
            case 234 -> 217;
            case 235 -> 97;
            case 236 -> 208;
            case 237 -> 21;
            case 238 -> 135;
            case 239 -> 194;
            case 240 -> 27;
            case 241 -> 26;
            case 242 -> 89;
            case 243 -> 156;
            case 244 -> 121;
            case 245 -> 231;
            case 246 -> 130;
            case 247 -> 250;
            case 248 -> 17;
            case 249 -> 69;
            case 250 -> 234;
            case 251 -> 42;
            case 252 -> 142;
            case 253 -> 19;
            case 254 -> 67;
            default -> 212;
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
