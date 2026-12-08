package dev.purxiy.features.spotify;

final class SpotifySpotifyLyrics extends dev.purxiy.hud.HudElement {
   private static final float f = 14.0F;
   private static final float E = 8.0F;
   private static final float G = 12.0F;
   private final SpotifyModule r;
   private final SpotifyISO885913 j;
   private final SpotifyISO885913.Inner_h N;
   private final dev.purxiy.core.asset.AssetHelper_O T;
   private static final String[] a;
   private static final String[] b;
   private static final long c;

   SpotifySpotifyLyrics(SpotifyModule var1) {
      super("spotify_lyrics", "Spotify Lyrics", "The words of the song, in time", "mic-vocal", 0.5, 0.0, (dev.purxiy.loader.fabric.module.FeatureModule)var1, "lyrics_", 0.6);
      this.j = new SpotifyISO885913();
      this.N = new SpotifyISO885913.Inner_h();
      this.T = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.r = var1;
   }

   @Override
   protected boolean shown() {
      return this.r.enabled() && this.r.showsLyricsStrip();
   }

   @Override
   protected boolean hasContent(dev.purxiy.hud.HudHelper_W var1) {
      this.r.frame(var1);
      return this.r.visible(SpotifySample.get().live());
   }

   @Override
   protected void measure(dev.purxiy.hud.HudHelper_W var1, float[] var2) {
      long var3 = 7527182705391L;
      long var5 = var3 ^ 73654179297332L;
      this.r.frame(var1);
      this.i(var1, var5);
      var2[0] = this.N.r + 28.0F;
      var2[1] = dev.purxiy.features.spotify.SpotifyISO885913.reservedHeight(this.N) + 16.0F;
   }

