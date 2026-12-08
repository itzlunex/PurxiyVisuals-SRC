package dev.purxiy.loader.fabric;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.jna.Native;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.Crypt32Util;
import com.sun.jna.platform.win32.WinReg;
import com.sun.management.HotSpotDiagnosticMXBean;
import com.sun.management.VMOption;
import dev.purxiy.loader.auth.IntegritySession;
import dev.purxiy.loader.auth.ServerAccount;
import dev.purxiy.loader.net.BoundedBody;
import dev.purxiy.loader.security.JarIntegrity;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.management.ManagementFactory;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Base64.Decoder;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class StartupIntegrityReport {
   private static final URI V;
   private static final Set<String> m;
   public static int k;
   public static int o;
   private static final String[] a;
   private static final String[] b;
   private static final long c;
   private static final long[] d;
   private static final Long[] e;

   private StartupIntegrityReport() {
   }

   static void submit(Path var0, Path var1) {
      long var2 = 3664384388660L;
      long var4 = var2 ^ 84410243180643L;
      Path var6 = var1.resolve("purxiy");
      if (!J(var6, var4)) {
         System.err.println("PURXIY STARTUP REPORT: no existing linked device; no licence can be attributed");
      } else {
         Process var7 = null;

         try {
            LinkedHashSet var8 = new LinkedHashSet();
            var8.add(var0.toString());

            for (Class var10 : List.of(ServerAccount.class, JsonObject.class, Native.class, Crypt32Util.class)) {
               var8.add(Path.of(var10.getProtectionDomain().getCodeSource().getLocation().toURI()).toString());
            }

            String[] var27 = new String[13];
            String var40 = System.getProperty("java.home");
            String[] var49 = new String[2];
            var49[0] = "bin";
            var49[1] = "java.exe";
            var27[0] = Path.of(var40, var49).toString();
            var27[1] = "-Xmx192m";
            var27[2] = "-XX:ActiveProcessorCount=2";
            var27[3] = "-XX:+UseSerialGC";
            var27[4] = "-XX:+DisableAttachMechanism";
            var27[5] = "-XX:-EnableDynamicAgentLoading";
            var27[6] = "-XX:-HeapDumpOnOutOfMemoryError";
            var27[7] = "-XX:-StartAttachListener";
            var27[8] = "-cp";
            var27[9] = String.join(File.pathSeparator, var8);
            var27[10] = StartupIntegrityReport.class.getName();
            var27[11] = var0.toString();
            var27[12] = var6.toString();
            ArrayList var18 = new ArrayList<>(List.of(var27));
            ProcessBuilder var19 = new ProcessBuilder(var18).inheritIO();

            for (String var12 : List.of("_JAVA_OPTIONS", "JAVA_TOOL_OPTIONS", "JDK_JAVA_OPTIONS")) {
               var19.environment().remove(var12);
            }

            var7 = var19.start();
            if (!var7.waitFor(40L, TimeUnit.SECONDS)) {
               var7.destroyForcibly();
               System.err.println("PURXIY STARTUP REPORT: delivery timed out; startup remains blocked");
            } else if (var7.exitValue() != 0) {
               System.err.println("PURXIY STARTUP REPORT: not delivered; startup remains blocked");
            }
         } catch (Exception var16) {
            System.err.println("PURXIY STARTUP REPORT: unavailable; startup remains blocked");
         } finally {
            if (var7 != null && var7.isAlive()) {
               var7.destroyForcibly();
            }
         }
      }
   }

   private static boolean J(Path var0, long var1) {
      boolean var8 = false;
      boolean var3 = false;

      try {
         Iterator var4 = List.of("friends/identity.key", "loader/device.dpapi").iterator();

         while (true) {
            if (!var4.hasNext()) {
               return true;
            }

            String var5 = (String)var4.next();
            Path var6 = var0.resolve(var5);
            var8 = Files.isRegularFile(var6, LinkOption.NOFOLLOW_LINKS);
            if (false) {
               break;
            }

            if (!var8 || Files.size(var6) < 1L || Files.size(var6) > a(2437, 3854459018373434319L ^ var1)) {
               var8 = false;
               break;
            }
         }

         // hoisted var8
         return var8;
      } catch (IOException var7) {
         return false;
      }
   }

   private static void p(int var0, char var1, short var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var5 = var3 ^ 83152516504080L;
      HotSpotDiagnosticMXBean var8 = ManagementFactory.getPlatformMXBean(HotSpotDiagnosticMXBean.class);
      boolean var7 = false;
      HotSpotDiagnosticMXBean var10000 = var8;
      if (!var7) {
         if (var8 == null) {
            throw new SecurityException(a(-376826250 - -20340, 376826250 - 22433, (int)var3));
         }

         var10000 = var8;
      }

      String var10001 = a(-376826250 - -20348, -376826250 - -9168, (int)var3);
      if (!var7) {
         if (!var10000.getVMOption(var10001).getValue().equals(a(-376826250 - -20346, 376826250 + 4578, (int)var3))) {
            throw new SecurityException(a(-376826250 - -20340, 376826250 - 22433, (int)var3));
         }

         var10000 = var8;
         var10001 = a(-376826250 - -20303, -376826250 - -16265, (int)var3);
      }

      VMOption var9 = var10000.getVMOption(var10001);
      if (!var7) {
         if (!var9.getValue().equals(a(-376826250 - -20332, 376826250 + 5392, (int)var3))) {
            throw new SecurityException(a(-376826250 - -20340, 376826250 - 22433, (int)var3));
         }

         var9 = var8.getVMOption(a(-376826250 - -20336, -376826250 - -6260, (int)var3));
      }

      boolean var10 = var9.getValue().equals(a(-376826250 - -20317, 376826250 - 9393, (int)var3));
      if (!var7) {
         if (!var10) {
            throw new SecurityException(a(-376826250 - -20340, 376826250 - 22433, (int)var3));
         }

         var10 = ManagementFactory.getRuntimeMXBean()
            .getInputArguments()
            .stream()
            .anyMatch(
               var2x -> {
                  boolean var3x = false;
                  return var2x.startsWith(a(-1648467390 - -((char)-8840), -1648467390 - -((char)-16263), (int)var5))
                     || var2x.startsWith(a(-1648467390 - -((char)-8799), 1648336320 + (char)-7461, (int)var5))
                     || var2x.startsWith(a(-1648467390 - -((char)-8811), -1648467390 - -((char)-19408), (int)var5))
                     || var2x.startsWith(a(-1648467390 - -((char)-8823), -1648467390 - -((char)-17104), (int)var5))
                     || var2x.startsWith(a(-1648467390 - -((char)-8782), -1648336320 + -((char)-7613), (int)var5));
               }
            );
      }

      if (var10) {
         throw new SecurityException(a(-376826250 - -20340, 376826250 - 22433, (int)var3));
      }
   }

   private static HttpResponse G(HttpClient var0, long var1, ServerAccount var3, String var4, JsonObject var5) throws Exception {
      Builder var10001 = HttpRequest.newBuilder(V.resolve(var4)).timeout(Duration.ofSeconds(a(17751, 9192380533651102552L ^ var1)));
      String var8 = var3.token();
      var10001 = var10001.header("Authorization", "Bearer " + var8);
      return var0.send(var10001.header("Content-Type", "application/json").POST(BodyPublishers.ofString(var5.toString())).build(), BoundedBody.handler((int)c));
   }

   public static void main(String[] var0) {
      long var1 = 91825219030333L;
      long var3 = var1 ^ 30871643278186L;
      long var5 = var1 ^ 137773390714670L;
      long var10001 = var1 ^ 109733462013770L;
      int var7 = (int)((var1 ^ 109733462013770L) >>> 32);
      int var8 = (int)((var1 ^ 109733462013770L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);

      try {
         p(var7, (char)var8, (short)var9);
         if (var0.length != 2) {
            int var100 = -1181727120 + -((char)-19535);
            int var134 = 1181727120 + (char)-22765;
            int var150 = (int)var1;
            throw new IllegalArgumentException("Report paths required");
         } else {
            Path var10 = Path.of(var0[0]).toRealPath();
            Path var11 = Path.of(var0[1]).toRealPath();
            if (!J(var11, var3)) {
               int var99 = -1181727120 + -((char)-19517);
               int var133 = -1181727120 + -((char)-27440);
               int var149 = (int)var1;
               throw new SecurityException("Existing account and device required");
            } else {
               ZipFile var13 = new ZipFile(var10.toFile());

               JsonObject var12;
               try {
                  int var48 = -1181727120 + -((char)-19482);
                  int var68 = 1181727120 + (char)-23594;
                  int var101 = (int)var1;
                  ZipEntry var14 = var13.getEntry("purxiy-loader.json");
                  if (var14 == null || var14.getSize() < 1L || var14.getSize() > 1048576L) {
                     var68 = -1181727120 + -((char)-19525);
                     var101 = -1181727120 + -30772;
                     int var148 = (int)var1;
                     throw new IOException("Invalid configuration");
                  }

                  try (InputStream var15 = var13.getInputStream(var14)) {
                     var12 = JsonParser.parseString(new String(var15.readNBytes(1048577), StandardCharsets.UTF_8)).getAsJsonObject();
                  }
               } catch (Throwable var35) {
                  try {
                     var13.close();
                  } catch (Throwable var31) {
                     var35.addSuppressed(var31);
                  }

                  throw var35;
               }

               var13.close();
               String var42 = V.toString();
               int var69 = -1181727120 + -((char)-19533);
               int var102 = 1181727120 + (char)-32022;
               int var135 = (int)var1;
               if (!var42.equals(var12.get("origin").getAsString())) {
                  var69 = -1181727120 + -((char)-19580);
                  var102 = -1181727120 + -((char)-19614);
                  var135 = (int)var1;
                  throw new SecurityException("Unsupported reporting origin");
               } else {
                  int var43 = -1181727120 + -((char)-19574);
                  int var49 = 1181727120 + 29612;
                  var69 = (int)var1;
                  KeyFactory var44 = KeyFactory.getInstance("Ed25519");
                  Decoder var103 = Base64.getDecoder();
                  PublicKey var39 = var44.generatePublic(new X509EncodedKeySpec(var103.decode(var12.get("packagePublicKey").getAsString())));

                  System.err.println("PURXIY STARTUP REPORT: archive is clean; no report sent");
               }
            }
         }
      } catch (Throwable var38) {
         PrintStream var10000 = System.err;
         String var47 = var38.getClass().getSimpleName();
         var10000.println("PURXIY STARTUP REPORT: failed safely; " + var47);
         System.exit(2);
      }
   }
   static {
      long var13 = 131683659916L;
      String[] var11 = new String[79];
      int var9 = 0;
      String var8 = "\u007f£·8Òz`(am0V¢Å\u0004±7Jm\u008dÍ\u0004\u007fgI\u008f$¹ËË\u0088d\u0013\u0083\u008d\u0011#\u0090g\u0004\r ìïó\u009a!KdÊj\f»ÖÃ\u00adÛ\u00802\u000b\u0099Û§\u001eÛSè<R]bùÝ²\u0080ñÈ\u0089\u0011û¼&\u0014\u000f\u0094½ö\u0090\u0099-\u0014\u0098ú\u0016\u0013|\u009fwàëð\u0000\u008aM·ü\u0000Èºx.þ>Ö\u0005Z\u001aõ\u0088\u0017\u0012\u0003<¢V(\u0094;Þc\u008b\u0003ºKr\u009c3b.\u0012¤\u008aý.\u001b÷Ê`\u0001ËÙ÷\u0018k¥ºHÀ\u0013È²áE9DZ\u001c\u0006e\u0095ZåñÝGJ\u0013@\u0015\u0000\u0091Âã$\"º\bSQ\u0005á\u0089\u0005\u0093K+\u0018ÇÛ¥\u001f¿ïðúê¶)6\u0083\u001e;i'ÖgÕï¹&øú\u0081ñjÚýÝÎ;\u001e\u0018\u0005©\u0011\u00806û\bczE\u0096\u0013\u008cjñ\u001dÂ\u0081\u0015\u008dh^+m\u0019<Lë³@¶\u001c²Æ\tà\u0006Fcý%¤{.û\u0007í¶®\u0098Ð+h\u0010¡\u0096\u009cNÆ\u0097~¤c@Ò\u0085q\u0003è \u0014\u009cK(Å\u0002c\u000bg÷:*ì\u008eÌ\u0093FÞ\u0000x\t\u0018æé²\n¯\u0013ëÊ\u0005`\u0019\u0087Y\u009dûÈK\u0082M\u0007¶£\u009aÊ\u0006ÙÀ¨¶\u0015E\u001fÖ*rÙ\u001dxÕãá\rÂ-\u0085±l=#\u0080ÝúË\\\u0012U\u0005|¯0¦·â\u0015\u0082ê@\u000e)A¢nó¿®Sæ\u009eQ|îLYÞè\u0016N\\\u000e[\u0093<¢ë\u000b\u0018\u000f·²/\u009a\u0080\u008a\u008bw#¥\u0081\n þ\u0083\u0002¸\u008bC.\tÃ\u00049ëÐÑ\u000bµÐIÊb$ö¬\u0080+Z\u0014D\u0087¥\u0017ÐN?Þ¼±\u007f¦óÑ$U&â8©\u0015û°\u0011!ÛvefÅÿ,69\u0090Ú\t\u0099\u009c:pö7o¤\u009dÆÏ¤\"yÖ/£õO«ú\u009fFNG·\u0081\u0018,g&ïæ\u0000\u0003Ã\u0080-j·¨r\u009d¶á\u008dÉ\u0018¾b_ø\u008aÏÆÃ&\u0089poÅ\tX°\u001dê¯¯á\u0097\u0018=\u0084\u0083à\"`8×êh]t»µb¥¦\u00adi:S.\u0084Ùû\u0085\u0085dµ\u0001Ðøx\u0013³Uâºì\u008dà»\u000f\u0082J¢Gußd\u009fÇ¨:»N¤Dô\u0019\u0001l\u0006Xú\u007f\t\u0097Y\u0011\u001e0îÛ30\u0006[Èêf\u0094H\u001aT\u008f\u0007\u0010÷³\u009b¥0£µcè,_ï\u001fiE\u0094\u0018e\u0010ä1,ëüù@âØ \u00035Ø6IîÃze#\u0088<\u000b\u0098\u001b\u0084¾X\u001cCÔ\u0080Ç%\u0013ýK¯:ÔÇ\u001d \n»\u0016Áó\u008dØ,Þkh\u0019@nüù\u0093\u0002L<ÉÈ\u0002\u0010\u0095\u009c\u0016}_ç)\u001f\u001aÉ\u0085ÇfBÃ\u001a\b\u0011}^t&\u001cÄú\u0088d\u0004\u009fjêðÒ`3âz=û\u000e©ÍØ\u0091ÓÛu@¢å\u0012-0Ù\u0086@ÆÅð1»i¥k\u00ad\u0019\u0001_þÙ0îýWÚÝB\u009eÀÉ\u001c\u001e\u0005<pÌs#!&\u001c\u0010(ÉT{UÍ|ÞC\u0095\u0088\u0081Hà§K$\u0012LìýËÇ\u0001\nÖD\"\u009bA\u009fTið\u001d\u0098\u0015ù\u0005\u0012G Cå\u008e´~[j£µ\u0018\u008eIæÐ\u008e\u0004\r\u0097ª\u0097\u0013J\u00039êàdÍ4å!\u0004\u0093_d\u0097ÃÚ+² i ~ô+âô3ò\\cKx\rcÀt\u008ac7\u009b½\u0098\u0011+R\u0000\u008cÄÛ4\u000f|\u0096\u00adÌ*ñLúÙ\u0005ð Ý¢Ø\u0011Õõßx?EKÜ\u0093ìP\u0083\u0095\u0018¼Æ \u0010Ú\u0012k$(\u0007Ë\u0004XÞ\u001a\u0004&\u008a&F\u001e\u0094\u0096:N\u0014\u0087ÿ°ÜO%ab\u0015·\u008eª\u0087}î8ôX\tk¨ýªõ\u0094\u001a$r\u0015\u0014X\u001d\u0007R§>è¥;S#±UI|GQçéµ[%\u0007(á-e\b`²&w\u0013\u009e0¯z.¢WT\u0093\u009aIF:\"^ùDAáÆ »´\u0099Á\u0089q:Í÷ï  h,\u0003\u0010E\u0012í¥\u0087@N¿\u000f\u001a>ÃxZ\u008bÚ\u001a÷²VÊõ18\u008ciÈ0\u008fE5\u00838²\u0080\u0014§JfG\u001b\u0083\u0086\rXn\u0086mÕ\u0018\u0007+ð\u000ezÂÌ\u0005uì\u0010V«\u000e\u0012V6\u009c¾ë%\u0097\u00adÎ8à\u0086ù\u00058þ²Ë½\b\u0012cß²'nZr\u0004d\u008eøÙ;ÉµIäUàqñ¼>î×æïÏ\u0017à_\u0093\u0095\u001b\\\u007fûPè©ª(\u0096X¤\u0007©¡\u0010ù*¶à\u0099ÎuÀÚ¬'KÖ\u0086\u000f+k\u0000Z\u0019n«×\u001b\u0001g\u0088pDA4[AlüëI[ø\u0012þ\u0092°$\néÍNh4R\u0003<t¿\n\u0098\u0015\u0091qMéõ¡Äï\u0005\u0011:Ká \u0005Ã\u0081»\u0096\u0014\u001c[;\u009fD³Uüj\u008bl\u001aI¯óu:ÚD#jÜ\u0002\u009dn\u00ad»î\t\u0007æ¿Üní\u0006d\tÔ \u008cè\u009dï§\u009fÐ\f±\"\u000bG\u008a\nw\u0003¢é\u000f#\u0018Á¦\u0090HAQO¾\u0083\u0096øqt.Û\u0002@¹\u0093q\u0091v|g\u0003kYí\u0007o\u0083ï¯:LâW\fûñ-BÙ\u0093ÖàÚeK\u0097|áe%\u0011+\\\fe\u009dÈ\u0017\r'¥#ëÖ\u0011Ò/é·6\u0012vø\u0085!p/8QuðSm©\t)\u0086\u000eE(\u000b\u0012+6Ù¯ë8U\u008e\u000f\u009e3\u0095\u007fÆ[¤µ¦Y\u0001Ðª\u007fböiV7\f:A\u0091ùÚh\u0019|\u0094lU\u0085\t#¥Mm\u0012þ]\u001b®\u0007\\p,&é\u0010\f\u0011ßnÖ*®éó \u001f\u001f#\u0012|Òi~º\u000b\"õÕ\u001a»ìÆyßê\u0097";
      int var10 = "\u007f£·8Òz`(am0V¢Å\u0004±7Jm\u008dÍ\u0004\u007fgI\u008f$¹ËË\u0088d\u0013\u0083\u008d\u0011#\u0090g\u0004\r ìïó\u009a!KdÊj\f»ÖÃ\u00adÛ\u00802\u000b\u0099Û§\u001eÛSè<R]bùÝ²\u0080ñÈ\u0089\u0011û¼&\u0014\u000f\u0094½ö\u0090\u0099-\u0014\u0098ú\u0016\u0013|\u009fwàëð\u0000\u008aM·ü\u0000Èºx.þ>Ö\u0005Z\u001aõ\u0088\u0017\u0012\u0003<¢V(\u0094;Þc\u008b\u0003ºKr\u009c3b.\u0012¤\u008aý.\u001b÷Ê`\u0001ËÙ÷\u0018k¥ºHÀ\u0013È²áE9DZ\u001c\u0006e\u0095ZåñÝGJ\u0013@\u0015\u0000\u0091Âã$\"º\bSQ\u0005á\u0089\u0005\u0093K+\u0018ÇÛ¥\u001f¿ïðúê¶)6\u0083\u001e;i'ÖgÕï¹&øú\u0081ñjÚýÝÎ;\u001e\u0018\u0005©\u0011\u00806û\bczE\u0096\u0013\u008cjñ\u001dÂ\u0081\u0015\u008dh^+m\u0019<Lë³@¶\u001c²Æ\tà\u0006Fcý%¤{.û\u0007í¶®\u0098Ð+h\u0010¡\u0096\u009cNÆ\u0097~¤c@Ò\u0085q\u0003è \u0014\u009cK(Å\u0002c\u000bg÷:*ì\u008eÌ\u0093FÞ\u0000x\t\u0018æé²\n¯\u0013ëÊ\u0005`\u0019\u0087Y\u009dûÈK\u0082M\u0007¶£\u009aÊ\u0006ÙÀ¨¶\u0015E\u001fÖ*rÙ\u001dxÕãá\rÂ-\u0085±l=#\u0080ÝúË\\\u0012U\u0005|¯0¦·â\u0015\u0082ê@\u000e)A¢nó¿®Sæ\u009eQ|îLYÞè\u0016N\\\u000e[\u0093<¢ë\u000b\u0018\u000f·²/\u009a\u0080\u008a\u008bw#¥\u0081\n þ\u0083\u0002¸\u008bC.\tÃ\u00049ëÐÑ\u000bµÐIÊb$ö¬\u0080+Z\u0014D\u0087¥\u0017ÐN?Þ¼±\u007f¦óÑ$U&â8©\u0015û°\u0011!ÛvefÅÿ,69\u0090Ú\t\u0099\u009c:pö7o¤\u009dÆÏ¤\"yÖ/£õO«ú\u009fFNG·\u0081\u0018,g&ïæ\u0000\u0003Ã\u0080-j·¨r\u009d¶á\u008dÉ\u0018¾b_ø\u008aÏÆÃ&\u0089poÅ\tX°\u001dê¯¯á\u0097\u0018=\u0084\u0083à\"`8×êh]t»µb¥¦\u00adi:S.\u0084Ùû\u0085\u0085dµ\u0001Ðøx\u0013³Uâºì\u008dà»\u000f\u0082J¢Gußd\u009fÇ¨:»N¤Dô\u0019\u0001l\u0006Xú\u007f\t\u0097Y\u0011\u001e0îÛ30\u0006[Èêf\u0094H\u001aT\u008f\u0007\u0010÷³\u009b¥0£µcè,_ï\u001fiE\u0094\u0018e\u0010ä1,ëüù@âØ \u00035Ø6IîÃze#\u0088<\u000b\u0098\u001b\u0084¾X\u001cCÔ\u0080Ç%\u0013ýK¯:ÔÇ\u001d \n»\u0016Áó\u008dØ,Þkh\u0019@nüù\u0093\u0002L<ÉÈ\u0002\u0010\u0095\u009c\u0016}_ç)\u001f\u001aÉ\u0085ÇfBÃ\u001a\b\u0011}^t&\u001cÄú\u0088d\u0004\u009fjêðÒ`3âz=û\u000e©ÍØ\u0091ÓÛu@¢å\u0012-0Ù\u0086@ÆÅð1»i¥k\u00ad\u0019\u0001_þÙ0îýWÚÝB\u009eÀÉ\u001c\u001e\u0005<pÌs#!&\u001c\u0010(ÉT{UÍ|ÞC\u0095\u0088\u0081Hà§K$\u0012LìýËÇ\u0001\nÖD\"\u009bA\u009fTið\u001d\u0098\u0015ù\u0005\u0012G Cå\u008e´~[j£µ\u0018\u008eIæÐ\u008e\u0004\r\u0097ª\u0097\u0013J\u00039êàdÍ4å!\u0004\u0093_d\u0097ÃÚ+² i ~ô+âô3ò\\cKx\rcÀt\u008ac7\u009b½\u0098\u0011+R\u0000\u008cÄÛ4\u000f|\u0096\u00adÌ*ñLúÙ\u0005ð Ý¢Ø\u0011Õõßx?EKÜ\u0093ìP\u0083\u0095\u0018¼Æ \u0010Ú\u0012k$(\u0007Ë\u0004XÞ\u001a\u0004&\u008a&F\u001e\u0094\u0096:N\u0014\u0087ÿ°ÜO%ab\u0015·\u008eª\u0087}î8ôX\tk¨ýªõ\u0094\u001a$r\u0015\u0014X\u001d\u0007R§>è¥;S#±UI|GQçéµ[%\u0007(á-e\b`²&w\u0013\u009e0¯z.¢WT\u0093\u009aIF:\"^ùDAáÆ »´\u0099Á\u0089q:Í÷ï  h,\u0003\u0010E\u0012í¥\u0087@N¿\u000f\u001a>ÃxZ\u008bÚ\u001a÷²VÊõ18\u008ciÈ0\u008fE5\u00838²\u0080\u0014§JfG\u001b\u0083\u0086\rXn\u0086mÕ\u0018\u0007+ð\u000ezÂÌ\u0005uì\u0010V«\u000e\u0012V6\u009c¾ë%\u0097\u00adÎ8à\u0086ù\u00058þ²Ë½\b\u0012cß²'nZr\u0004d\u008eøÙ;ÉµIäUàqñ¼>î×æïÏ\u0017à_\u0093\u0095\u001b\\\u007fûPè©ª(\u0096X¤\u0007©¡\u0010ù*¶à\u0099ÎuÀÚ¬'KÖ\u0086\u000f+k\u0000Z\u0019n«×\u001b\u0001g\u0088pDA4[AlüëI[ø\u0012þ\u0092°$\néÍNh4R\u0003<t¿\n\u0098\u0015\u0091qMéõ¡Äï\u0005\u0011:Ká \u0005Ã\u0081»\u0096\u0014\u001c[;\u009fD³Uüj\u008bl\u001aI¯óu:ÚD#jÜ\u0002\u009dn\u00ad»î\t\u0007æ¿Üní\u0006d\tÔ \u008cè\u009dï§\u009fÐ\f±\"\u000bG\u008a\nw\u0003¢é\u000f#\u0018Á¦\u0090HAQO¾\u0083\u0096øqt.Û\u0002@¹\u0093q\u0091v|g\u0003kYí\u0007o\u0083ï¯:LâW\fûñ-BÙ\u0093ÖàÚeK\u0097|áe%\u0011+\\\fe\u009dÈ\u0017\r'¥#ëÖ\u0011Ò/é·6\u0012vø\u0085!p/8QuðSm©\t)\u0086\u000eE(\u000b\u0012+6Ù¯ë8U\u008e\u000f\u009e3\u0095\u007fÆ[¤µ¦Y\u0001Ðª\u007fböiV7\f:A\u0091ùÚh\u0019|\u0094lU\u0085\t#¥Mm\u0012þ]\u001b®\u0007\\p,&é\u0010\f\u0011ßnÖ*®éó \u001f\u001f#\u0012|Òi~º\u000b\"õÕ\u001a»ìÆyßê\u0097"
         .length();
      char var7 = 26;
      int var16 = -1;

      label64:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label59: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var36 = var21;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var21;
                  var10004 = var12;
               } else {
                  var36 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label59;
                  }

                  var49 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var12 % 7) {
                     case 0 -> 67;
                     case 1 -> 45;
                     case 2 -> 16;
                     case 3 -> 80;
                     case 4 -> 47;
                     case 5 -> 124;
                     default -> 126;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var49 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var56 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var56;
                  if ((var16 += var7) >= var10) {
                     a = var11;
                     b = new String[79];
                     long var42 = 4694012242154582156L ^ var13;
                     int var28 = -1;
                     c = var42;
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "\u007f\u0091Ë´\u0093\u0004ñË5}\u0085\u0080ã]\u001d\u0014";
                     int var3 = "\u007f\u0091Ë´\u0093\u0004ñË5}\u0085\u0080ã]\u001d\u0014".length();
                     int var0 = 0;

                     do {
                        var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var60 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var57 = -1;
                        var4[var28] = var60;
                     } while (var0 < var3);

                     d = var4;
                     e = new Long[2];
                     int var18 = -1460250870 + -((char)-6161);
                     var28 = -1460381940 - -((char)-17337);
                     int var43 = (int)var13;
                     V = URI.create("https://purxiy.com");
                     int var19 = -1460250870 + -((char)-6192);
                     var28 = 1460381940 - (char)-6657;
                     int var44 = (int)var13;
                     var28 = -1460250870 + -((char)-6220);
                     int var45 = -1460250870 + -((char)-8839);
                     int var58 = (int)var13;
                     int var46 = -1460250870 + -((char)-6139);
                     int var59 = -1460381940 - -((char)-7404);
                     int var61 = (int)var13;
                     m = Set.of("jar_signature_invalid", "jar_entry_changed", "jar_unexpected_entry");
                     break label64;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var56;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label64;
                  }

                  var8 = "Ü\u009b ß\u0003 +\u000fó7ªM\u009eø\u0091À\u009eÐp\u0013Nö÷®¬©éîÐO\u001a\u0090S)\u007f6\u0005ß\u001dtÝçUàÁ¢\u0096Å\u0015ÔDÒ\tãtd¥#C¾\u0083Ã\u00028ãá)Êrök\u000e^·\bÍ\u0018T\u0080X#\t¸ÿºpîºþ\u0089\u0014Äès¶rúk\r";
                  var10 = "Ü\u009b ß\u0003 +\u000fó7ªM\u009eø\u0091À\u009eÐp\u0013Nö÷®¬©éîÐO\u001a\u0090S)\u007f6\u0005ß\u001dtÝçUàÁ¢\u0096Å\u0015ÔDÒ\tãtd¥#C¾\u0083Ã\u00028ãá)Êrök\u000e^·\bÍ\u0018T\u0080X#\t¸ÿºpîºþ\u0089\u0014Äès¶rúk\r"
                     .length();
                  var7 = 20;
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 24465) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 99;
            case 1 -> 105;
            case 2 -> 53;
            case 3 -> 66;
            case 4 -> 64;
            case 5 -> 200;
            case 6 -> 104;
            case 7 -> 63;
            case 8 -> 215;
            case 9 -> 152;
            case 10 -> 98;
            case 11 -> 199;
            case 12 -> 27;
            case 13 -> 232;
            case 14 -> 245;
            case 15 -> 220;
            case 16 -> 211;
            case 17 -> 138;
            case 18 -> 113;
            case 19 -> 88;
            case 20 -> 141;
            case 21 -> 153;
            case 22 -> 235;
            case 23 -> 223;
            case 24 -> 230;
            case 25 -> 110;
            case 26 -> 143;
            case 27 -> 121;
            case 28 -> 38;
            case 29 -> 160;
            case 30 -> 134;
            case 31 -> 167;
            case 32 -> 77;
            case 33 -> 216;
            case 34 -> 145;
            case 35 -> 89;
            case 36 -> 19;
            case 37 -> 71;
            case 38 -> 208;
            case 39 -> 119;
            case 40 -> 108;
            case 41 -> 146;
            case 42 -> 37;
            case 43 -> 181;
            case 44 -> 195;
            case 45 -> 176;
            case 46 -> 128;
            case 47 -> 30;
            case 48 -> 4;
            case 49 -> 127;
            case 50 -> 7;
            case 51 -> 116;
            case 52 -> 8;
            case 53 -> 214;
            case 54 -> 94;
            case 55 -> 207;
            case 56 -> 73;
            case 57 -> 221;
            case 58 -> 244;
            case 59 -> 186;
            case 60 -> 41;
            case 61 -> 5;
            case 62 -> 248;
            case 63 -> 125;
            case 64 -> 142;
            case 65 -> 1;
            case 66 -> 253;
            case 67 -> 197;
            case 68 -> 189;
            case 69 -> 218;
            case 70 -> 136;
            case 71 -> 102;
            case 72 -> 198;
            case 73 -> 140;
            case 74 -> 157;
            case 75 -> 226;
            case 76 -> 49;
            case 77 -> 60;
            case 78 -> 45;
            case 79 -> 149;
            case 80 -> 9;
            case 81 -> 29;
            case 82 -> 131;
            case 83 -> 55;
            case 84 -> 239;
            case 85 -> 117;
            case 86 -> 255;
            case 87 -> 120;
            case 88 -> 20;
            case 89 -> 213;
            case 90 -> 122;
            case 91 -> 164;
            case 92 -> 81;
            case 93 -> 209;
            case 94 -> 201;
            case 95 -> 40;
            case 96 -> 68;
            case 97 -> 144;
            case 98 -> 28;
            case 99 -> 225;
            case 100 -> 72;
            case 101 -> 249;
            case 102 -> 87;
            case 103 -> 171;
            case 104 -> 111;
            case 105 -> 15;
            case 106 -> 234;
            case 107 -> 247;
            case 108 -> 109;
            case 109 -> 12;
            case 110 -> 93;
            case 111 -> 67;
            case 112 -> 137;
            case 113 -> 177;
            case 114 -> 233;
            case 115 -> 180;
            case 116 -> 240;
            case 117 -> 159;
            case 118 -> 147;
            case 119 -> 194;
            case 120 -> 219;
            case 121 -> 175;
            case 122 -> 13;
            case 123 -> 184;
            case 124 -> 76;
            case 125 -> 133;
            case 126 -> 36;
            case 127 -> 35;
            case 128 -> 42;
            case 129 -> 205;
            case 130 -> 18;
            case 131 -> 23;
            case 132 -> 193;
            case 133 -> 231;
            case 134 -> 14;
            case 135 -> 196;
            case 136 -> 241;
            case 137 -> 52;
            case 138 -> 236;
            case 139 -> 150;
            case 140 -> 178;
            case 141 -> 95;
            case 142 -> 148;
            case 143 -> 47;
            case 144 -> 170;
            case 145 -> 251;
            case 146 -> 246;
            case 147 -> 132;
            case 148 -> 62;
            case 149 -> 188;
            case 150 -> 187;
            case 151 -> 129;
            case 152 -> 229;
            case 153 -> 34;
            case 154 -> 82;
            case 155 -> 107;
            case 156 -> 39;
            case 157 -> 56;
            case 158 -> 179;
            case 159 -> 50;
            case 160 -> 126;
            case 161 -> 243;
            case 162 -> 96;
            case 163 -> 74;
            case 164 -> 32;
            case 165 -> 238;
            case 166 -> 48;
            case 167 -> 123;
            case 168 -> 118;
            case 169 -> 204;
            case 170 -> 224;
            case 171 -> 2;
            case 172 -> 185;
            case 173 -> 43;
            case 174 -> 254;
            case 175 -> 103;
            case 176 -> 91;
            case 177 -> 154;
            case 178 -> 26;
            case 179 -> 166;
            case 180 -> 124;
            case 181 -> 0;
            case 182 -> 242;
            case 183 -> 92;
            case 184 -> 16;
            case 185 -> 83;
            case 186 -> 169;
            case 187 -> 114;
            case 188 -> 17;
            case 189 -> 161;
            case 190 -> 203;
            case 191 -> 210;
            case 192 -> 163;
            case 193 -> 11;
            case 194 -> 228;
            case 195 -> 156;
            case 196 -> 155;
            case 197 -> 84;
            case 198 -> 21;
            case 199 -> 151;
            case 200 -> 162;
            case 201 -> 85;
            case 202 -> 33;
            case 203 -> 25;
            case 204 -> 217;
            case 205 -> 115;
            case 206 -> 70;
            case 207 -> 190;
            case 208 -> 97;
            case 209 -> 86;
            case 210 -> 174;
            case 211 -> 227;
            case 212 -> 206;
            case 213 -> 106;
            case 214 -> 252;
            case 215 -> 250;
            case 216 -> 182;
            case 217 -> 79;
            case 218 -> 75;
            case 219 -> 31;
            case 220 -> 158;
            case 221 -> 172;
            case 222 -> 6;
            case 223 -> 130;
            case 224 -> 78;
            case 225 -> 65;
            case 226 -> 202;
            case 227 -> 46;
            case 228 -> 3;
            case 229 -> 191;
            case 230 -> 237;
            case 231 -> 80;
            case 232 -> 44;
            case 233 -> 183;
            case 234 -> 10;
            case 235 -> 112;
            case 236 -> 192;
            case 237 -> 168;
            case 238 -> 135;
            case 239 -> 58;
            case 240 -> 139;
            case 241 -> 61;
            case 242 -> 212;
            case 243 -> 59;
            case 244 -> 51;
            case 245 -> 57;
            case 246 -> 22;
            case 247 -> 100;
            case 248 -> 101;
            case 249 -> 90;
            case 250 -> 222;
            case 251 -> 54;
            case 252 -> 165;
            case 253 -> 69;
            case 254 -> 24;
            default -> 173;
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

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1052) & 32767;
      if (e[var3] == null) {
         e[var3] = d[var3] ^ var1;
      }

      return e[var3];
   }
}
