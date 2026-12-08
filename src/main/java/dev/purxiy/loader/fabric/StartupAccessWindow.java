package dev.purxiy.loader.fabric;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Desktop.Action;
import java.awt.datatransfer.StringSelection;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

final class StartupAccessWindow implements AutoCloseable {
   private JFrame W;
   private JLabel H;
   private JLabel N;
   private JButton V;
   private JTextField o;
   private JButton Z;
   private JButton f;
   private final CompletableFuture<Void> J = new CompletableFuture<>();
   public static int O;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   void open(Runnable var1) throws Exception {
      long var2 = 6292884194175L;
      int var4 = (int)((var2 ^ 92633100689211L) >>> 32);
      long var5 = (var2 ^ 92633100689211L) << 32 >>> 32;
      SwingUtilities.invokeAndWait(
         () -> {
            long var5x = (long)var4 << 32 | var5 << 32 >>> 32;
            long var7 = var5x ^ 20657592995533L;

            try {
               UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception var16) {
            }

            Color var9 = new Color(a(15059, 8729484008209039214L ^ var5x), a(12943, 4117590424612976433L ^ var5x), a(15624, 2243070848021051558L ^ var5x));
            Color var10 = new Color(a(3017, 8631195814034050681L ^ var5x), a(19860, 8059469617707468846L ^ var5x), a(29189, 3757945360107501492L ^ var5x));
            Color var11 = new Color(a(474, 3874485458443437164L ^ var5x), a(10688, 8533078019773836397L ^ var5x), a(25172, 480600691513518072L ^ var5x));
            this.W = new JFrame(a(30408240 + (char)-9718, 30408240 + (char)-28112, (int)var5x));
            this.W.setDefaultCloseOperation(0);
            this.W.addWindowListener(new WindowAdapter() {
               private static final String a;

               @Override
               public void windowClosing(WindowEvent var1) {
                  long var2 = 85210869554494L;
                  StartupAccessWindow.this.J.completeExceptionally(new CancellationException(a));
               }
               static {
                  _vf_static: {
                  char[] var10001 = "\u001c\u000bj\u0011\u0014E\u0004o\u001cj\r\u0003U\u0018#\u001ao".toCharArray();
                  int var10003 = var10001.length;
                  int var0 = 0;
                  char[] var10 = var10001;
                  int var3 = var10003;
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
                        case 0 -> 79;
                        case 1 -> 127;
                        case 2 -> 11;
                        case 3 -> 99;
                        case 4 -> 96;
                        case 5 -> 48;
                        default -> 116;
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
            });
            JPanel var12 = new JPanel();
            var12.setBackground(var9);
            var12.setBorder(
               new EmptyBorder(
                  a(7986, 7752430989537385095L ^ var5x),
                  a(19092, 6482817597429894972L ^ var5x),
                  a(18255, 9133326798396211959L ^ var5x),
                  a(2254, 4904048022540520812L ^ var5x)
               )
            );
            var12.setLayout(new BoxLayout(var12, 1));
            JLabel var13 = new JLabel(a(30408240 + (char)-9726, 30408240 + (char)-30672, (int)var5x));
            var13.setForeground(var10);
            var13.setFont(new Font(a(30408240 + (char)-9715, 30408240 + (char)-13850, (int)var5x), 1, a(28064, 8969710213512849418L ^ var5x)));
            var12.add(var13);
            var12.add(Box.createVerticalStrut(a(20281, 7996080764036926080L ^ var5x)));
            JLabel var14 = new JLabel(a(30408240 + (char)-9730, -30408240 + -((char)-25261), (int)var5x));
            var14.setForeground(var11);
            var14.setFont(new Font(a(30408240 + (char)-9723, 30408240 + (char)-20555, (int)var5x), 0, a(821, 8076566645097006726L ^ var5x)));
            var12.add(var14);
            var12.add(Box.createVerticalStrut(a(24374, 4396060613634972297L ^ var5x)));
            this.H = new JLabel(a(30408240 + (char)-9725, -30408240 + -((char)-14467), (int)var5x));
            this.H.setForeground(var10);
            this.H.setFont(new Font(a(30408240 + (char)-9723, 30408240 + (char)-20555, (int)var5x), 0, a(19655, 6611529386011543918L ^ var5x)));
            var12.add(this.H);
            var12.add(Box.createVerticalStrut(a(16514, 5838352044962792761L ^ var5x)));
            this.N = new JLabel(a(30408240 + (char)-9732, 30408240 + (char)-8153, (int)var5x));
            this.N.setForeground(var11);
            this.N.setFont(new Font(a(30408240 + (char)-9723, 30408240 + (char)-20555, (int)var5x), 0, a(30107, 7803376419166875695L ^ var5x)));
            var12.add(this.N);
            var12.add(Box.createVerticalStrut(a(14756, 8368448332738214927L ^ var5x)));
            this.V = new JButton(a(30408240 + (char)-9714, 30408240 + (char)-13527, (int)var5x));
            this.V.setFont(new Font(a(30408240 + (char)-9723, 30408240 + (char)-20555, (int)var5x), 1, a(2772, 7265983945931132789L ^ var5x)));
            this.V.setEnabled(false);
            this.V.addActionListener(var1xx -> var1.run());
            var12.add(this.V);
            var12.add(Box.createVerticalStrut(a(21514, 7307898476689641897L ^ var5x)));
            this.o = new JTextField();
            this.o.setEditable(false);
            this.o.setVisible(false);
            this.o.setMaximumSize(new Dimension(a(31074, 7348355029709421773L ^ var5x), a(10673, 1815429140470672401L ^ var5x)));
            var12.add(this.o);
            JPanel var15 = new JPanel(new FlowLayout(0, 0, a(7166, 4314370113428332105L ^ var5x)));
            var15.setOpaque(false);
            this.Z = new JButton(a(30408240 + (char)-9724, 30408240 + (char)-20540, (int)var5x));
            this.Z.setVisible(false);
            this.Z.addActionListener(var3 -> {
               long var4xx = var7 ^ 51877548587453L;
               URI var6 = URI.create(this.o.getText());
               CompletableFuture.runAsync(() -> {
                  long var3x = var4xx ^ 74823273415001L;
                  W(var3x, var6);
               });
            });
            var15.add(this.Z);
            this.f = new JButton(a(30408240 + (char)-9736, -30408240 + -((char)-3733), (int)var5x));
            this.f.setVisible(false);
            this.f.addActionListener(var1xx -> {
               try {
                  Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(this.o.getText()), null);
               } catch (RuntimeException var3) {
                  this.o.requestFocusInWindow();
                  this.o.selectAll();
               }
            });
            var15.add(this.f);
            var12.add(var15);
            this.W.setContentPane(var12);
            this.W.setSize(a(23704, 7882423309897128234L ^ var5x), a(13462, 7837731141809254698L ^ var5x));
            this.W.setResizable(false);
            this.W.setLocationRelativeTo(null);
            this.W.setVisible(true);
         }
      );
   }

   void show(String var1, String var2, boolean var3) {
      SwingUtilities.invokeLater(() -> {
         this.H.setText(var1);
         this.N.setText(var2);
         this.V.setEnabled(var3);
      });
   }

   void showLink(URI var1, String var2) {
      int var4 = 0;
      long var3 = 128236827714272L;
      long var5 = (var3 ^ 67955662331204L) >>> 16;
      int var7 = (int)((var3 ^ 67955662331204L) << 48 >>> 48);
      URI var8 = linkUri(var1, var2);
      SwingUtilities.invokeLater(
         () -> {
            long var6 = var5 << 16 | (long)var4 << 48 >>> 48;
            this.o.setText(var8.toASCIIString());
            this.o.setVisible(true);
            this.Z.setVisible(true);
            this.f.setVisible(true);
            this.H
               .setText(
                  a(-1603117170 - -((char)-25543), 1603117170 - 25171, (int)var6)
                     + var2
                     + a(-1603117170 - -((char)-25526), -1603117170 - -((char)-28490), (int)var6)
               );
            this.N.setText(a(-1603117170 - -((char)-25525), 1603117170 - (char)-30697, (int)var6));
            this.V.setEnabled(false);
         }
      );
   }

   boolean cancelled() {
      return this.J.isDone();
   }

   void checkCancelled() {
      if (this.cancelled()) {
         throw new CancellationException("Startup cancelled");
      }
   }

   static void browser(URI var0, String var1) throws Exception {
      long var2 = 52311029047167L;
      long var4 = var2 ^ 8793180353810L;
      W(var4, linkUri(var0, var1));
   }

   static URI linkUri(URI var0, String var1) {
      long var2 = 64328616388373L;
      String var10000 = var0.toString();
      if (var10000.equals("https://purxiy.com")) {
         if (var1.matches("[A-Z2-9]{4}-[A-Z2-9]{4}")) {
            int var11 = (int)var2;
            return var0.resolve("/link/?code=" + var1);
         }
      }

      throw new SecurityException("Untrusted browser link");
   }

   static boolean tryBrowser(Runnable var0, BooleanSupplier var1) {
      try {
         var0.run();
         return true;
      } catch (RuntimeException var5) {
         try {
            return var1.getAsBoolean();
         } catch (RuntimeException var4) {
            return false;
         }
      }
   }

   private static boolean W(long var0, URI var2) {
      long var3 = var0 ^ 122161101597776L;
      long var5 = var0 ^ 16656760181337L;
      boolean var7 = false;
      label45:
      if ("https".equals(var2.getScheme())
         && a(836095530 + 24552, -836095530 + -26224, (int)var0).equals(var2.getHost())
         && a(836095530 + 24555, -836095530 + -32357, (int)var0).equals(var2.getPath())
         && var2.getUserInfo() == null) {
         URI var8 = var2;
         if (true) {
            if (var2.getFragment() != null) {
               break label45;
            }

            var8 = var2;
         }

         if (true) {
            if (var8.getPort() != -1) {
               break label45;
            }

            var8 = var2;
         }

         if (true) {
            if (var8.getRawQuery() == null) {
               break label45;
            }

            var8 = var2;
         }

         if (true) {
            String var9 = var8.getRawQuery();
            if (!var9.matches("code=[A-Z2-9]{4}-[A-Z2-9]{4}")) {
               break label45;
            }

            var8 = var2;
         }

         final URI _l_var8 = var8;
         return tryBrowser(() -> {
            boolean var3x = false;

            try {
               if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
                  Desktop.getDesktop().browse(_l_var8);
               } else {
                  int var6 = -389671110 - -((char)-21745);
                  int var7x = 389671110 - (char)-29941;
                  int var8x = (int)var3;
                  throw new IllegalStateException("Desktop browser unavailable");
               }
            } catch (Exception var5x) {
               int var10002x = -389671110 - -((char)-21736);
               int var10003x = 389671110 - (char)-15477;
               int var10004x = (int)var3;
               throw new IllegalStateException("Desktop browser unavailable");
            }
         }, () -> {
            boolean var3x = false;

            try {
               int var10000x = 93321840 + 16869;
               int var10001x = 93321840 + 29856;
               int var10002x = (int)var5;
               String var4 = System.getenv("SystemRoot");
               if (var4 != null) {
                  String var7x = var4;
                  if (true) {
                     if (var4.isBlank()) {
                        return false;
                     }

                     var7x = var4;
                  }

                  String[] var8x = new String[2];
                  int var10004x = 93321840 + 16870;
                  var8x[0] = "System32";
                  var10004x = 93321840 + 16849;
                  var8x[1] = "rundll32.exe";
                  Path var5x = Path.of(var7x, var8x);
                  if (!Files.isRegularFile(var5x)) {
                     return false;
                  } else {
                     String[] var9x = new String[]{var5x.toString(), null, null};
                     var9x[1] = "url.dll,FileProtocolHandler";
                     var9x[2] = var2.toASCIIString();
                     new ProcessBuilder(var9x).start();
                     return true;
                  }
               } else {
                  return false;
               }
            } catch (Exception var6) {
               return false;
            }
         });
      }

      int var13 = 836095530 + (char)-24498;
      throw new SecurityException("Untrusted browser target");
   }

