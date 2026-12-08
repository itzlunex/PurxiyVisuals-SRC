package dev.purxiy.features.keybinds;

import dev.purxiy.loader.fabric.FabricMenu;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricCLICK;
import dev.purxiy.loader.fabric.FabricListener_W;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11908;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;

final class KeybindsScreen extends class_437 {
   private final class_437 e;
   private final Map<String, KeybindsScreen.Inner_e> H;
   private final List<class_4185> v;
   private final List<String> K;
   private String s;
   private String M;
   private String I;
   private String S;
   private int y;
   private class_4185 Y;
   private class_4185 R;
   public static int k;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long f;

   KeybindsScreen() {
      super(class_2561.method_43470("Keybinds"));
      this.e = ModuleBridge.menu();
      this.H = new LinkedHashMap<>();
      this.v = new ArrayList<>();
      this.K = new ArrayList<>();
      this.s = "";
      this.M = "";
      this.I = "";
   }

   protected void method_25426() {
      long var1 = 127375259799402L;
      long var3 = var1 ^ 109899642443059L;
      long var5 = var1 ^ 110713811171505L;
      long var7 = var1 ^ 60976940651717L;
      long var10001 = var1 ^ 47206493222773L;
      int var9 = (int)((var1 ^ 47206493222773L) >>> 48);
      int var10 = (int)((var1 ^ 47206493222773L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      this.v.clear();
      this.S = null;
      int var12 = Math.min(520, this.field_22789 - 24);
      int var13 = (this.field_22789 - var12) / 2;
      class_342 var14 = new class_342(this.field_22793, var13, 40, var12, 20, class_2561.method_43470("Search bindings"));
      int var15 = 585227550 + (char)-4439;
      var14.method_47404(class_2561.method_43470("Search bindings"));
      var14.method_1880(80);
      var14.method_1852(this.s);
      var14.method_1863(var3x -> {
         long var10001x = var5 ^ 86168035168196L;
         int var4 = (int)((var5 ^ 86168035168196L) >>> 48);
         int var5x = (int)((var5 ^ 86168035168196L) << 16 >>> 32);
         int var6 = (int)(var10001x << 48 >>> 48);
         this.s = var3x;
         this.y = 0;
         this.p((char)var4, var5x, var6);
      });
      this.method_37063(var14);
      this.Y = (class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Previous"), var3x -> {
         long var10001x = var3 ^ 80380839617094L;
         int var4 = (int)((var3 ^ 80380839617094L) >>> 48);
         int var5x = (int)((var3 ^ 80380839617094L) << 16 >>> 32);
         int var6 = (int)(var10001x << 48 >>> 48);
         this.y--;
         this.p((char)var4, var5x, var6);
      }).method_46434(var13, this.field_22790 - 28, 85, 20).method_46431());
      this.R = (class_4185)this.method_37063(FabricCLICK.builder(class_2561.method_43470("Next"), var3x -> {
         long var10001x = var7 ^ 32548648477616L;
         int var4 = (int)((var7 ^ 32548648477616L) >>> 48);
         int var5x = (int)((var7 ^ 32548648477616L) << 16 >>> 32);
         int var6 = (int)(var10001x << 48 >>> 48);
         this.y++;
         this.p((char)var4, var5x, var6);
      }).method_46434(var13 + var12 - 85, this.field_22790 - 28, 85, 20).method_46431());
      int var16 = 585227550 + (char)-4445;
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Back"), var1x -> this.method_25419())
            .method_46434(this.field_22789 / 2 - 40, this.field_22790 - 28, 80, 20)
            .method_46431()
      );
      this.p((char)var9, var10, var11);
   }
   private List e(long var1) {
      LinkedHashMap var6 = new LinkedHashMap();
      boolean var5 = false;
      Iterator var7 = dev.purxiy.loader.fabric.FabricMenu.bound().iterator();

      while (true) {
         if (var7.hasNext()) {
            FabricMenu.v var8 = (FabricMenu.v)var7.next();
            if (var1 >= 0L) {
               if (var5) {
                  return List.copyOf(var6.values());
               }

               var6.put(var8.id(), var8);
            }

            if (!var5) {
               continue;
            }
         }

         do {
            Collection<KeybindsScreen.Inner_e> var10 = this.H.values();
            if (var1 >= 0L) {
               var10.removeIf(var2 -> {
                  boolean var3x = false;
                  return var2.L < System.currentTimeMillis();
               });
               this.H.forEach((var1x, var2) -> var6.putIfAbsent(var1x, var2.l));
               return List.copyOf(var6.values());
            }

            FabricMenu.v var9 = (FabricMenu.v)(Object)var10;
            if (var1 >= 0L) {
               if (var5) {
                  return List.copyOf(var6.values());
               }

               var6.put(var9.id(), var9);
            }
         } while (!var5);
      }
   }

   private void p(char var1, int var2, int var3) {
      int var10002 = 0;
      List<class_4185> var30 = null;
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 79043462761050L;
      long var8 = var4 ^ 6631862249165L;
      long var10 = var4 ^ 110334186203154L;
      this.S = null;
      this.v.forEach(var1x -> this.method_37066(var1x));
      this.v.clear();
      this.K.clear();
      byte var12 = 0;
      List<FabricMenu.v> var13 = this.e(var6);
      this.I = var13.toString() + this.H.keySet();
      List<FabricMenu.v> var14 = var13.stream()
         .filter(var1x -> (var1x.title() + " " + var1x.action()).toLowerCase(Locale.ROOT).contains(this.s.strip().toLowerCase(Locale.ROOT)))
         .toList();
      HashMap<Integer, Integer> var15 = new HashMap<>();

      for (FabricMenu.v var17 : dev.purxiy.loader.fabric.FabricMenu.bound()) {
         var15.merge(var17.key(), 1, Integer::sum);
         if (var12 != 0) {
            break;
         }
      }

      int var27 = Math.max(1, (this.field_22790 - a(9375, 6843827298119499537L ^ var4)) / a(120, 8730179433753123825L ^ var4));
      int var28 = Math.min(a(24401, 8535139484175418577L ^ var4), this.field_22789 - a(6234, 2011781462091531218L ^ var4));
      int var18 = (this.field_22789 - var28) / 2;
      this.y = Math.clamp((long)this.y, 0, Math.max(0, (var14.size() - 1) / var27));
      int var10001 = this.y;
      if (var12 == 0) {
         var10001 = this.y > 0 ? 1 : 0;
      }

      label105: {
         this.Y.field_22763 = ((var10001) != 0);
         var10001 = this.y;
         if (var1 >= 0) {
            var10001 = this.y + 1;
            if (var12 != 0) {
               break label105;
            }

            var10001 *= var27;
         }

         var10001 = var10001 < var14.size() ? 1 : 0;
      }

      this.R.field_22763 = ((var10001) != 0);
      int var19 = a(2750, 2016119452000784692L ^ var4);

      for (FabricMenu.v var21 : var14.subList(this.y * var27, Math.min(var14.size(), (this.y + 1) * var27))) {
         String var35 = null;
         String var33 = null;
         byte var22;
         String var37;
         String var10000;
         label95: {
            label94: {
               label117: {
                  var22 = ((this.H.containsKey(var21.id())) ? (byte)1 : (byte)0);
                  var10000 = var21.title();
                  var33 = var21.action();
                  var10002 = var15.getOrDefault(var21.key(), 0);
                  byte var10003 = var12;
                  if (var1 >= 0) {
                     if (var12 != 0) {
                        break label117;
                     }

                     var10003 = 1;
                  }

                  if (var10002 <= var10003) {
                     break label94;
                  }

                  var10002 = var22;
               }

               if (var10002 == 0) {
                  var37 = a(1017103200 + (char)-1727, 1017103200 + (char)-13032, (int)var4);
                  break label95;
               }
            }

            var37 = "";
         }

         label82: {
            String var25 = var37;
            String var26 = var33;
            String var23 = var10000 + a(1017103200 + (char)-1716, -1017234270 - -((char)-15020), (int)var4) + var26 + var25;
            this.K.add(this.field_22793.method_27523(var23, Math.max(a(27616, 6631050692864503916L ^ var4), var28 - a(24726, 4467197516407372573L ^ var4))));
            var10001 = var22;
            if (var12 == 0) {
               if (var22 != 0) {
                  var35 = a(1017103200 + (char)-1719, -1017103200 + -((char)-2664), (int)var4);
                  break label82;
               }

               var10001 = var21.key();
            }

            var35 = dev.purxiy.loader.fabric.FabricMenu.keyName(var10001);
         }

         class_4185 var24 = (class_4185)this.method_37063(
            FabricCLICK.builder(class_2561.method_43470(var35), var4x -> {
                  this.S = var21.id();
                  var4x.method_25355(class_2561.method_43470(a(291106470 - (char)-9738, -291106470 - -((char)-13477), (int)var10)));
               })
               .method_46434(
                  var18 + var28 - a(3860, 3143392833437144215L ^ var4), var19, a(17733, 5190682678072925896L ^ var4), a(26703, 4780243401927095245L ^ var4)
               )
               .method_46431()
         );
         var10001 = var22;
         if (var12 == 0) {
            var10001 = var22 == 0 ? 1 : 0;
         }

         var24.field_22763 = ((var10001) != 0);
         byte var29 = var12;
         if (var3 >= 0) {
            if (var12 == 0) {
               this.v.add(var24);
               if (var1 >= 0) {
                  if (var21.removable()) {
                     label69: {
                        var30 = this.v;
                        int var38 = var22;
                        if (var2 > 0) {
                           if (var22 != 0) {
                              var37 = a(1017103200 + (char)-1724, 1017103200 + (char)-8962, (int)var4);
                              break label69;
                           }

                           var38 = 1017103200 + (char)-1709;
                        }

                        var37 = a(var38, 1017234270 - (char)-3709, (int)var4);
                     }

                     var30.add(
                        (class_4185)this.method_37063(
                           FabricCLICK.builder(class_2561.method_43470(var37), var5 -> {
                                 String var12x = null;
                                 long var10001x = var8 ^ 6631862249165L;
                                 int var6x = (int)((var8 ^ 6631862249165L) >>> 48);
                                 int var7 = (int)((var8 ^ 6631862249165L) << 16 >>> 32);
                                 int var8x = (int)(var10001x << 48 >>> 48);
                                 boolean var9 = false;

                                 try {
                                    int var10000x;
                                    label48: {
                                       label47: {
                                          label56: {
                                             dev.purxiy.loader.fabric.FabricMenu.set(var21.id(), var22 != 0 ? this.H.get(var21.id()).l.key() : -1);
                                             var10000x = 0;
                                             if (var8 > 0L) {
                                                if (true) {
                                                   if (var22 == 0) {
                                                      break label56;
                                                   }

                                                   this.H.remove(var21.id());
                                                }

                                                var10000x = 0;
                                             }

                                             if (var8 < 1L) {
                                                break label48;
                                             }

                                             if (var10000x == 0) {
                                                break label47;
                                             }
                                          }

                                          this.H.put(var21.id(), new KeybindsScreen.Inner_e(var21, System.currentTimeMillis() + f));
                                       }

                                       var10000x = var22;
                                    }

                                    label33: {
                                       if (var8 >= 1L) {
                                          if (var10000x != 0) {
                                             var12x = a(627825300 - 16407, -627825300 + -3488, (int)var8);
                                             break label33;
                                          }

                                          var10000x = 627825300 - 16433;
                                       }

                                       var12x = a(var10000x, 627825300 + 7707, (int)var8);
                                    }

                                    FabricListener_W.play(var12x);
                                    this.M = "";
                                    this.p((char)var6x, var7, var8x);
                                 } catch (Exception var11) {
                                    this.M = a(627825300 - 16423, 627825300 - 4519, (int)var8);
                                 }
                              })
                              .method_46434(
                                 var18 + var28 - a(27712, 2030516274424248271L ^ var4),
                                 var19,
                                 a(13090, 938417432604158115L ^ var4),
                                 a(26703, 4780243401927095245L ^ var4)
                              )
                              .method_46431()
                        )
                     );
                  }

                  var19 += 26;
               }
            }

            var29 = var12;
         }

         if (var29 != 0) {
            break;
         }
      }
   }

   public boolean method_25404(class_11908 var1) {
      long var2 = 55938562002540L;
      long var10001 = var2 ^ 118575276848755L;
      int var4 = (int)((var2 ^ 118575276848755L) >>> 48);
      int var5 = (int)((var2 ^ 118575276848755L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      if (this.S == null) {
         return super.method_25404(var1);
      } else {
         String var7 = this.S;
         this.S = null;
         if (var1.comp_4795() != 256) {
            try {
               int var8 = var1.comp_4795() != 261 && var1.comp_4795() != 259 ? var1.comp_4795() : -1;
               dev.purxiy.loader.fabric.FabricMenu.set(var7, var8);
               int var13 = 907921890 + 17686;
               int var16 = (int)var2;
               FabricListener_W.play("KEY_SET");
               this.M = "";
            } catch (Exception var9) {
               String var11;
               if (var7.equals("menu")) {
                  int var12 = -907921890 + -27470;
                  var11 = "The menu must keep a key.";
               } else {
                  int var10 = -907921890 + -27466;
                  var11 = "Could not save this key.";
               }

               this.M = var11;
            }
         }

         this.p((char)var4, var5, var6);
         return true;
      }
   }

   public void method_25393() {
      long var1 = 54797388359674L;
      long var3 = var1 ^ 51689864582591L;
      long var10001 = var1 ^ 115316675928037L;
      int var5 = (int)((var1 ^ 115316675928037L) >>> 48);
      int var6 = (int)((var1 ^ 115316675928037L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      if (this.S == null && !this.I.equals(this.e(var3).toString() + this.H.keySet())) {
         this.p((char)var5, var6, var7);
      }
   }

   public void method_25419() {
      FabricListener_W.play("CLOSE");
      this.field_22787.method_1507(this.e);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      var1.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 15, -1);
      int var7 = (this.field_22789 - Math.min(520, this.field_22789 - 24)) / 2;

      for (int var8 = 0; var8 < this.K.size(); var8++) {
         var1.method_25303(this.field_22793, this.K.get(var8), var7, 82 + var8 * 26, -2236963);
      }

      if (this.K.isEmpty()) {
         var1.method_27534(this.field_22793, class_2561.method_43470("No bound keys"), this.field_22789 / 2, 85, -4473925);
      }

      if (!this.M.isEmpty()) {
         var1.method_27534(this.field_22793, class_2561.method_43470(this.M), this.field_22789 / 2, this.field_22790 - 50, -34953);
      }
   }
   static {
      String[] var13 = new String[21];
      int var11 = 0;
      String var10 = "Ï\u0099ÿ\"t\u0014¢\u0096.(³t\u008c\fV\u0091Þ^ù>ãÙ®\u0084\r@CT¥òYã\\\u0089:M2G\fÅ®ßeu\u0000x[\u0084r\u0010ₕ\u0019îË>ÃW¨îöó0Ð\u0081$§J\u0018rE\u0093&Ü½w\u0090ö\u0004Ú]\u0098\u0098\u0007hß.¶Ð¶Ý\u0004<û =\u0018þEÙ¹°g:ø=åÑÍÀ;ßwï\u0082ß¥'ª6ê\u000f¤K\u0094-\u0088`\u0094Tr\u0092\u0091¬%\u001c+\u0004\u0089\u0095\u0080ª\b\u0092üQË!¨®\u009a\b\u0010}e\u001a8\u0005\u009c\u000e\u0003\u0003q<\u0005\t<\u001dît\nô\u0093_l<ö·#©Ü\u0004?\u0081\u0011s\u0007è\u009e>\u009eÒ³\u009d\r{\u0086\u0090Ïm3ë\u0086S\u000bÔ*±\u000f\u000f¦á\u0090&×A¢ÈLÆwÏgv";
      int var12 = "Ï\u0099ÿ\"t\u0014¢\u0096.(³t\u008c\fV\u0091Þ^ù>ãÙ®\u0084\r@CT¥òYã\\\u0089:M2G\fÅ®ßeu\u0000x[\u0084r\u0010ₕ\u0019îË>ÃW¨îöó0Ð\u0081$§J\u0018rE\u0093&Ü½w\u0090ö\u0004Ú]\u0098\u0098\u0007hß.¶Ð¶Ý\u0004<û =\u0018þEÙ¹°g:ø=åÑÍÀ;ßwï\u0082ß¥'ª6ê\u000f¤K\u0094-\u0088`\u0094Tr\u0092\u0091¬%\u001c+\u0004\u0089\u0095\u0080ª\b\u0092üQË!¨®\u009a\b\u0010}e\u001a8\u0005\u009c\u000e\u0003\u0003q<\u0005\t<\u001dît\nô\u0093_l<ö·#©Ü\u0004?\u0081\u0011s\u0007è\u009e>\u009eÒ³\u009d\r{\u0086\u0090Ïm3ë\u0086S\u000bÔ*±\u000f\u000f¦á\u0090&×A¢ÈLÆwÏgv"
         .length();
      char var9 = 24;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var34 = var21;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var21;
                  var10004 = var14;
               } else {
                  var34 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var45 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var14 % 7) {
                     case 0 -> 16;
                     case 1 -> 5;
                     case 2 -> 90;
                     case 3 -> 95;
                     case 4 -> 127;
                     case 5 -> 122;
                     default -> 69;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var34;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var45 = var34;
                     var10004 = var14;
                  }
               }
            }

            String var52 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[21];
                     long var0 = 42931242205642L;
                     long[] var6 = new long[12];
                     int var3 = 0;
                     String var4 = "z\u008b.\u009aÇmh\u00ad½Ò\u009cõdÙ\u0082v\u0085\u0093ÔñÃ\u0080ú\u001fq\u0093¤V°hâ>¡CÉè\u0096¦Æ¹W\u001aü\u0091i\u009a\u008eT¤d|D\u009då\u0089\u00adÂ\u000b\u0083\r\u0086a'yÇb¼Èaê\u008a\f\u0098\u008b/\u008aÜ©íô";
                     int var5 = "z\u008b.\u009aÇmh\u00ad½Ò\u009cõdÙ\u0082v\u0085\u0093ÔñÃ\u0080ú\u001fq\u0093¤V°hâ>¡CÉè\u0096¦Æ¹W\u001aü\u0091i\u009a\u008eT¤d|D\u009då\u0089\u00adÂ\u000b\u0083\r\u0086a'yÇb¼Èaê\u008a\f\u0098\u008b/\u008aÜ©íô"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var40 ^ var0;
                           switch (var53) {
                              case 0:
                                 var19[var28] = var56;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[12];
                                    long var42 = 42931242209858L ^ var0;
                                    byte var31 = -1;
                                    f = var42;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var56;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "W\u00974d°\u0081¿\få\u0083²y¯IÑ8";
                                 var5 = "W\u00974d°\u0081¿\få\u0083²y¯IÑ8".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "mt\u0080×\u0092\u008c\u0004Ê¦h\r";
                  var12 = "mt\u0080×\u0092\u008c\u0004Ê¦h\r".length();
                  var9 = 6;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -15169) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 200;
            case 1 -> 242;
            case 2 -> 42;
            case 3 -> 32;
            case 4 -> 207;
            case 5 -> 53;
            case 6 -> 177;
            case 7 -> 68;
            case 8 -> 116;
            case 9 -> 106;
            case 10 -> 238;
            case 11 -> 110;
            case 12 -> 135;
            case 13 -> 228;
            case 14 -> 67;
            case 15 -> 158;
            case 16 -> 141;
            case 17 -> 71;
            case 18 -> 129;
            case 19 -> 182;
            case 20 -> 8;
            case 21 -> 185;
            case 22 -> 167;
            case 23 -> 114;
            case 24 -> 120;
            case 25 -> 16;
            case 26 -> 203;
            case 27 -> 19;
            case 28 -> 246;
            case 29 -> 143;
            case 30 -> 85;
            case 31 -> 99;
            case 32 -> 113;
            case 33 -> 254;
            case 34 -> 104;
            case 35 -> 224;
            case 36 -> 231;
            case 37 -> 195;
            case 38 -> 79;
            case 39 -> 217;
            case 40 -> 160;
            case 41 -> 170;
            case 42 -> 12;
            case 43 -> 4;
            case 44 -> 159;
            case 45 -> 220;
            case 46 -> 132;
            case 47 -> 221;
            case 48 -> 74;
            case 49 -> 192;
            case 50 -> 89;
            case 51 -> 75;
            case 52 -> 43;
            case 53 -> 50;
            case 54 -> 136;
            case 55 -> 193;
            case 56 -> 0;
            case 57 -> 225;
            case 58 -> 62;
            case 59 -> 235;
            case 60 -> 94;
            case 61 -> 133;
            case 62 -> 181;
            case 63 -> 26;
            case 64 -> 157;
            case 65 -> 63;
            case 66 -> 137;
            case 67 -> 180;
            case 68 -> 41;
            case 69 -> 121;
            case 70 -> 178;
            case 71 -> 187;
            case 72 -> 27;
            case 73 -> 239;
            case 74 -> 31;
            case 75 -> 23;
            case 76 -> 83;
            case 77 -> 92;
            case 78 -> 198;
            case 79 -> 184;
            case 80 -> 247;
            case 81 -> 202;
            case 82 -> 127;
            case 83 -> 212;
            case 84 -> 102;
            case 85 -> 255;
            case 86 -> 189;
            case 87 -> 52;
            case 88 -> 152;
            case 89 -> 105;
            case 90 -> 17;
            case 91 -> 11;
            case 92 -> 117;
            case 93 -> 84;
            case 94 -> 208;
            case 95 -> 154;
            case 96 -> 232;
            case 97 -> 128;
            case 98 -> 88;
            case 99 -> 70;
            case 100 -> 215;
            case 101 -> 56;
            case 102 -> 240;
            case 103 -> 138;
            case 104 -> 216;
            case 105 -> 13;
            case 106 -> 219;
            case 107 -> 190;
            case 108 -> 28;
            case 109 -> 213;
            case 110 -> 142;
            case 111 -> 227;
            case 112 -> 126;
            case 113 -> 168;
            case 114 -> 171;
            case 115 -> 155;
            case 116 -> 186;
            case 117 -> 46;
            case 118 -> 5;
            case 119 -> 125;
            case 120 -> 97;
            case 121 -> 161;
            case 122 -> 69;
            case 123 -> 130;
            case 124 -> 210;
            case 125 -> 149;
            case 126 -> 3;
            case 127 -> 183;
            case 128 -> 109;
            case 129 -> 10;
            case 130 -> 1;
            case 131 -> 233;
            case 132 -> 34;
            case 133 -> 179;
            case 134 -> 36;
            case 135 -> 58;
            case 136 -> 112;
            case 137 -> 15;
            case 138 -> 236;
            case 139 -> 30;
            case 140 -> 174;
            case 141 -> 214;
            case 142 -> 123;
            case 143 -> 248;
            case 144 -> 49;
            case 145 -> 24;
            case 146 -> 82;
            case 147 -> 98;
            case 148 -> 153;
            case 149 -> 40;
            case 150 -> 111;
            case 151 -> 33;
            case 152 -> 22;
            case 153 -> 64;
            case 154 -> 222;
            case 155 -> 253;
            case 156 -> 18;
            case 157 -> 218;
            case 158 -> 60;
            case 159 -> 118;
            case 160 -> 37;
            case 161 -> 206;
            case 162 -> 139;
            case 163 -> 147;
            case 164 -> 47;
            case 165 -> 35;
            case 166 -> 176;
            case 167 -> 148;
            case 168 -> 122;
            case 169 -> 14;
            case 170 -> 245;
            case 171 -> 241;
            case 172 -> 124;
            case 173 -> 199;
            case 174 -> 229;
            case 175 -> 140;
            case 176 -> 119;
            case 177 -> 252;
            case 178 -> 156;
            case 179 -> 251;
            case 180 -> 87;
            case 181 -> 151;
            case 182 -> 45;
            case 183 -> 20;
            case 184 -> 57;
            case 185 -> 244;
            case 186 -> 77;
            case 187 -> 25;
            case 188 -> 39;
            case 189 -> 144;
            case 190 -> 54;
            case 191 -> 7;
            case 192 -> 223;
            case 193 -> 103;
            case 194 -> 95;
            case 195 -> 145;
            case 196 -> 78;
            case 197 -> 96;
            case 198 -> 66;
            case 199 -> 59;
            case 200 -> 86;
            case 201 -> 188;
            case 202 -> 162;
            case 203 -> 38;
            case 204 -> 108;
            case 205 -> 146;
            case 206 -> 101;
            case 207 -> 226;
            case 208 -> 44;
            case 209 -> 165;
            case 210 -> 250;
            case 211 -> 237;
            case 212 -> 249;
            case 213 -> 51;
            case 214 -> 21;
            case 215 -> 211;
            case 216 -> 55;
            case 217 -> 175;
            case 218 -> 169;
            case 219 -> 173;
            case 220 -> 209;
            case 221 -> 201;
            case 222 -> 6;
            case 223 -> 163;
            case 224 -> 90;
            case 225 -> 100;
            case 226 -> 61;
            case 227 -> 204;
            case 228 -> 205;
            case 229 -> 80;
            case 230 -> 230;
            case 231 -> 76;
            case 232 -> 150;
            case 233 -> 172;
            case 234 -> 131;
            case 235 -> 9;
            case 236 -> 166;
            case 237 -> 191;
            case 238 -> 72;
            case 239 -> 234;
            case 240 -> 73;
            case 241 -> 164;
            case 242 -> 243;
            case 243 -> 81;
            case 244 -> 65;
            case 245 -> 194;
            case 246 -> 48;
            case 247 -> 196;
            case 248 -> 107;
            case 249 -> 93;
            case 250 -> 29;
            case 251 -> 134;
            case 252 -> 115;
            case 253 -> 2;
            case 254 -> 197;
            default -> 91;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25493;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static record Inner_e(FabricMenu.v l, long L) {
      public FabricMenu.v binding() {
         return this.l;
      }

      public long until() {
         return this.L;
      }
   }
}
