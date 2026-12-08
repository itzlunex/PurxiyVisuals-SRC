package dev.purxiy.core.color;

record ColorHelper_Z(int rgb, int on, int off) {
   static final int BOLD = 1;
   static final int ITALIC = 2;
   static final int UNDERLINED = 4;
   static final int STRIKETHROUGH = 8;
   static final int OBFUSCATED = 16;
   static final int ALL = 31;

   static ColorHelper_Z color(int rgb) {
      return new ColorHelper_Z(rgb, 0, 31);
   }

   ColorHelper_Z with(int format) {
      return new ColorHelper_Z(this.rgb, this.on | format, this.off & ~format);
   }

   boolean has(int format) {
      return (this.on & format) != 0;
   }

   boolean clears(int format) {
      return (this.off & format) != 0;
   }
}