   @Override
   public void close() {
      if (this.W != null) {
         SwingUtilities.invokeLater(() -> this.W.dispose());
      }
   }
   static {
      String[] var13 = new String[29];
      int var11 = 0;
      String var10 = "L\u0090\\k¾÷¾}\u0099nÂ\u0080Y?o0h?¦3\u0095\u0016/\u0086åR\u00adU95;Ä¾PÆbÎ2=üi\u0082\u0081\u0098\u0006H\u0018!ß\u0095'\b)\u008fð\u0004nrrÄ\r`\u0003¯\u0090>L\u0080tÙ¡\u008e\u0082\u001b\n±\u0084±`ýRö\u0098Øú\u0010=Cf\u0099\u0085/\fG½\"\u001f`ôFX\u009eJr+\u0085èbÒ*\u0016\u0091\b*né\u00813ê¦\u0083»É'\u0095±\u009bð¹©\u00047\u0081§(\u0015®ß\u00105\u001aã¹]YÃ\u0086~¥÷©Wó¨N(\rl\bçÎ\u0082¢\u000f\u008e\u0083UKÈ3ÂÆB\u0012^ê\u0015\u001cx\u000eïu¶l.wtßá(¹C\u0012\u0083Vª\u009d\u0018£^Ê\rßZi\u0001\u00058\r\u009dx¤\u0012ÝÃó;\töTxCuÇ_A\u0095\u008c\u001cøó\b¢\u008a\u0081¤@f·F\u0006`Õ\u008fN>\u0093\u0016MYl~±ù}û®\u0006Í}\u0019w\u0099+\u0096V6vJ€\u001bí\u000f\u0089\u0010Æ;q\"°\u0099\u0004æ!\u0003¬\u000bWxÎ\u008aÖgyBÿ÷ä\f^ú\u0012³\u0013¢\u0093`\u008b\u0096±à B\u0011\u009d[\u0086ñ¹½t}\u0095\u0097:6¼ÀQÁ\u0095¨*\u009c\u009d!j3M9Æ\u009c\u001c\u0014\u0017\u0007ÍvÙêW3Ø\u0081R\nK\u0098\u0083éÁ\fWRo\fÈj1¡\u001a51øÍR\u0004ñ\u0081þùëvß¼Ié#NÊ\u0085ipy`\u0084~<éûê_\u009f!{çµ\u0007\u0081\u0093wU$AEQ\u0081î\u0018 Ú\u0004Ù\u0091$¾\u001bË\u0001 è\u0005u¶Ð2 \u0090\u0001¹íìÉ\fÖ/ò9ïûç1ÉÆ\u008d\u0093\u001b 00÷ñÇ\u0097½lj\u009f\u0098RÌÂò\u009aGwmá\u009b\u009fÝ#\u0004\u007f\t ÕÄ\u0012X(em\u0001\u0011\u009d>`\u001c«\u009aÜO\u0004'²TÀÊZ_E\bs7¯\u0097\u00135»³\rn*\u0003ò4Ö\u008c!°ä.å]\u001b^m÷ìåJ\u001bcF'y[Îó\u000b´\u0007\\\u0093¸\u009bpÞ¬G\u0086+";
      int var12 = "L\u0090\\k¾÷¾}\u0099nÂ\u0080Y?o0h?¦3\u0095\u0016/\u0086åR\u00adU95;Ä¾PÆbÎ2=üi\u0082\u0081\u0098\u0006H\u0018!ß\u0095'\b)\u008fð\u0004nrrÄ\r`\u0003¯\u0090>L\u0080tÙ¡\u008e\u0082\u001b\n±\u0084±`ýRö\u0098Øú\u0010=Cf\u0099\u0085/\fG½\"\u001f`ôFX\u009eJr+\u0085èbÒ*\u0016\u0091\b*né\u00813ê¦\u0083»É'\u0095±\u009bð¹©\u00047\u0081§(\u0015®ß\u00105\u001aã¹]YÃ\u0086~¥÷©Wó¨N(\rl\bçÎ\u0082¢\u000f\u008e\u0083UKÈ3ÂÆB\u0012^ê\u0015\u001cx\u000eïu¶l.wtßá(¹C\u0012\u0083Vª\u009d\u0018£^Ê\rßZi\u0001\u00058\r\u009dx¤\u0012ÝÃó;\töTxCuÇ_A\u0095\u008c\u001cøó\b¢\u008a\u0081¤@f·F\u0006`Õ\u008fN>\u0093\u0016MYl~±ù}û®\u0006Í}\u0019w\u0099+\u0096V6vJ€\u001bí\u000f\u0089\u0010Æ;q\"°\u0099\u0004æ!\u0003¬\u000bWxÎ\u008aÖgyBÿ÷ä\f^ú\u0012³\u0013¢\u0093`\u008b\u0096±à B\u0011\u009d[\u0086ñ¹½t}\u0095\u0097:6¼ÀQÁ\u0095¨*\u009c\u009d!j3M9Æ\u009c\u001c\u0014\u0017\u0007ÍvÙêW3Ø\u0081R\nK\u0098\u0083éÁ\fWRo\fÈj1¡\u001a51øÍR\u0004ñ\u0081þùëvß¼Ié#NÊ\u0085ipy`\u0084~<éûê_\u009f!{çµ\u0007\u0081\u0093wU$AEQ\u0081î\u0018 Ú\u0004Ù\u0091$¾\u001bË\u0001 è\u0005u¶Ð2 \u0090\u0001¹íìÉ\fÖ/ò9ïûç1ÉÆ\u008d\u0093\u001b 00÷ñÇ\u0097½lj\u009f\u0098RÌÂò\u009aGwmá\u009b\u009fÝ#\u0004\u007f\t ÕÄ\u0012X(em\u0001\u0011\u009d>`\u001c«\u009aÜO\u0004'²TÀÊZ_E\bs7¯\u0097\u00135»³\rn*\u0003ò4Ö\u008c!°ä.å]\u001b^m÷ìåJ\u001bcF'y[Îó\u000b´\u0007\\\u0093¸\u009bpÞ¬G\u0086+"
         .length();
      char var9 = 21;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 37;
                     case 1 -> 11;
                     case 2 -> 47;
                     case 3 -> 50;
                     case 4 -> 123;
                     case 5 -> 22;
                     default -> 76;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[29];
                     long var0 = 67504718440795L;
                     long[] var6 = new long[28];
                     int var3 = 0;
                     String var4 = "\u0000\u0099åb+-?\u0093<\u008beUÿ\u001a7ÊÞW~ÐUB°,\u009a=Ô\u0084Mm½ß\u0010üd9±,Êbfáýà\\bÅ\u009btÿìûâ /¶\u0099çfA\twB:Æß;zÖd\u0082^Y`vÏ6ºû\u0088\rÅ®ô©*ó\u0089½)fE\u001fA.¡eÓ\u0089\u008eù÷oºÖð³\u0086\u008dõ\u0085=_à÷û¬\u0099k^Hä?ùÉ\u001cqßw;z\u008a¯ª<~%Ù\u0095Q2\u0099º\u0005xÂÜ\ffþI\f\u009c:\u0083\u0097²L\u001d\u000b\u0001\u0005½ïe¼YÜôê¯E\u008c\u0094\u0012'\\Û ßö[v-\fè.Û\u009a¸M¢69Ï\u0007<\u0006úd\u009cQJÅ\u009cIÙ\u0010";
                     int var5 = "\u0000\u0099åb+-?\u0093<\u008beUÿ\u001a7ÊÞW~ÐUB°,\u009a=Ô\u0084Mm½ß\u0010üd9±,Êbfáýà\\bÅ\u009btÿìûâ /¶\u0099çfA\twB:Æß;zÖd\u0082^Y`vÏ6ºû\u0088\rÅ®ô©*ó\u0089½)fE\u001fA.¡eÓ\u0089\u008eù÷oºÖð³\u0086\u008dõ\u0085=_à÷û¬\u0099k^Hä?ùÉ\u001cqßw;z\u008a¯ª<~%Ù\u0095Q2\u0099º\u0005xÂÜ\ffþI\f\u009c:\u0083\u0097²L\u001d\u000b\u0001\u0005½ïe¼YÜôê¯E\u008c\u0094\u0012'\\Û ßö[v-\fè.Û\u009a¸M¢69Ï\u0007<\u0006úd\u009cQJÅ\u009cIÙ\u0010"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[28];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "Q\u0000]áÁX$¦\u008fëü¨L\u0010xU";
                                 var5 = "Q\u0000]áÁX$¦\u008fëü¨L\u0010xU".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "t\u0007O\u0091\u000fõYöÞ£\u00123\u009büª\u0088A\u0000\u009d8\u0087XÍ\u000e\u0094L%\u0086\u0095";
                  var12 = "t\u0007O\u0091\u000fõYöÞ£\u00123\u009büª\u0088A\u0000\u009d8\u0087XÍ\u000e\u0094L%\u0086\u0095".length();
                  var9 = '\n';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -15238) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 149;
            case 1 -> 118;
            case 2 -> 60;
            case 3 -> 201;
            case 4 -> 55;
            case 5 -> 197;
            case 6 -> 0;
            case 7 -> 165;
            case 8 -> 56;
            case 9 -> 90;
            case 10 -> 182;
            case 11 -> 57;
            case 12 -> 243;
            case 13 -> 160;
            case 14 -> 88;
            case 15 -> 187;
            case 16 -> 58;
            case 17 -> 159;
            case 18 -> 166;
            case 19 -> 89;
            case 20 -> 191;
            case 21 -> 215;
            case 22 -> 175;
            case 23 -> 186;
            case 24 -> 168;
            case 25 -> 209;
            case 26 -> 38;
            case 27 -> 59;
            case 28 -> 204;
            case 29 -> 155;
            case 30 -> 52;
            case 31 -> 104;
            case 32 -> 229;
            case 33 -> 43;
            case 34 -> 180;
            case 35 -> 67;
            case 36 -> 129;
            case 37 -> 11;
            case 38 -> 71;
            case 39 -> 252;
            case 40 -> 77;
            case 41 -> 206;
            case 42 -> 6;
            case 43 -> 189;
            case 44 -> 233;
            case 45 -> 151;
            case 46 -> 214;
            case 47 -> 105;
            case 48 -> 124;
            case 49 -> 1;
            case 50 -> 84;
            case 51 -> 162;
            case 52 -> 147;
            case 53 -> 181;
            case 54 -> 133;
            case 55 -> 137;
            case 56 -> 185;
            case 57 -> 33;
            case 58 -> 207;
            case 59 -> 36;
            case 60 -> 40;
            case 61 -> 62;
            case 62 -> 244;
            case 63 -> 13;
            case 64 -> 169;
            case 65 -> 81;
            case 66 -> 14;
            case 67 -> 238;
            case 68 -> 20;
            case 69 -> 15;
            case 70 -> 241;
            case 71 -> 171;
            case 72 -> 196;
            case 73 -> 148;
            case 74 -> 21;
            case 75 -> 179;
            case 76 -> 200;
            case 77 -> 47;
            case 78 -> 230;
            case 79 -> 199;
            case 80 -> 188;
            case 81 -> 34;
            case 82 -> 111;
            case 83 -> 113;
            case 84 -> 146;
            case 85 -> 48;
            case 86 -> 73;
            case 87 -> 225;
            case 88 -> 184;
            case 89 -> 83;
            case 90 -> 107;
            case 91 -> 216;
            case 92 -> 251;
            case 93 -> 120;
            case 94 -> 75;
            case 95 -> 82;
            case 96 -> 140;
            case 97 -> 70;
            case 98 -> 158;
            case 99 -> 208;
            case 100 -> 144;
            case 101 -> 9;
            case 102 -> 240;
            case 103 -> 5;
            case 104 -> 236;
            case 105 -> 227;
            case 106 -> 78;
            case 107 -> 231;
            case 108 -> 50;
            case 109 -> 218;
            case 110 -> 24;
            case 111 -> 136;
            case 112 -> 42;
            case 113 -> 156;
            case 114 -> 121;
            case 115 -> 145;
            case 116 -> 128;
            case 117 -> 79;
            case 118 -> 210;
            case 119 -> 92;
            case 120 -> 235;
            case 121 -> 8;
            case 122 -> 221;
            case 123 -> 239;
            case 124 -> 143;
            case 125 -> 100;
            case 126 -> 16;
            case 127 -> 141;
            case 128 -> 29;
            case 129 -> 228;
            case 130 -> 135;
            case 131 -> 177;
            case 132 -> 74;
            case 133 -> 91;
            case 134 -> 172;
            case 135 -> 205;
            case 136 -> 108;
            case 137 -> 132;
            case 138 -> 224;
            case 139 -> 154;
            case 140 -> 103;
            case 141 -> 176;
            case 142 -> 193;
            case 143 -> 167;
            case 144 -> 213;
            case 145 -> 242;
            case 146 -> 28;
            case 147 -> 72;
            case 148 -> 39;
            case 149 -> 198;
            case 150 -> 130;
            case 151 -> 68;
            case 152 -> 46;
            case 153 -> 212;
            case 154 -> 202;
            case 155 -> 237;
            case 156 -> 22;
            case 157 -> 134;
            case 158 -> 183;
            case 159 -> 174;
            case 160 -> 125;
            case 161 -> 63;
            case 162 -> 131;
            case 163 -> 102;
            case 164 -> 163;
            case 165 -> 110;
            case 166 -> 106;
            case 167 -> 25;
            case 168 -> 10;
            case 169 -> 164;
            case 170 -> 41;
            case 171 -> 2;
            case 172 -> 4;
            case 173 -> 112;
            case 174 -> 142;
            case 175 -> 122;
            case 176 -> 35;
            case 177 -> 190;
            case 178 -> 255;
            case 179 -> 31;
            case 180 -> 114;
            case 181 -> 123;
            case 182 -> 18;
            case 183 -> 234;
            case 184 -> 150;
            case 185 -> 3;
            case 186 -> 217;
            case 187 -> 54;
            case 188 -> 138;
            case 189 -> 12;
            case 190 -> 254;
            case 191 -> 152;
            case 192 -> 219;
            case 193 -> 37;
            case 194 -> 116;
            case 195 -> 222;
            case 196 -> 220;
            case 197 -> 161;
            case 198 -> 93;
            case 199 -> 7;
            case 200 -> 250;
            case 201 -> 80;
            case 202 -> 127;
            case 203 -> 119;
            case 204 -> 173;
            case 205 -> 109;
            case 206 -> 61;
            case 207 -> 194;
            case 208 -> 101;
            case 209 -> 226;
            case 210 -> 157;
            case 211 -> 223;
            case 212 -> 195;
            case 213 -> 247;
            case 214 -> 178;
            case 215 -> 66;
            case 216 -> 76;
            case 217 -> 153;
            case 218 -> 30;
            case 219 -> 32;
            case 220 -> 117;
            case 221 -> 69;
            case 222 -> 99;
            case 223 -> 64;
            case 224 -> 19;
            case 225 -> 96;
            case 226 -> 97;
            case 227 -> 49;
            case 228 -> 17;
            case 229 -> 253;
            case 230 -> 192;
            case 231 -> 51;
            case 232 -> 203;
            case 233 -> 126;
            case 234 -> 94;
            case 235 -> 246;
            case 236 -> 232;
            case 237 -> 53;
            case 238 -> 26;
            case 239 -> 23;
            case 240 -> 87;
            case 241 -> 139;
            case 242 -> 45;
            case 243 -> 248;
            case 244 -> 245;
            case 245 -> 95;
            case 246 -> 65;
            case 247 -> 170;
            case 248 -> 249;
            case 249 -> 86;
            case 250 -> 211;
            case 251 -> 98;
            case 252 -> 115;
            case 253 -> 44;
            case 254 -> 85;
            default -> 27;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6653;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