   private void i(dev.purxiy.hud.HudHelper_W var1, long var2) {
      byte var12 = 0;
      boolean var4;
      SpotifyISO885913.Inner_h var5;
      int var10001;
      var5 = this.N;
      var4 = false;
      String var6 = this.r.c.get();
      byte var7 = -1;
      var10001 = var6.hashCode();
      label84:
      if (!var4) {
         switch (var10001) {
            case -1968802693:
               var10001 = ((var6.equals("Narrow")) ? 1 : 0);
               if (var4) {
                  break label84;
               }

               if (var10001 == 0) {
                  break;
               }

               var7 = 0;
               if (!var4) {
                  break;
               }
            case 2695923:
               int var15 = -2084275140 + -((char)-21475);
               int var19 = -2084275140 + -((char)-14022);
               int var23 = (int)var2;
               var10001 = ((var6.equals("Wide")) ? 1 : 0);
               if (var4) {
                  break label84;
               }

               if (var10001 != 0) {
                  var7 = 1;
               }
         }

         var10001 = var7;
      }
      SpotifyISO885913.Inner_h var10000;
      var5.r = switch (var10001) {
         case 0 -> 300.0F;
         case 1 -> 480.0F;
         default -> 380.0F;
      };
      var5.u = this.r.p.intValue();
      var5.O = 17.0F;
      var5.h = 12.5F;
      var5.T = 5.0F;
      var5.I = this.r.g.enabled();
      var10000 = var5;
      var12 = ((this.r.e.enabled()) ? (byte)1 : (byte)0);
      label69:
      if (!var4) {
         var5.x = ((var12) != 0);
         var5.b = this.needsShadow();
         var5.z = this.bottomSide(var1);
         var10000 = var5;
         var6 = this.r.t.get();
         var7 = -1;
         switch (var6.hashCode()) {
            case 2364455:
               int var16 = -2084275140 + -((char)-21470);
               int var20 = -2084275140 + -((char)-16640);
               int var24 = (int)var2;
               var12 = ((var6.equals("Left")) ? (byte)1 : (byte)0);
               if (var4) {
                  break label69;
               }

               if (var12 == 0) {
                  break;
               }

               var7 = 0;
               if (!var4) {
                  break;
               }
            case 2014820859:
               int var17 = -2084275140 + -((char)-21474);
               int var21 = -2084275140 + -((char)-32118);
               int var25 = (int)var2;
               var12 = ((var6.equals("Centre")) ? (byte)1 : (byte)0);
               if (var4) {
                  break label69;
               }

               if (var12 == 0) {
                  break;
               }

               var7 = 1;
               if (!var4) {
                  break;
               }
            case 78959100:
               int var18 = -2084275140 + -((char)-21469);
               int var22 = 2084275140 + (char)-19385;
               int var26 = (int)var2;
               var12 = ((var6.equals("Right")) ? (byte)1 : (byte)0);
               if (var4) {
                  break label69;
               }

               if (var12 != 0) {
                  var7 = 2;
               }
         }

         var12 = var7;
      }
      var10000.o = switch (var12) {
         case 0 -> dev.purxiy.gfx.font.FontMode2.LEFT;
         case 1 -> dev.purxiy.gfx.font.FontMode2.CENTER;
         case 2 -> dev.purxiy.gfx.font.FontMode2.RIGHT;
         default -> {
               float var8 = this.screenX() + this.screenWidth() / 2.0F;
               float var27;
               var10001 = (var27 = Math.abs(var8 - var1.width / 2.0F) - var1.width * 0.12F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
               if (!var4) {
                  if (var10001 < 0) {
                     yield dev.purxiy.gfx.font.FontMode2.CENTER;
                  }

                  var10001 = ((this.rightSide(var1)) ? 1 : 0);
               }

               yield var10001 != 0 ? dev.purxiy.gfx.font.FontMode2.RIGHT : dev.purxiy.gfx.font.FontMode2.LEFT;
         }
      };
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth var1, dev.purxiy.hud.HudHelper_W var2) {
      long var3 = 78478820211132L;
      long var5 = var3 ^ 90024179663418L;
      SpotifyHelper_A var7 = SpotifySample.get().pick(var2.editing);
      if (var7.track() != null) {
         this.N.l = this.r.G.is("Album") ? var7.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE;
         float var8 = this.contentWidth();
         float var9 = dev.purxiy.features.spotify.SpotifyISO885913.reservedHeight(this.N);
         float var10 = this.T.target(this.o(var5, var2)).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
         var1.push();
         var1.translate(0.0F, var10);
         var1.pushAlpha(this.r.pausedAlpha(var7));
         float var11 = this.j.contentHeight(this.N);
         float var12 = var11 + 16.0F;
         float var13 = this.N.z ? this.contentHeight() - var12 : 0.0F;
         this.panel(var1, 0.0F, var13, var8, var12, 12.0F);
         this.j.render(var1, 14.0F, 8.0F, this.N, var7, var2.dt, var2.time);
         var1.popAlpha();
         var1.pop();
      }
   }

   private float o(long param1, dev.purxiy.hud.HudHelper_W param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:84 from source 73_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 4
      // 03: aload 3
      // 04: bipush 0
      // 05: lload 1
      // 06: lconst_0
      // 07: lcmp
      // 08: iflt 16
      // 0b: ifne 15
      // 0e: getfield dev/purxiy/e/w.mc Lnet/minecraft/class_310;
      // 11: ifnull 22
      // 14: aload 3
      // 15: bipush 0
      // 16: ifne 25
      // 19: getfield dev/purxiy/e/w.mc Lnet/minecraft/class_310;
      // 1c: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 1f: ifnonnull 24
      // 22: fconst_0
      // 23: freturn
      // 24: aload 3
      // 25: getfield dev/purxiy/e/w.mc Lnet/minecraft/class_310;
      // 28: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 2b: invokevirtual net/minecraft/class_329.method_1740 ()Lnet/minecraft/class_337;
      // 2e: checkcast dev/purxiy/loader/fabric/mixin/BossHealthOverlayAccessor
      // 31: invokeinterface dev/purxiy/loader/fabric/mixin/BossHealthOverlayAccessor.purxiy$events ()Ljava/util/Map; 1
      // 36: invokeinterface java/util/Map.size ()I 1
      // 3b: istore 5
      // 3d: iload 5
      // 3f: ifne 44
      // 42: fconst_0
      // 43: freturn
      // 44: aload 3
      // 45: getfield dev/purxiy/e/w.mc Lnet/minecraft/class_310;
      // 48: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 4b: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 4e: istore 6
      // 50: getstatic dev/purxiy/features/spotify/p.c J
      // 53: l2i
      // 54: istore 7
      // 56: bipush 0
      // 57: istore 8
      // 59: bipush 0
      // 5a: istore 9
      // 5c: iload 9
      // 5e: iload 5
      // 60: if_icmpge 8c
      // 63: iload 7
      // 65: bipush 5
      // 66: iadd
      // 67: lload 1
      // 68: lconst_1
      // 69: lcmp
      // 6a: ifle 89
      // 6d: istore 8
      // 6f: iinc 7 19
      // 72: iload 7
      // 74: lload 1
      // 75: lconst_1
      // 76: lcmp
      // 77: iflt 82
      // 7a: iload 6
      // 7c: bipush 3
      // 7d: idiv
      // 7e: if_icmplt 85
      // 81: bipush 0
      // 82: ifeq 8c
      // 85: iinc 9 1
      // 88: bipush 0
      // 89: ifeq 5c
      // 8c: lload 1
      // 8d: lconst_1
      // 8e: lcmp
      // 8f: iflt 6f
      // 92: invokestatic dev/purxiy/x/i.get ()Ldev/purxiy/x/i;
      // 95: astore 9
      // 97: aload 9
      // 99: iload 8
      // 9b: bipush 5
      // 9c: iadd
      // 9d: i2d
      // 9e: invokevirtual dev/purxiy/x/i.hudFromGui (D)F
      // a1: fstore 10
      // a3: aload 9
      // a5: ldc2_w 101.0
      // a8: invokevirtual dev/purxiy/x/i.hudFromGui (D)F
      // ab: fstore 11
      // ad: aload 0
      // ae: invokevirtual dev/purxiy/features/spotify/p.screenX ()F
      // b1: aload 0
      // b2: invokevirtual dev/purxiy/features/spotify/p.screenWidth ()F
      // b5: fconst_2
      // b6: fdiv
      // b7: fadd
      // b8: fstore 12
      // ba: fload 12
      // bc: aload 3
      // bd: getfield dev/purxiy/e/w.width F
      // c0: lload 1
      // c1: lconst_0
      // c2: lcmp
      // c3: ifle f0
      // c6: fconst_2
      // c7: fdiv
      // c8: fsub
      // c9: invokestatic java/lang/Math.abs (F)F
      // cc: fload 11
      // ce: aload 0
      // cf: invokevirtual dev/purxiy/features/spotify/p.screenWidth ()F
      // d2: fconst_2
      // d3: fdiv
      // d4: fadd
      // d5: lload 1
      // d6: lconst_0
      // d7: lcmp
      // d8: ifle e4
      // db: fcmpl
      // dc: ifle e1
      // df: fconst_0
      // e0: freturn
      // e1: fconst_0
      // e2: fload 10
      // e4: aload 0
      // e5: invokevirtual dev/purxiy/features/spotify/p.screenY ()F
      // e8: fsub
      // e9: invokestatic java/lang/Math.max (FF)F
      // ec: aload 0
      // ed: invokevirtual dev/purxiy/features/spotify/p.scale ()F
      // f0: fdiv
      // f1: freturn
      return 0.0F;
   }
   static {
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "z/éò\tÑ\u007f\u009c,l±_Ö\u0090\u0007\u00923ÄóA\u009aq\u0005©\u0018O\u0085\u0090\u0006WÇªï\u0002±\u0004°âÊ×\u0005Ä1\u0096\u0018\u0017\u0006#;\u0094òGÆ\u000eYÒxúb\u0010x\u008b\r)¼\u009c\u001b\u00ad";
      int var6 = "z/éò\tÑ\u007f\u009c,l±_Ö\u0090\u0007\u00923ÄóA\u009aq\u0005©\u0018O\u0085\u0090\u0006WÇªï\u0002±\u0004°âÊ×\u0005Ä1\u0096\u0018\u0017\u0006#;\u0094òGÆ\u000eYÒxúb\u0010x\u008b\r)¼\u009c\u001b\u00ad"
         .length();
      char var3 = 4;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var23 = var13;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var13;
                  var10004 = var8;
               } else {
                  var23 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var32 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                     case 0 -> 73;
                     case 1 -> 53;
                     case 2 -> 44;
                     case 3 -> 12;
                     case 4 -> 3;
                     case 5 -> 82;
                     default -> 105;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var23;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var32 = var23;
                     var10004 = var8;
                  }
               }
            }

            String var39 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[11];
                     long var0 = 88245509121647L;
                     long var29 = 1891687233891165795L ^ var0;
                     byte var20 = -1;
                     c = var29;
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "ÈØn» 8 ñ&öýg3Ò\u001e\u000fr_¡Ó¬\u0098pDÃP¼{@ \u008fDáE\u009cD\u001f;&\u0087&ô\u0080\n)";
                  var6 = "ÈØn» 8 ñ&öýg3Ò\u001e\u000fr_¡Ó¬\u0098pDÃP¼{@ \u008fDáE\u009cD\u001f;&\u0087&ô\u0080\n)".length();
                  var3 = 14;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
