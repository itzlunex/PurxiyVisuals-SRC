package dev.purxiy.features.spotify;

import javax.annotation.Nullable;

final class SpotifySpotifyPlayerCard extends dev.purxiy.hud.HudElement {
   private static final float t = 11.0F;
   private static final float J = 9.0F;
   private final SpotifyModule y;
   private final SpotifyPause W;
   private final SpotifyPause.Inner_d F;
   private final SpotifyISO885913 Q;
   private final SpotifyISO885913.Inner_h B;
   private final dev.purxiy.core.asset.AssetHelper_O h;
   private boolean N;
   @Nullable
   private SpotifyHelper_A P;
   private static final String[] a;
   private static final String[] b;

   SpotifySpotifyPlayerCard(SpotifyModule var1) {
      super(
         "spotify_player_card", "Spotify Player", "The song that plays and its controls", "music", 1.0, 1.0, (dev.purxiy.loader.fabric.module.FeatureModule)var1, "player_", 0.6
      );
      this.W = new SpotifyPause();
      this.F = new SpotifyPause.Inner_d();
      this.Q = new SpotifyISO885913();
      this.B = new SpotifyISO885913.Inner_h();
      this.h = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      this.y = var1;
   }

   @Override
   protected boolean shown() {
      return this.y.enabled() && this.y.showsPlayer();
   }

   boolean shownOnScreen() {
      return this.shown() && this.onScreen();
   }

   @Override
   protected boolean hasContent(dev.purxiy.hud.HudHelper_W var1) {
      this.y.frame(var1);
      return this.y.visible(SpotifySample.get().live());
   }

   private SpotifyHelper_A v(dev.purxiy.hud.HudHelper_W var1) {
      return SpotifySample.get().pick(var1.editing);
   }

   @Override
   protected void measure(dev.purxiy.hud.HudHelper_W var1, float[] var2) {
      long var3 = 45654833682230L;
      long var5 = var3 ^ 72430038896466L;
      this.y.frame(var1);
      this.P = this.v(var1);
      String var8 = this.y.m.get();

      float var7 = switch (var8) {
         case "Always" -> 1.0F;
         case "In chat" -> var1.editing ? 1.0F : 0.0F;
         default -> 0.0F;
      };
      if (!this.N) {
         this.h.snap(var7);
         this.N = true;
      }

      float var10 = this.h.target(var7).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(var1.dt));
      this.C(var5, var1);
      float var11 = SpotifyPause.height(var10);
      if (this.y.combined()) {
         var11 += 9.0F + SpotifyISO885913.reservedHeight(this.B) + 2.0F;
      }

      var2[0] = 216.0F;
      var2[1] = var11;
   }

   private void C(long var1, dev.purxiy.hud.HudHelper_W var3) {
      this.F.y = this.y.d.enabled();
      this.F.V = this.y.w.enabled();
      this.F.g = this.y.G.is("Album");
      this.F.T = this.needsShadow();
      SpotifyISO885913.Inner_h var4 = this.B;
      var4.r = 198.0F;
      var4.u = this.y.p.intValue();
      var4.O = 13.5F;
      var4.h = 10.5F;
      var4.T = 4.0F;
      var4.o = dev.purxiy.gfx.font.FontMode2.LEFT;
      var4.I = this.y.g.enabled();
      var4.x = this.y.e.enabled();
      var4.b = this.needsShadow();
      var4.z = false;
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth var1, dev.purxiy.hud.HudHelper_W var2) {
      SpotifyHelper_A var3 = this.P != null ? this.P : this.v(var2);
      if (var3.track() != null) {
         float var4 = this.contentWidth();
         float var5 = this.contentHeight();
         var1.pushAlpha(this.y.pausedAlpha(var3));
         this.panel(var1, 0.0F, 0.0F, var4, var5, 11.0F);
         float var6 = this.h.value();
         this.W.render(var1, var3, this.F, var6, this.pointerX(), this.pointerY(), var2.dt, var2.time);
         if (this.y.combined()) {
            float var7 = SpotifyPause.height(var6) + 4.5F - 2.0F;
            var1.rect(9.0F, var7, var4 - 18.0F, 1.0F, 352321535);
            this.B.l = this.F.g ? var3.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE;
            this.Q.render(var1, 9.0F, var7 + 4.5F + 1.0F, this.B, var3, var2.dt, var2.time);
         }

         var1.popAlpha();
      }
   }

   @Override
   protected boolean pointerDown(float var1, float var2, int var3) {
      SpotifyHelper_A var4 = this.P;
      return var4 != null && var4.track() != null && this.W.down(var1, var2, this.h.value(), var4, this.F);
   }

   @Override
   protected void pointerDrag(float var1, float var2) {
      if (this.P != null) {
         this.W.drag(var1, var2, this.P);
      }
   }

   @Override
   protected void pointerUp(float var1, float var2) {
      if (this.P != null) {
         this.W.up(var1, var2, this.P);
      }
   }

   @Override
   protected boolean pointerScroll(float var1, float var2, double var3) {
      SpotifyHelper_A var5 = this.P;
      return var5 != null && var5.track() != null && this.W.scroll(var1, var2, var3, this.h.value(), var5, this.F, this.y.r.floatValue());
   }

   @Nullable
   @Override
   protected String editorHint(float var1, float var2) {
      SpotifyHelper_A var3 = this.P;
      return var3 != null && var3.track() != null ? this.W.hint(var1, var2, this.h.value(), var3, this.F) : null;
   }
   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "\u009b~Ï;\u008fýJ\u0005\rÐVº³\u0006Y\u000eÉuãd\u000598h\u0081I$\u008dÇö\u0089^\u008e\u0012=¶¤®50a\u0085\u0013SÎn[\u001b(=z\u0012%\u0081ÔG¦u\u0016E£R\u008c\u0013É<·¹'_s\u0017?ÆÌzEÁ7\u0010ÏKê";
      int var4 = "\u009b~Ï;\u008fýJ\u0005\rÐVº³\u0006Y\u000eÉuãd\u000598h\u0081I$\u008dÇö\u0089^\u008e\u0012=¶¤®50a\u0085\u0013SÎn[\u001b(=z\u0012%\u0081ÔG¦u\u0016E£R\u008c\u0013É<·¹'_s\u0017?ÆÌzEÁ7\u0010ÏKê"
         .length();
      char var1 = 7;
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
                     case 0 -> 110;
                     case 1 -> 82;
                     case 2 -> 49;
                     case 3 -> 126;
                     case 4 -> 28;
                     case 5 -> 59;
                     default -> 41;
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
                     b = new String[8];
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

                  var2 = "ó3ÔXKcþï®IÚ\u008b\u0087ÿ\u0007kÜ\u008e7Ã6D";
                  var4 = "ó3ÔXKcþï®IÚ\u008b\u0087ÿ\u0007kÜ\u008e7Ã6D".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
