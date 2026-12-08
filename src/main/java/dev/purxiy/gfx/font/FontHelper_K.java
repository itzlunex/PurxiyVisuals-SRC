package dev.purxiy.gfx.font;

import dev.purxiy.core.i18n.I18n;
import java.util.ArrayList;
import java.util.List;

public final class FontHelper_K {
   private static final String ELLIPSIS = "…";

   private FontHelper_K() {
   }

   public static String ellipsize(FontResource font, String text, float size, float maxWidth, float tracking) {
      text = I18n.shown(text);
      I18n.pause();

      String var5;
      try {
         var5 = cut(font, text, size, maxWidth, tracking);
      } finally {
         I18n.resume();
      }

      return var5;
   }

   private static String cut(FontResource font, String text, float size, float maxWidth, float tracking) {
      if (font.width(text, size, tracking) <= maxWidth) {
         return text;
      } else {
         float ellipsis = font.width("…", size, tracking);
         int lo = 0;
         int hi = text.length();

         while (lo < hi) {
            int mid = lo + hi + 1 >>> 1;
            if (font.width(text.substring(0, mid), size, tracking) + ellipsis <= maxWidth) {
               lo = mid;
            } else {
               hi = mid - 1;
            }
         }

         String head = text.substring(0, lo);
         if (!head.isEmpty() && Character.isHighSurrogate(head.charAt(head.length() - 1))) {
            head = head.substring(0, head.length() - 1);
         }

         return head.stripTrailing() + "…";
      }
   }

   public static List<String> wrap(FontResource font, String text, float size, float maxWidth, float tracking) {
      text = I18n.shown(text);
      I18n.pause();

      List var5;
      try {
         var5 = lines(font, text, size, maxWidth, tracking);
      } finally {
         I18n.resume();
      }

      return var5;
   }

   private static List<String> lines(FontResource font, String text, float size, float maxWidth, float tracking) {
      List<String> lines = new ArrayList<>();

      for (String paragraph : text.split("\n", -1)) {
         StringBuilder line = new StringBuilder();

         for (String word : paragraph.split(" ")) {
            if (!word.isEmpty()) {
               String candidate = line.isEmpty() ? word : line + " " + word;
               if (font.width(candidate, size, tracking) <= maxWidth) {
                  line.setLength(0);
                  line.append(candidate);
               } else {
                  if (!line.isEmpty()) {
                     lines.add(line.toString());
                     line.setLength(0);
                  }

                  while (font.width(word, size, tracking) > maxWidth && word.length() > 1) {
                     int cut = word.length() - 1;

                     while (cut > 1 && font.width(word.substring(0, cut), size, tracking) > maxWidth) {
                        cut--;
                     }

                     lines.add(word.substring(0, cut));
                     word = word.substring(cut);
                  }

                  line.append(word);
               }
            }
         }

         lines.add(line.toString());
      }

      return lines;
   }
}
