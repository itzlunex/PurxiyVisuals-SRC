package dev.purxiy.features.zoom;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.module.FeatureModule;
import net.minecraft.class_310;
import net.minecraft.class_638;

public final class ZoomModule extends FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting x;
   public final dev.purxiy.core.setting.NumberSetting G;
   public final dev.purxiy.core.setting.NumberSetting X;
   public final dev.purxiy.core.setting.NumberSetting z;
   public final dev.purxiy.core.setting.NumberSetting t;
   public final dev.purxiy.core.setting.NumberSetting E;
   public final BooleanSetting e;
   public final BooleanSetting w;
   public final BooleanSetting R;
   public final BooleanSetting p;
   public final BooleanSetting o;
   public final BooleanSetting V;
   public final BooleanSetting l;
   private final ZoomHelper_T v;
   private class_638 m;
   private long s;
   private int r;
   private String u;
   private static final String[] a;
   private static final String[] b;

   public ZoomModule() {
      super("zoom", "Zoom", "A smooth lens, one key away", "zoom-in");
      this.v = new ZoomHelper_T();
      this.r = -1;
      this.u = "";
      this.setKey(67);
      this.enabledByDefault();
      this.section("Controls");
      String[] var128 = new String[2];
      var128[0] = "Hold";
      var128[1] = "Toggle";
      this.x = this.mode("activation", "Activation", "Hold the key or click to toggle", "Hold", var128);
      this.G = this.number("factor", "Zoom amount", "Starting magnification", 4.0, 1.25, 32.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.section("Animation");
      this.e = this.bool("smooth", "Smooth zoom", "Ease gently into and out of focus", true);
      this.X = this.number("duration", "Zoom in", "Time to settle into focus", 240.0, 80.0, 800.0, 10.0, dev.purxiy.core.setting.NumberSetting.a.unit(" ms"));
      this.X.visibleWhen(this.e::enabled);
      this.z = this.number("release_duration", "Zoom out", "Time to return to your normal view", 180.0, 80.0, 800.0, 10.0, dev.purxiy.core.setting.NumberSetting.a.unit(" ms"));
      this.z.visibleWhen(this.e::enabled);
      this.section("Scroll wheel");
      this.w = this.bool("scroll", "Scroll to adjust", "Fine-tune zoom without changing slots", true);
      this.t = this.number("scroll_speed", "Scroll step", "Magnification change per wheel notch", 0.15, 0.02, 0.5, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.t.visibleWhen(this.w::enabled);
      this.R = this.bool("invert_scroll", "Reverse scroll", "Scroll down to move closer", false);
      this.R.visibleWhen(this.w::enabled);
      this.p = this.bool("remember", "Remember zoom", "Keep your scrolled amount for next time", false);
      this.p.visibleWhen(this.w::enabled);
      this.section("Camera & display");
      this.o = this.bool("auto_sensitivity", "Adaptive sensitivity", "Keep aiming precise at every distance", true);
      this.E = this.number("sensitivity", "Aim speed", "Fine-tune mouse speed while zoomed", 1.0, 0.1, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.E.visibleWhen(this.o::enabled);
      this.V = this.bool("hide_hand", "Hide hand", "Keep held items out of the view", true);
      this.l = this.bool("indicator", "Zoom indicator", "A small magnification readout", true);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   @Override
   protected void onDisable() {
      this.v.reset();
   }

   private boolean t(long var1, class_310 var3, char var4) {
      long var5 = var1 << 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      if (this.enabled() && this.key() != -1) {
         class_310 var10000 = var3;
         boolean var10001 = false;
         if (var4 >= 0) {
            if (true) {
               if (var3.field_1687 == null) {
                  return false;
               }

               var10000 = var3;
            }

            var10001 = false;
         }

         if (var4 > 0) {
            if (!var10001) {
               if (var10000.field_1724 == null) {
                  return false;
               }

               var10000 = var3;
            }

            var10001 = false;
         }

         if (var1 > 1L) {
            if (!var10001) {
               if (!var10000.field_1724.method_5805()) {
                  return false;
               }

               var10000 = var3;
            }

            var10001 = false;
         }

         label54: {
            label82: {
               if (!var10001) {
                  if (var10000.field_1755 != null) {
                     return false;
                  }

                  var10000 = var3;
                  var10001 = false;
                  if (var1 < 0L) {
                     break label54;
                  }

                  if (false) {
                     break label82;
                  }
               }

               if (var10000.method_18506() != null) {
                  return false;
               }

               var10000 = var3;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (!var10000.method_1569()) {
               return false;
            }

            var10000 = var3;
         }

         if (var10000.field_1729.method_1613()) {
            return true;
         }
      }

      return false;
   }

   private boolean c(long var1, class_310 var3) {
      long var4;
      int var6;
      label47: {
         var4 = (var1 ^ 81885749088068L) >>> 16;
         var6 = (int)((var1 ^ 81885749088068L) << 48 >>> 48);
         boolean var7 = false;
         if (var3.field_1687 == this.m && this.key() == this.r) {
            Object var10000 = this;
            if (var1 > 1L) {
               var10000 = this.x.get();
            }

            if (((String)var10000).equals(this.u)) {
               break label47;
            }
         }

         this.v.reset();
         this.m = var3.field_1687;
         this.r = this.key();
         this.u = this.x.get();
      }

      boolean var8 = this.t(var4, var3, (char)var6);
      if (!var8) {
         this.v.cancel();
      }

      label50: {
         class_310 var9 = var3;
         boolean var10001 = false;
         if (var1 > 1L) {
            if (true) {
               if (var3.field_1687 == null) {
                  break label50;
               }

               var9 = var3;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var9.field_1724 == null) {
               break label50;
            }

            var9 = var3;
         }

         if (var9.method_1569()) {
            return var8;
         }
      }

      this.v.reset();
      return var8;
   }

   public void onKey(int var1, int var2) {
      long var3 = 37032667870528L;
      long var5 = var3 ^ 7240318845130L;
      boolean var7 = this.c(var5, class_310.method_1551());
      if (var1 == this.key() && var1 != -1) {
         if (var2 == 0) {
            this.v.release(this.x.is("Toggle"));
         } else if (var2 == 1 && var7) {
            int var8 = 1459857660 - 12070;
            int var9 = -1459857660 - -20654;
            int var10 = (int)var3;
            this.v.press(this.x.is("Toggle"), this.G.get());
         }
      }
   }

   public boolean onScroll(double var1, double var3) {
      long var5 = 57691425668977L;
      long var7 = var5 ^ 21181827615483L;
      if (this.c(var7, class_310.method_1551()) && this.v.active() && this.w.enabled()) {
         double var9 = var3 == 0.0 ? -var1 : var3;
         if (Double.isFinite(var9) && var9 != 0.0) {
            this.v.scroll(this.R.enabled() ? -var9 : var9, this.t.get());
            if (this.p.enabled()) {
               this.G.set(Double.valueOf(this.v.targetFactor()));
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void frame() {
      long var1 = 72891950153362L;
      long var3 = var1 ^ 111535626832664L;
      class_310 var5 = class_310.method_1551();
      this.c(var3, var5);
      long var6 = System.nanoTime();
      double var8 = this.s == 0L ? 0.0 : Math.max(0.0, (double)(var6 - this.s) / 1.0E9);
      this.s = var6;
      double var10 = !this.e.enabled() ? 0.0 : this.v.active() ? this.X.get() : this.z.get() / 1000.0;
      this.v.advance(var8, var10);
   }

   public double magnification() {
      return this.v.factor();
   }

   public boolean active() {
      return this.v.active();
   }

   public float presence() {
      return (float)Math.min(1.0, Math.log(this.magnification()) / Math.log(1.25));
   }

   public boolean hidesHand() {
      return this.V.enabled() && this.magnification() > 1.01;
   }

   public double mouseScale() {
      return this.o.enabled() && !(this.magnification() <= 1.0) ? (1.0 + (this.E.get() - 1.0) * (double)this.presence()) / this.magnification() : 1.0;
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 71009529113459L;
      long var6 = var2 ^ 33377227180554L;
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((var1x, var2x, var3) -> this.onKey(var1x, var3)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onScroll(100, this::onScroll));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onFov(100, var1x -> (double)dev.purxiy.features.zoom.ZoomHelper_T.zoomFov((float)var1x, this.magnification())));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onMouseScale(100, var1x -> var1x * this.mouseScale()));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onHideHand(this::hidesHand));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var1x -> {
         this.v.reset();
         this.m = null;
         this.s = 0L;
      }));
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      var1.onFrame(var4x -> {
         String var7;
         double var8;
         ModuleContext var10000;
         label17: {
            this.frame();
            boolean var6x = false;
            var10000 = var1;
            int var10001 = 201847800 - (char)-14823;
            int var10002 = -201847800;
            int var10003 = (char)-21191;
            if (var6 > 0L) {
               var7 = "zoom.magnification";
               var8 = this.magnification();
               if (var6x) {
                  break label17;
               }

               var1.metric(var7, var8);
               var10000 = var1;
               var10001 = 201847800 - (char)-14851;
               var10002 = -201847800 - -((char)-31370);
               var10003 = (int)var6;
            }

            var7 = "zoom.active";
            var8 = this.active() ? 1.0 : 0.0;
         }

         var10000.metric(var7, var8);
      });
      var1.onHud(var3 -> {
         if (dev.purxiy.loader.fabric.bridge.RenderBridge.drawing()) {
            dev.purxiy.features.zoom.ZoomZoomIn.render(this);
         }
      });
   }
   static {
      String[] var5 = new String[55];
      int var3 = 0;
      String var2 = "t\u008f\u009e\u0094$\u00962læ¶\u0087Ü\u001bZ%ìè)\u0098Ç»«ÿ\u0086§\\o.Ü¯\t'úÆ\u001e\fÏ\u0013°¤¦\u001aÞÁ\u00adÛ<\u000baÆ\u0083z\u001f/ª\u0089\u00ad:ÃrFHEc,ÃáÎ\u0003@~b\u0004\u001f\u000fó\u0084\tô×¢X:4µ¯{\rNÆSxQT aÅj\u001f\u0001W\u001fà=\fÂ\u0099ZXöªA\u0097\u008e\u0085ÏÄ¿ú<à\u009b\u0014~\u0014¹Û\u0018®¹\u00124\u0091\u0006\u001cÜ\u0007ýÞÏ\u0003Öõ°\u001b\u001e{ä¥7\u00857xØ;Ù1\u001f\u008eüóè\u001aG\u007f\u008e²Ü\\K~\u0017\u0019èG\u0093JKj\u0005µµÊ\\=\u0083\u001f\u0093§\u0005Gµ¬uü\u0083U\u008f%Kz\u0013uR/ çÍo\u0019·F\u0087ñK£\u0096\u008cq\u001e\\J)\u0098PG\u009dÖeª´¼t$\u0082¦!¹\u008a\u0094úvo¨*L·\u0089î\u0090°\u0000>ç§oCIÍ\u009crë\u0002¡ÅÚ\u0017¯\u0096P\u00148ã2g¦e\u007f¯\u0093r°ä2q\rç\u0010R\u0017é\u00108\u009f\u0003Ä\u001c÷u¯ð\u0002ô´\u008c\u009c\u007fJ\u0004á\u008e[½\ba\u008e\u008bèà§®ü\u0006,Ã×\u009bs\u0003\u000b\u000e\u0018ª/z\u0091²\u000fù\u0086S\u0006º\u0093£ÈÍ\u000f\u000eoÛ®\u0017®Õ¸¸9¡\u0081\u0096\u008c}\u0010ÐÉlÚ\u0004+fÒc½\f.8\u007fq¤\u001d:Ö`\u0010©03å\u000eÄåbÀ®\u0017øúç¢÷Y~\u001e³\u001d\u0002\u001fú7\u000e¼\u0005Ä\u008f\u008bÕ\u000f¥¿Î\u001b`\u00adÅ\u001fßE\u0081\u0092\u0000Úfp\u0085ò²×éJ¥Mû{P\n¸!QÇå¾gO\u0083Ð~\bÓ¬9ù\\\u000eý\u0015\u000b,?ó\u0004÷ð\u0018®·\u0090ÿ\r\u001dÍë\u0096\tç£\u0082y+çæ\u008d\u0016<\u0083â{¼¤$\u0095ãiºSê¯º<£!Ö\u009ehÛ'¾§\u00adÎ\u0085@Ü\t\u008fç=bV\u000b¸k®kåzÒO\u000b8M]«Ç\u008f¾\u009e\u0015Ñ\u0081J\u009cà9¾\"\u009cÉ\u001d\u009b\u009aP?òó\"µ! ¶*å3åDi\u008cÿ\u008e\u0090\u0019\u001aR9Ä®2\u001bBÎ\u0010\nå,\u0093ÜV\u0094ªÛ©bV\u009aÉä÷\té\u0095 ûVÄ\u0096\u0098¾\u0006Î\u0081ÝÕî\u0005\"$àY¾|ôU(ð»9å\fj\u001d\u0094$E%-.n¾¼¤G+\u000eônù¡\u0001\u000e\t\u0010\b\u001a£RK(@È\u0004\u008eñ\u0092R\b®ë¹RC\u007fê\u0091\u0007Ct\u000fâ\u0097k3\u0006ò~\u0011ã\r\b\fÔ¼Èt\u0090þ\u008boQ¨²a\twõ×Y\u0090áM\u0005à\b¯\u000f\u008d\u0094¹\u0099@à%`\u009bÑÑm\u0019w\u0095´\f¦\u0013\u0010ª\u0082\u0006 ®ñÞ\t\u000f>E\b\u001f\u0094îzÜQ\u009b\u000b¥4\u0003\u0093\u0010Ø\u000e`jg{×&\u001a\u007f\u008d\u00ad\u001bã^\u0000\u000b¡¿w\u009b\u0095LÜ\u0089Êàu\u000bz©\u0001\f3vl`Dý6\u0007Z\u008b\b\u001dz\u0094\"\f\u008cgç\u000fu\u0091H\u0086¡\u0011·^\nò©~Ð\u009a¡¸2fQ\rõ%±á%\u001fàH/[\u0006â°\t~1òk¢GW_$";
      int var4 = "t\u008f\u009e\u0094$\u00962læ¶\u0087Ü\u001bZ%ìè)\u0098Ç»«ÿ\u0086§\\o.Ü¯\t'úÆ\u001e\fÏ\u0013°¤¦\u001aÞÁ\u00adÛ<\u000baÆ\u0083z\u001f/ª\u0089\u00ad:ÃrFHEc,ÃáÎ\u0003@~b\u0004\u001f\u000fó\u0084\tô×¢X:4µ¯{\rNÆSxQT aÅj\u001f\u0001W\u001fà=\fÂ\u0099ZXöªA\u0097\u008e\u0085ÏÄ¿ú<à\u009b\u0014~\u0014¹Û\u0018®¹\u00124\u0091\u0006\u001cÜ\u0007ýÞÏ\u0003Öõ°\u001b\u001e{ä¥7\u00857xØ;Ù1\u001f\u008eüóè\u001aG\u007f\u008e²Ü\\K~\u0017\u0019èG\u0093JKj\u0005µµÊ\\=\u0083\u001f\u0093§\u0005Gµ¬uü\u0083U\u008f%Kz\u0013uR/ çÍo\u0019·F\u0087ñK£\u0096\u008cq\u001e\\J)\u0098PG\u009dÖeª´¼t$\u0082¦!¹\u008a\u0094úvo¨*L·\u0089î\u0090°\u0000>ç§oCIÍ\u009crë\u0002¡ÅÚ\u0017¯\u0096P\u00148ã2g¦e\u007f¯\u0093r°ä2q\rç\u0010R\u0017é\u00108\u009f\u0003Ä\u001c÷u¯ð\u0002ô´\u008c\u009c\u007fJ\u0004á\u008e[½\ba\u008e\u008bèà§®ü\u0006,Ã×\u009bs\u0003\u000b\u000e\u0018ª/z\u0091²\u000fù\u0086S\u0006º\u0093£ÈÍ\u000f\u000eoÛ®\u0017®Õ¸¸9¡\u0081\u0096\u008c}\u0010ÐÉlÚ\u0004+fÒc½\f.8\u007fq¤\u001d:Ö`\u0010©03å\u000eÄåbÀ®\u0017øúç¢÷Y~\u001e³\u001d\u0002\u001fú7\u000e¼\u0005Ä\u008f\u008bÕ\u000f¥¿Î\u001b`\u00adÅ\u001fßE\u0081\u0092\u0000Úfp\u0085ò²×éJ¥Mû{P\n¸!QÇå¾gO\u0083Ð~\bÓ¬9ù\\\u000eý\u0015\u000b,?ó\u0004÷ð\u0018®·\u0090ÿ\r\u001dÍë\u0096\tç£\u0082y+çæ\u008d\u0016<\u0083â{¼¤$\u0095ãiºSê¯º<£!Ö\u009ehÛ'¾§\u00adÎ\u0085@Ü\t\u008fç=bV\u000b¸k®kåzÒO\u000b8M]«Ç\u008f¾\u009e\u0015Ñ\u0081J\u009cà9¾\"\u009cÉ\u001d\u009b\u009aP?òó\"µ! ¶*å3åDi\u008cÿ\u008e\u0090\u0019\u001aR9Ä®2\u001bBÎ\u0010\nå,\u0093ÜV\u0094ªÛ©bV\u009aÉä÷\té\u0095 ûVÄ\u0096\u0098¾\u0006Î\u0081ÝÕî\u0005\"$àY¾|ôU(ð»9å\fj\u001d\u0094$E%-.n¾¼¤G+\u000eônù¡\u0001\u000e\t\u0010\b\u001a£RK(@È\u0004\u008eñ\u0092R\b®ë¹RC\u007fê\u0091\u0007Ct\u000fâ\u0097k3\u0006ò~\u0011ã\r\b\fÔ¼Èt\u0090þ\u008boQ¨²a\twõ×Y\u0090áM\u0005à\b¯\u000f\u008d\u0094¹\u0099@à%`\u009bÑÑm\u0019w\u0095´\f¦\u0013\u0010ª\u0082\u0006 ®ñÞ\t\u000f>E\b\u001f\u0094îzÜQ\u009b\u000b¥4\u0003\u0093\u0010Ø\u000e`jg{×&\u001a\u007f\u008d\u00ad\u001bã^\u0000\u000b¡¿w\u009b\u0095LÜ\u0089Êàu\u000bz©\u0001\f3vl`Dý6\u0007Z\u008b\b\u001dz\u0094\"\f\u008cgç\u000fu\u0091H\u0086¡\u0011·^\nò©~Ð\u009a¡¸2fQ\rõ%±á%\u001fàH/[\u0006â°\t~1òk¢GW_$"
         .length();
      char var1 = 4;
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
                     case 0 -> 73;
                     case 1 -> 109;
                     case 2 -> 20;
                     case 3 -> 46;
                     case 4 -> 91;
                     case 5 -> 91;
                     default -> 76;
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
                     b = new String[55];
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

                  var2 = "÷>ú\"\nÿªù$(\u0006]\"/\"Û4";
                  var4 = "÷>ú\"\nÿªù$(\u0006]\"/\"Û4".length();
                  var1 = '\n';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
