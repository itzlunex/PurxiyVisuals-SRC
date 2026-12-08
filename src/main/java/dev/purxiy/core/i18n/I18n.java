package dev.purxiy.core.i18n;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontInterRegular;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.Character.UnicodeBlock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class I18n {
   public static final String AUTO = "Auto";
   public static final String ENGLISH = "English";
   public static final String RUSSIAN = "Русский";
   private static final String DICTIONARY = "assets/purxiy/i18n/ru_ru.json";
   private static final String CYRILLIC = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя№";
   private static final Locale RU = Locale.forLanguageTag("ru");
   private static final Map<String, String> EXACT = new HashMap<>();
   private static final Map<String, String[]> FORMS = new HashMap<>();
   private static final List<I18n.p> RULES = new ArrayList<>();
   private static final Map<String, String> BUILT = new LinkedHashMap<String, String>(256, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<String, String> eldest) {
         return this.size() > 1024;
      }
   };
   private static Supplier<String> setting = () -> "Auto";
   @Nullable
   private static String lastSetting;
   @Nullable
   private static String lastGame;
   private static boolean noGame;
   private static volatile I18n.m current = I18n.m.ENGLISH;
   private static int revision;
   private static int paused;
   private static boolean loaded;
   private static boolean preloaded;
   @Nullable
   private static final Path MISSING = path("purxiy.i18n.missing");
   private static final Set<String> missing = ConcurrentHashMap.newKeySet();
   private static int missingWritten;
   private static boolean dumped;

   private I18n() {
   }

   @Nullable
   private static Path path(String property) {
      String value = System.getProperty(property);
      return value != null && !value.isBlank() ? Path.of(value) : null;
   }

   public static void bind(Supplier<String> languageSetting) {
      setting = languageSetting;
   }

   public static I18n.m current() {
      update();
      return current;
   }

   public static boolean russian() {
      return current() == I18n.m.RUSSIAN;
   }

   public static Locale locale() {
      return russian() ? RU : Locale.ENGLISH;
   }

   public static int revision() {
      update();
      return revision;
   }

   public static void frame() {
      paused = 0;
   }

   public static void pause() {
      paused++;
   }

   public static void resume() {
      if (paused > 0) {
         paused--;
      }
   }

   public static CharSequence display(CharSequence text) {
      if (paused <= 0 && text instanceof String s && !s.isEmpty()) {
         update();
         if (current == I18n.m.ENGLISH) {
            return text;
         }

         String exact = EXACT.get(s);
         return exact != null ? exact : built(s);
      }

      return text;
   }

   public static String shown(String text) {
      return display(text).toString();
   }

   public static String tr(String english) {
      if (english != null && !english.isEmpty() && current() != I18n.m.ENGLISH) {
         String exact = EXACT.get(english);
         return exact != null ? exact : built(english);
      } else {
         return english;
      }
   }

   public static String plural(double n, String one, String other) {
      if (current() == I18n.m.RUSSIAN) {
         String[] forms = FORMS.get(one + "|" + other);
         if (forms != null) {
            return russianForm(n, forms);
         }
      }

      return n == 1.0 ? one : other;
   }

   private static String built(String s) {
      String cached = BUILT.get(s);
      if (cached != null) {
         return cached;
      } else {
         String result = s;
         if (hasLatin(s)) {
            for (I18n.p rule : RULES) {
               Matcher m = rule.pattern.matcher(s);
               if (m.matches()) {
                  result = rule.apply(m);
                  break;
               }
            }

            if (result == s && MISSING != null && !hasCyrillic(s)) {
               missing.add(s);
            }
         }

         BUILT.put(s, result);
         return result;
      }
   }

   private static boolean hasLatin(String s) {
      for (int i = 0; i < s.length(); i++) {
         char ch = s.charAt(i);
         if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z') {
            return true;
         }
      }

      return false;
   }

   private static boolean hasCyrillic(String s) {
      for (int i = 0; i < s.length(); i++) {
         if (UnicodeBlock.of(s.charAt(i)) == UnicodeBlock.CYRILLIC) {
            return true;
         }
      }

      return false;
   }

   static String russianForm(double n, String[] forms) {
      if (forms.length < 3) {
         return forms[Math.min(forms.length - 1, n == 1.0 ? 0 : 1)];
      } else {
         double abs = Math.abs(n);
         if (abs != Math.rint(abs)) {
            return forms[1];
         } else {
            long i = (long)abs;
            long ten = i % 10L;
            long hundred = i % 100L;
            if (ten == 1L && hundred != 11L) {
               return forms[0];
            } else {
               return ten < 2L || ten > 4L || hundred >= 12L && hundred <= 14L ? forms[2] : forms[1];
            }
         }
      }
   }

   private static void update() {
      String chosen = setting.get();
      String game = gameLanguage();
      if (chosen != lastSetting || game != lastGame) {
         lastSetting = chosen;
         lastGame = game;

         I18n.m next = switch (chosen) {
            case "English" -> I18n.m.ENGLISH;
            case "Русский" -> I18n.m.RUSSIAN;
            default -> game != null && game.startsWith("ru") ? I18n.m.RUSSIAN : I18n.m.ENGLISH;
         };
         if (next == I18n.m.RUSSIAN) {
            load();
            preload();
         }

         if (next != current) {
            current = next;
            revision++;
            synchronized (BUILT) {
               BUILT.clear();
            }
         }
      }
   }

   @Nullable
   private static String gameLanguage() {
      if (noGame) {
         return null;
      } else {
         try {
            class_310 mc = class_310.method_1551();
            return mc != null && mc.field_1690 != null ? mc.field_1690.field_1883 : null;
         } catch (LinkageError var1) {
            noGame = true;
            return null;
         }
      }
   }

   private static void preload() {
      if (!preloaded && FontInterRegular.REGULAR != null) {
         preloaded = true;

         for (FontResource font : new FontResource[]{FontInterRegular.MEDIUM, FontInterRegular.SEMIBOLD, FontInterRegular.REGULAR, FontInterRegular.BOLD}) {
            font.preload("АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя№");
         }
      }
   }

   private static void load() {
      if (!loaded) {
         loaded = true;

         try {
            label84: {
               try (InputStream in = I18n.class.getClassLoader().getResourceAsStream("assets/purxiy/i18n/ru_ru.json")) {
                  if (in != null) {
                     JsonObject json = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();

                     for (Entry<String, JsonElement> entry : json.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue().getAsString();
                        if (!key.startsWith("//")) {
                           if (key.contains("{")) {
                              RULES.add(I18n.p.of(key, value));
                           } else if (key.contains("|")) {
                              FORMS.put(key, value.split("\\|"));
                           } else {
                              EXACT.put(key, value);
                           }
                        }
                     }

                     RULES.sort((a, b) -> Integer.compare(b.literal, a.literal));
                     RenderBridge.LOGGER.info("Purxiy: loaded {} translations, {} patterns and {} word forms", new Object[]{EXACT.size(), RULES.size(), FORMS.size()});
                     break label84;
                  }

                  RenderBridge.LOGGER.warn("Purxiy: no dictionary at {}", "assets/purxiy/i18n/ru_ru.json");
               }

               return;
            }
         } catch (Exception var8) {
            RenderBridge.LOGGER.error("Purxiy: could not read {}", "assets/purxiy/i18n/ru_ru.json", var8);
         }

         if (MISSING != null) {
            Thread writer = new Thread(I18n::writeMissingLoop, "Purxiy i18n missing");
            writer.setDaemon(true);
            writer.start();
         }
      }
   }

   private static void writeMissingLoop() {
      while (true) {
         try {
            Thread.sleep(3000L);
            dumpOnce();
            if (missing.size() != missingWritten && MISSING != null) {
               missingWritten = missing.size();
               Files.createDirectories(MISSING.toAbsolutePath().getParent());
               Files.writeString(MISSING, String.join("\n", new TreeSet<>(missing)) + "\n", StandardCharsets.UTF_8);
            }
         } catch (InterruptedException var1) {
            return;
         } catch (Exception var2) {
            RenderBridge.LOGGER.warn("Purxiy: could not write missing translations", var2);
         }
      }
   }

   private static void dumpOnce() throws IOException {
   }

   public static enum m {
      ENGLISH,
      RUSSIAN;
   }

   private static record p(Pattern pattern, String[] names, String template, int literal) {
      private static final Pattern PLACEHOLDER = Pattern.compile("\\{([nsr][0-9]?)}");
      private static final Pattern OUT = Pattern.compile("\\{([nsr][0-9]?)(?::([^}]*))?}");

      static I18n.p of(String key, String value) {
         StringBuilder regex = new StringBuilder("^");
         List<String> names = new ArrayList<>();
         Matcher m = PLACEHOLDER.matcher(key);
         int last = 0;

         int literal;
         for (literal = 0; m.find(); last = m.end()) {
            regex.append(Pattern.quote(key.substring(last, m.start())));
            literal += m.start() - last;
            String name = m.group(1);
            names.add(name);
            regex.append(name.charAt(0) == 'n' ? "([-+−]?\\d+(?:[.,]\\d+)?)" : "(.+?)");
         }

         regex.append(Pattern.quote(key.substring(last))).append('$');
         literal += key.length() - last;
         return new I18n.p(Pattern.compile(regex.toString()), names.toArray(String[]::new), value, literal);
      }

      String apply(Matcher m) {
         Map<String, String> values = new HashMap<>();

         for (int i = 0; i < this.names.length; i++) {
            values.put(this.names[i], m.group(i + 1));
         }

         Matcher out = OUT.matcher(this.template);
         StringBuilder sb = new StringBuilder();

         while (out.find()) {
            String name = out.group(1);
            String value = values.getOrDefault(name, "");
            String replacement;
            if (out.group(2) != null) {
               replacement = I18n.russianForm(number(value), out.group(2).split("\\|"));
            } else if (name.charAt(0) == 's') {
               replacement = I18n.tr(value);
            } else {
               replacement = value;
            }

            out.appendReplacement(sb, Matcher.quoteReplacement(replacement));
         }

         out.appendTail(sb);
         return sb.toString();
      }

      private static double number(String value) {
         try {
            return Double.parseDouble(value.replace(',', '.').replace('−', '-'));
         } catch (NumberFormatException var2) {
            return 0.0;
         }
      }
   }
}
