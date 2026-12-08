package dev.purxiy.loader.security;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class ModuleManifest {
   public static int MAX_PAYLOAD;
   public static int MAX_METADATA;
   private static int MAGIC;
   private final ModuleSpec spec;
   private final int plainSize;
   private final byte[] plainHash;
   private final byte[] cipherHash;
   private final byte[] nonce;
   private static String[] a;
   private static String[] b;
   private static long[] c;
   private static Integer[] d;

   public ModuleManifest(ModuleSpec var1, int var2, byte[] var3, byte[] var4, byte[] var5) {
      super();

            byte[] var11 = null;
long var6 = 54858261621316L;
      int var10000 = 0;

      int var8 = var10000;
      var10000 = var2;
      if (var8 == 0) {
         if (var2 <= 0) {
            throw new IllegalArgumentException(a(1355657010 - 8314, 1355657010 + 9186, (int)var6));
         }

         var10000 = var2;
      }

      if (var8 == 0) {
         if (var10000 > a(27715, 997282726595267263L ^ var6)) {
            throw new IllegalArgumentException(a(1355657010 - 8314, 1355657010 + 9186, (int)var6));
         }

         var10000 = var3.length;
      }

      label52: {
         if (var8 == 0) {
            if (var10000 != a(1572, 1007659449437085904L ^ var6)) {
               throw new IllegalArgumentException(a(1355657010 - 8314, 1355657010 + 9186, (int)var6));
            }

            var11 = var4;
            if (var8 != 0) {
               break label52;
            }

            var10000 = var4.length;
         }

         if (var10000 != a(21318, 7130298862560064945L ^ var6)) {
            throw new IllegalArgumentException(a(1355657010 - 8314, 1355657010 + 9186, (int)var6));
         }

         var11 = var5;
      }

      if (var11.length == a(6300, 3722818795060133477L ^ var6)) {
         Object[] var10001 = dev.purxiy.loader.security.SecurityHelper_B.a(var1);
         Method var12 = dev.purxiy.loader.security.SecurityHelper_B.d(7702588783580590873L, var6);
         Object[] var15 = var10001;
         Object var14 = null;

         try {
            var10001 = (Object[])var12.invoke(var14, var15);
         } catch (InvocationTargetException var9) {
            Throwable t = var9.getTargetException();
            if (t instanceof RuntimeException) throw (RuntimeException) t;
            if (t instanceof Error) throw (Error) t;
            throw new RuntimeException(t);
         } catch (IllegalAccessException var9) {
            throw new RuntimeException(var9);
         }

         this.spec = (ModuleSpec)(Object)var10001;
         this.plainSize = var2;
         this.plainHash = (byte[])var3.clone();
         this.cipherHash = (byte[])var4.clone();
         this.nonce = (byte[])var5.clone();
      } else {
         throw new IllegalArgumentException(a(1355657010 - 8314, 1355657010 + 9186, (int)var6));
      }
   }

   public native ModuleSpec spec();

   public native int plainSize();

   public native byte[] plainHash();

   public native byte[] cipherHash();

   public native byte[] nonce();

   public static native byte[] identity(ModuleSpec var0);

   public native byte[] encode();

   public static native ModuleManifest decode(byte[] var0) throws IOException;

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -6913) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 59;
            case 1 -> 24;
            case 2 -> 44;
            case 3 -> 134;
            case 4 -> 8;
            case 5 -> 54;
            case 6 -> 223;
            case 7 -> 28;
            case 8 -> 160;
            case 9 -> 196;
            case 10 -> 69;
            case 11 -> 6;
            case 12 -> 87;
            case 13 -> 231;
            case 14 -> 23;
            case 15 -> 218;
            case 16 -> 119;
            case 17 -> 240;
            case 18 -> 123;
            case 19 -> 228;
            case 20 -> 206;
            case 21 -> 244;
            case 22 -> 78;
            case 23 -> 205;
            case 24 -> 164;
            case 25 -> 82;
            case 26 -> 48;
            case 27 -> 238;
            case 28 -> 101;
            case 29 -> 106;
            case 30 -> 183;
            case 31 -> 15;
            case 32 -> 111;
            case 33 -> 21;
            case 34 -> 251;
            case 35 -> 61;
            case 36 -> 84;
            case 37 -> 104;
            case 38 -> 155;
            case 39 -> 158;
            case 40 -> 18;
            case 41 -> 83;
            case 42 -> 120;
            case 43 -> 40;
            case 44 -> 80;
            case 45 -> 13;
            case 46 -> 248;
            case 47 -> 168;
            case 48 -> 211;
            case 49 -> 220;
            case 50 -> 189;
            case 51 -> 138;
            case 52 -> 166;
            case 53 -> 185;
            case 54 -> 245;
            case 55 -> 75;
            case 56 -> 190;
            case 57 -> 135;
            case 58 -> 146;
            case 59 -> 94;
            case 60 -> 201;
            case 61 -> 79;
            case 62 -> 51;
            case 63 -> 187;
            case 64 -> 116;
            case 65 -> 43;
            case 66 -> 91;
            case 67 -> 145;
            case 68 -> 178;
            case 69 -> 186;
            case 70 -> 227;
            case 71 -> 232;
            case 72 -> 14;
            case 73 -> 99;
            case 74 -> 41;
            case 75 -> 167;
            case 76 -> 52;
            case 77 -> 39;
            case 78 -> 1;
            case 79 -> 222;
            case 80 -> 90;
            case 81 -> 42;
            case 82 -> 46;
            case 83 -> 131;
            case 84 -> 151;
            case 85 -> 136;
            case 86 -> 53;
            case 87 -> 241;
            case 88 -> 3;
            case 89 -> 226;
            case 90 -> 202;
            case 91 -> 16;
            case 92 -> 153;
            case 93 -> 129;
            case 94 -> 93;
            case 95 -> 130;
            case 96 -> 36;
            case 97 -> 50;
            case 98 -> 207;
            case 99 -> 229;
            case 100 -> 233;
            case 101 -> 216;
            case 102 -> 159;
            case 103 -> 105;
            case 104 -> 74;
            case 105 -> 0;
            case 106 -> 152;
            case 107 -> 199;
            case 108 -> 191;
            case 109 -> 237;
            case 110 -> 235;
            case 111 -> 175;
            case 112 -> 203;
            case 113 -> 97;
            case 114 -> 124;
            case 115 -> 148;
            case 116 -> 162;
            case 117 -> 200;
            case 118 -> 125;
            case 119 -> 176;
            case 120 -> 107;
            case 121 -> 56;
            case 122 -> 208;
            case 123 -> 249;
            case 124 -> 86;
            case 125 -> 188;
            case 126 -> 5;
            case 127 -> 27;
            case 128 -> 113;
            case 129 -> 215;
            case 130 -> 141;
            case 131 -> 194;
            case 132 -> 169;
            case 133 -> 31;
            case 134 -> 65;
            case 135 -> 147;
            case 136 -> 133;
            case 137 -> 209;
            case 138 -> 253;
            case 139 -> 239;
            case 140 -> 19;
            case 141 -> 143;
            case 142 -> 95;
            case 143 -> 72;
            case 144 -> 100;
            case 145 -> 58;
            case 146 -> 184;
            case 147 -> 219;
            case 148 -> 122;
            case 149 -> 161;
            case 150 -> 172;
            case 151 -> 171;
            case 152 -> 62;
            case 153 -> 102;
            case 154 -> 165;
            case 155 -> 181;
            case 156 -> 243;
            case 157 -> 246;
            case 158 -> 150;
            case 159 -> 127;
            case 160 -> 197;
            case 161 -> 10;
            case 162 -> 142;
            case 163 -> 108;
            case 164 -> 63;
            case 165 -> 128;
            case 166 -> 247;
            case 167 -> 180;
            case 168 -> 96;
            case 169 -> 70;
            case 170 -> 114;
            case 171 -> 117;
            case 172 -> 144;
            case 173 -> 76;
            case 174 -> 132;
            case 175 -> 195;
            case 176 -> 212;
            case 177 -> 149;
            case 178 -> 224;
            case 179 -> 35;
            case 180 -> 17;
            case 181 -> 242;
            case 182 -> 139;
            case 183 -> 157;
            case 184 -> 66;
            case 185 -> 22;
            case 186 -> 110;
            case 187 -> 137;
            case 188 -> 192;
            case 189 -> 115;
            case 190 -> 103;
            case 191 -> 57;
            case 192 -> 198;
            case 193 -> 29;
            case 194 -> 89;
            case 195 -> 60;
            case 196 -> 254;
            case 197 -> 12;
            case 198 -> 33;
            case 199 -> 170;
            case 200 -> 68;
            case 201 -> 173;
            case 202 -> 210;
            case 203 -> 30;
            case 204 -> 67;
            case 205 -> 88;
            case 206 -> 163;
            case 207 -> 32;
            case 208 -> 26;
            case 209 -> 34;
            case 210 -> 92;
            case 211 -> 20;
            case 212 -> 9;
            case 213 -> 255;
            case 214 -> 217;
            case 215 -> 85;
            case 216 -> 213;
            case 217 -> 126;
            case 218 -> 236;
            case 219 -> 109;
            case 220 -> 11;
            case 221 -> 71;
            case 222 -> 121;
            case 223 -> 179;
            case 224 -> 77;
            case 225 -> 252;
            case 226 -> 234;
            case 227 -> 182;
            case 228 -> 156;
            case 229 -> 204;
            case 230 -> 45;
            case 231 -> 7;
            case 232 -> 214;
            case 233 -> 193;
            case 234 -> 221;
            case 235 -> 73;
            case 236 -> 37;
            case 237 -> 49;
            case 238 -> 2;
            case 239 -> 225;
            case 240 -> 25;
            case 241 -> 230;
            case 242 -> 118;
            case 243 -> 250;
            case 244 -> 112;
            case 245 -> 81;
            case 246 -> 177;
            case 247 -> 98;
            case 248 -> 55;
            case 249 -> 64;
            case 250 -> 47;
            case 251 -> 174;
            case 252 -> 38;
            case 253 -> 154;
            case 254 -> 4;
            default -> 140;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3258;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static {
   }
}
