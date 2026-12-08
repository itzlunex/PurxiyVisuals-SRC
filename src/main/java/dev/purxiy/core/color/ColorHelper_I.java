package dev.purxiy.core.color;

import java.util.Arrays;
import javax.annotation.Nullable;

public final class ColorHelper_I {
   static final int MAX_LENGTH = 32;
   private static final int[] LEGACY_COLORS = new int[]{
      0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215
   };
   final String raw;
   final String visible;
   final int[] codepoints;
   @Nullable
   final ColorHelper_Z[] paints;
   final boolean hasUpper;
   final boolean hasLower;

   private ColorHelper_I(String raw, int[] codepoints, @Nullable ColorHelper_Z[] paints) {
      this.raw = raw;
      this.codepoints = codepoints;
      this.paints = paints;
      this.visible = new String(codepoints, 0, codepoints.length);
      boolean upper = false;
      boolean lower = false;

      for (int cp : codepoints) {
         upper |= Character.isUpperCase(cp);
         lower |= Character.isLowerCase(cp);
      }

      this.hasUpper = upper;
      this.hasLower = lower;
   }

   static ColorHelper_I plain(String text) {
      return new ColorHelper_I(text, text.codePoints().toArray(), null);
   }

   public static ColorHelper_I parse(String raw) {
      String text = raw.strip();
      int[] cps = new int[Math.min(text.length(), 32)];
      ColorHelper_Z[] paints = new ColorHelper_Z[cps.length];
      int n = 0;
      boolean coded = false;
      ColorHelper_Z current = null;
      int i = 0;

      while (i < text.length() && n < cps.length) {
         char c = text.charAt(i);
         if ((c == '&' || c == 167) && i + 1 < text.length()) {
            char code = Character.toLowerCase(text.charAt(i + 1));
            if (code == '#' && i + 8 <= text.length() && isHex(text, i + 2, 6)) {
               current = ColorHelper_Z.color(Integer.parseInt(text, i + 2, i + 8, 16));
               coded = true;
               i += 8;
               continue;
            }

            int digit = Character.digit(code, 16);

            int format = switch (code) {
               case 'k' -> 16;
               case 'l' -> 1;
               case 'm' -> 8;
               case 'n' -> 4;
               case 'o' -> 2;
               default -> 0;
            };
            if (digit >= 0 || format != 0 || code == 'r') {
               current = digit >= 0 ? ColorHelper_Z.color(LEGACY_COLORS[digit]) : (format != 0 ? (current == null ? new ColorHelper_Z(-1, 0, 0) : current).with(format) : null);
               coded = true;
               i += 2;
               continue;
            }
         }

         int cp = text.codePointAt(i);
         i += Character.charCount(cp);
         if (!Character.isISOControl(cp)) {
            cps[n] = cp;
            paints[n] = current;
            n++;
         }
      }

      while (n > 0 && Character.isWhitespace(cps[n - 1])) {
         n--;
      }

      i = 0;

      while (i < n && Character.isWhitespace(cps[i])) {
         i++;
      }

      return new ColorHelper_I(raw, Arrays.copyOfRange(cps, i, n), coded ? Arrays.copyOfRange(paints, i, n) : null);
   }

   private static boolean isHex(String s, int from, int count) {
      for (int i = from; i < from + count; i++) {
         if (Character.digit(s.charAt(i), 16) < 0) {
            return false;
         }
      }

      return true;
   }

   public String visible() {
      return this.visible;
   }

   public boolean isEmpty() {
      return this.codepoints.length == 0;
   }

   public int length() {
      return this.codepoints.length;
   }

   @Nullable
   ColorHelper_Z paint(int index) {
      return this.paints == null ? null : this.paints[index];
   }

   public int rgb(int index) {
      ColorHelper_Z paint = this.paint(index);
      return paint == null ? -1 : paint.rgb();
   }
}
