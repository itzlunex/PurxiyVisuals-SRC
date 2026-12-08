package dev.purxiy.features.mount;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import javax.imageio.ImageIO;
import org.lwjgl.system.MemoryUtil;

public final class MountCouldNotLoadVehicle {
   public static final int y = 0;
   public static final int d = 1;
   public static final int H;
   public static final int g;
   public static final int u;
   public static final int c;
   public static final int v;
   public static final int e;
   public static final int R;
   public static final int j;
   public static final int m;
   public static final int E;
   public static final int n;
   public static final int W;
   public static final int U;
   public static final int i;
   public static final int F;
   public static final int s;
   public static final int S = 0;
   public static final int K = 1;
   public static final int T;
   public static final int O;
   public static final int p;
   public static final int l;
   public static final int A;
   public static final int w;
   public static final int J;
   public static final int r;
   public static final int x = 0;
   public static final int h = 1;
   public static final int Z;
   public static final int Y;
   public final String o;
   public final float[] a;
   public final float[] V;
   public final int k;
   public final float[] q;
   public final float[] D;
   public final List<MountCouldNotLoadVehicle.Inner_b> B;
   public final List<MountCouldNotLoadVehicle.Inner_g> P;
   public final List<MountCouldNotLoadVehicle.Inner_t> L;
   public ByteBuffer X;
   public ByteBuffer I;
   public final int f;
   public final int z;
   private static final String[] b;
   private static final String[] t;
   private static final long[] C;
   private static final Integer[] G;

   private MountCouldNotLoadVehicle(
      String var1,
      float[] var2,
      float[] var3,
      List<MountCouldNotLoadVehicle.Inner_b> var4,
      List<MountCouldNotLoadVehicle.Inner_g> var5,
      List<MountCouldNotLoadVehicle.Inner_t> var6,
      ByteBuffer var7,
      ByteBuffer var8,
      int var9,
      int var10,
      int var11,
      float[] var12,
      float[] var13
   ) {
      this.o = var1;
      this.a = var2;
      this.V = var3;
      this.B = var4;
      this.P = var5;
      this.L = var6;
      this.X = var7;
      this.I = var8;
      this.f = var9;
      this.z = var10;
      this.k = var11;
      this.q = var12;
      this.D = var13;
   }

   public static CompletableFuture<MountCouldNotLoadVehicle> load(String var0) {
      long var1 = 127495472330766L;
      long var3 = var1 ^ 22054337531100L;
      return dev.purxiy.features.mount.MountHelper_U.submit(() -> {
         long var3x = var3 ^ 111062160063942L;

         try {
            return R(var3x, var0);
         } catch (Exception var6) {
            throw new IllegalStateException("Could not load vehicle " + var0, var6);
         }
      });
   }

   public void releaseCpu() {
      if (this.X != null) {
         MemoryUtil.memFree(this.X);
      }

      if (this.I != null) {
         MemoryUtil.memFree(this.I);
      }

      this.X = null;
      this.I = null;

      for (MountCouldNotLoadVehicle.Inner_t var2 : this.L) {
         if (var2.O != null) {
            for (ByteBuffer var6 : var2.O) {
               MemoryUtil.memFree(var6);
            }

            var2.O = null;
         }
      }
   }

   private static MountCouldNotLoadVehicle R(long var0, String var2) throws IOException, DataFormatException {
      java.nio.ByteBuffer var49 = null;
      Inflater var71 = null;
      ArrayList var72 = null;
      int var74 = 0;
      long var3 = (var0 ^ 128585682920848L) >>> 16;
      int var5 = (int)((var0 ^ 128585682920848L) << 48 >>> 48);
      long var6 = var0 ^ 1825621431437L;
      long var8 = var0 ^ 85445588420482L;
      int var10004 = -1707317820 + -((char)-17547);
      int var10005 = (int)var0;
      var10004 = -1707317820 + -((char)-11203);
      var10005 = 1707317820 + (char)-8493;
      int var10006 = (int)var0;
      InputStream var12 = MountCouldNotLoadVehicle.class.getResourceAsStream("/assets/purxiy/garage/" + var2 + ".pgv");
      boolean var10 = false;

      byte[] var11;
      label209: {
         try {
            InputStream var10000 = var12;
            if (!var10) {
               if (var12 == null) {
                  var10004 = -1707317820 + -((char)-22199);
                  var10005 = (int)var0;
                  throw new IOException("missing " + var2);
               }

               var10000 = var12;
            }

            var11 = var10000.readAllBytes();
            if (var10) {
               break label209;
            }
         } catch (Throwable var48) {
            if (!var10 && var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var47) {
                  var48.addSuppressed(var47);
               }
            }

            throw var48;
         }

         if (var12 != null) {
            var12.close();
         }
      }

      label213: {
         byte[] var13;
         byte[] var68;
         label214: {
            var49 = ByteBuffer.wrap(var11).order(ByteOrder.LITTLE_ENDIAN);
            var13 = new byte[4];
            var49.get(var13);
            byte var67 = var13[0];
            if (!var10) {
               short var10001 = 736;
               long var10002 = 1322576970152414749L ^ var0;
               if (var67 != 80) {
                  break label213;
               }

               var68 = var13;
               if (var10) {
                  break label214;
               }

               var67 = var13[1];
            }

            short var80 = 24534;
            long var105 = 4348821052541981481L ^ var0;
            if (var67 != 71) {
               break label213;
            }

            var68 = var13;
         }

         label216: {
            byte var69 = var68[2];
            if (!var10) {
               short var81 = 28908;
               long var106 = 805277198531460139L ^ var0;
               if (var69 != 86) {
                  break label213;
               }

               var68 = var13;
               if (var10) {
                  break label216;
               }

               var69 = var13[3];
            }

            short var82 = 12888;
            long var107 = 7506612495563538053L ^ var0;
            if (var69 != 49) {
               break label213;
            }

            var68 = new byte[var49.getInt()];
         }

         byte[] var14 = var68;
         var49.get(var14);
         JsonObject var15 = (JsonObject)new Gson().fromJson(new String(var14, StandardCharsets.UTF_8), JsonObject.class);
         int var16 = var49.getInt();
         int var17 = var49.getInt();
         byte[] var18 = new byte[var17];
         var49.get(var18);
         byte[] var19 = new byte[var16];
         Inflater var20 = new Inflater();
         var20.setInput(var18);
         int var21 = 0;

         while (true) {
            if (var21 < var16) {
               var71 = var20;
               if (var10 || var10) {
                  break;
               }

               if (!var20.finished()) {
                  var21 += var20.inflate(var19, var21, var16 - var21);
                  if (!var10) {
                     continue;
                  }
               }
            }

            var71 = var20;
            break;
         }

         var71.end();
         if (var21 != var16) {
            int var130 = -1707317820 + -((char)-11251);
            var10004 = (int)var0;
            throw new IOException("short mesh data");
         }

         int var83 = -1707317820 + -((char)-11198);
         int var108 = 1707317820 + (char)-22047;
         float[] var22 = n(var3, (char)var5, var15.getAsJsonArray("lo"));
         var83 = -1707317820 + -((char)-11230);
         var108 = 1707317820 + (char)-26085;
         float[] var23 = n(var3, (char)var5, var15.getAsJsonArray("hi"));
         var83 = -1707317820 + -((char)-11250);
         var108 = -1707317820 + -((char)-16084);
         int var24 = var15.get("verts").getAsInt();
         var83 = -1707317820 + -((char)-11247);
         var108 = -1707317820 + -29411;
         int var25 = var15.get("indices").getAsInt();
         ArrayList var26 = new ArrayList();
         var83 = -1707317820 + -((char)-11245);
         var108 = -1707317820 + -((char)-10009);
         Iterator var27 = var15.getAsJsonArray("materials").iterator();

         while (true) {
            if (var27.hasNext()) {
               JsonElement var28 = (JsonElement)var27.next();
               var72 = var26;
               if (var10) {
                  break;
               }

               var26.add(S(var6, var28.getAsJsonObject()));
               if (!var10) {
                  continue;
               }
            }

            var72 = new ArrayList();
            break;
         }

         ArrayList var50 = var72;
         var83 = -1707317820 + -((char)-11201);
         var108 = 1707317820 + (char)-8104;
         float[][] var51 = new float[var15.getAsJsonArray("draws").size()][];
         int var29 = 0;
         var83 = -1707317820 + -((char)-11238);
         var108 = 1707317820 + (char)-25039;

         for (JsonElement var31 : var15.getAsJsonArray("draws")) {
            JsonObject var32 = var31.getAsJsonObject();
            var10005 = -1707317820 + -((char)-11244);
            var10006 = -1707317820 + -((char)-22657);
            int var10007 = (int)var0;
            var10004 = var32.get("mat").getAsInt();
            var10006 = -1707317820 + -((char)-11200);
            var10007 = 1707317820 + (char)-7975;
            int var10008 = (int)var0;
            var10005 = var32.get("part").getAsInt();
            var10007 = -1707317820 + -((char)-11210);
            var10008 = 1707317820 + 31520;
            var10006 = var32.get("base").getAsInt();
            var10008 = -1707317820 + -((char)-11209);
            var10007 = var32.get("verts").getAsInt();
            var10008 = var32.get("first").getAsInt();
            var50.add(new MountCouldNotLoadVehicle.Inner_g(var10004, var10005, var10006, var10007, var10008, var32.get("count").getAsInt()));
            var108 = var29++;
            var10004 = -1707317820 + -((char)-11243);
            var10005 = 1707317820 + 30584;
            var10006 = (int)var0;
            var51[var108] = n(var3, (char)var5, var32.getAsJsonArray("uv"));
            if (var10) {
               break;
            }
         }

         ByteBuffer var52 = ByteBuffer.wrap(var19).order(ByteOrder.LITTLE_ENDIAN);
         short var73 = 24347;
         long var90 = 745662666324267972L ^ var0;
         short[][] var53 = new short[7][var24];
         int var54 = 0;

         while (true) {
            short var91 = 24124;
            long var116 = 6107974198690730688L ^ var0;
            if (var54 < 7) {
               var74 = 0;
               if (var10) {
                  break;
               }

               short var33 = 0;
               int var34 = 0;

               label146: {
                  while (var34 < var24) {
                     var33 += var52.getShort();
                     if (var10) {
                        break label146;
                     }

                     var53[var54][var34] = var33;
                     var34++;
                     if (var10) {
                        break;
                     }
                  }

                  var54++;
               }

               if (!var10) {
                  continue;
               }
            }

            var74 = var24;
            break;
         }

         byte[] var55 = new byte[var74];
         byte[] var56 = new byte[var24];
         byte[] var57 = new byte[var24];
         var52.get(var55);
         var52.get(var56);
         var52.get(var57);
         int var92 = 11021;
         long var117 = 116347764469737410L ^ var0;
         ByteBuffer var35 = MemoryUtil.memAlloc(var24 * 28).order(ByteOrder.nativeOrder());
         float var36 = (var23[0] - var22[0]) / 65535.0F;
         float var37 = (var23[1] - var22[1]) / 65535.0F;
         float var38 = (var23[2] - var22[2]) / 65535.0F;
         int var39 = 0;

         label131:
         while (true) {
            if (var39 < var50.size()) {
               label126:
               while (true) {
                  MountCouldNotLoadVehicle.Inner_g var40 = (MountCouldNotLoadVehicle.Inner_g)var50.get(var39);
                  float[] var41 = var51[var39];
                  float var42 = var41[2] / 65535.0F;
                  float var43 = var41[3] / 65535.0F;
                  if (var10) {
                     break label131;
                  }

                  int var44 = var40.k;

                  while (true) {
                     if (var44 >= var40.k + var40.i) {
                        break label126;
                     }

                     float var93 = var22[0];
                     short var118 = var53[0][var44];
                     short var139 = 7434;
                     long var156 = 4981811219584979416L ^ var0;
                     var35.putFloat(var93 + (float)(var118 & '\uffff') * var36);
                     float var94 = var22[1];
                     var118 = var53[1][var44];
                     var139 = 26956;
                     long var157 = 8018882672373065095L ^ var0;
                     var35.putFloat(var94 + (float)(var118 & '\uffff') * var37);
                     float var95 = var22[2];
                     var118 = var53[2][var44];
                     var139 = 26956;
                     long var158 = 8018882672373065095L ^ var0;
                     var35.putFloat(var95 + (float)(var118 & '\uffff') * var38);
                     float var96 = var41[0];
                     var118 = var53[3][var44];
                     var139 = 26956;
                     long var159 = 8018882672373065095L ^ var0;
                     var35.putFloat(var96 + (float)(var118 & '\uffff') * var42);
                     float var97 = var41[1];
                     var118 = var53[4][var44];
                     var139 = 26956;
                     long var160 = 8018882672373065095L ^ var0;
                     var35.putFloat(var97 + (float)(var118 & '\uffff') * var43);
                     short var76 = var53[5][var44];
                     var92 = (short)26956;
                     long var123 = 8018882672373065095L ^ var0;
                     int var45 = var76 & '\uffff';
                     if (var10) {
                        break;
                     }

                     var92 = (short)6808;
                     long var124 = 5172752544472962650L ^ var0;
                     short var77 = var53[6][var44];
                     var92 = (short)26956;
                     long var125 = 8018882672373065095L ^ var0;
                     int var46 = var77 & '\uffff';
                     var139 = 260;
                     long var161 = 4374940883882249668L ^ var0;
                     ByteBuffer var101 = var35.put((byte)(var45 >>> 8)).put((byte)var45);
                     var139 = 260;
                     long var162 = 4374940883882249668L ^ var0;
                     var101.put((byte)(var46 >>> 8)).put((byte)var46);
                     var35.put(var55[var44]).put(var56[var44]).put(var57[var44]).put((byte)0);
                     var44++;
                     if (var10) {
                        break label126;
                     }
                  }
               }

               var39++;
               if (!var10) {
                  continue;
               }
            }

            var35.flip();
            break;
         }

         ByteBuffer var58 = MemoryUtil.memAlloc(var25 * 4).order(ByteOrder.nativeOrder());
         int var59 = 0;
         int var60 = 0;

         while (true) {
            if (var60 < var25) {
               var59 += var52.getInt();
               if (var10) {
                  break;
               }

               var58.putInt(var59);
               var60++;
               if (!var10) {
                  continue;
               }
            }

            var58.flip();
            break;
         }

         ArrayList var61 = new ArrayList();
         var92 = -1707317820 + -((char)-11207);
         var108 = 1707317820 + (char)-23199;
         Iterator var62 = var15.getAsJsonArray("textures").iterator();

         while (true) {
            JsonObject var78 = null;
            if (var62.hasNext()) {
               JsonElement var64 = (JsonElement)var62.next();
               var78 = var64.getAsJsonObject();
               if (var10) {
                  break;
               }

               JsonObject var65 = var78;
               var108 = -1707317820 + -((char)-11208);
               var10004 = (int)var0;
               byte[] var66 = new byte[var65.get("size").getAsInt()];
               var49.get(var66);
               var10004 = -1707317820 + -((char)-11205);
               var10005 = 1707317820 + (char)-24871;
               var10006 = (int)var0;
               var61.add(c(var66, var65.get("kind").getAsString(), var8));
               if (!var10) {
                  continue;
               }
            }

            var92 = -1707317820 + -((char)-11239);
            var108 = 1707317820 + (char)-27073;
            JsonObject var79 = var15.getAsJsonObject("meta");
            var92 = -1707317820 + -((char)-11254);
            var108 = -1707317820 + -((char)-21494);
            JsonObject var63 = var79.getAsJsonObject("ground");
            int var190 = var63.get("tex").getAsInt();
            float[] var191 = n(var3, (char)var5, var63.getAsJsonArray("lo"));
            return new MountCouldNotLoadVehicle(var2, var22, var23, var26, var50, var61, var35, var58, var24, var25, var190, var191, n(var3, (char)var5, var63.getAsJsonArray("hi")));
         }
      }

      int var131 = -1707317820 + -((char)-11253);
      var10004 = (int)var0;
      throw new IOException("not a vehicle file");
   }

   private static MountCouldNotLoadVehicle.Inner_b S(long var0, JsonObject var2) {
      long var3 = (var0 ^ 129036394197277L) >>> 16;
      int var5 = (int)((var0 ^ 129036394197277L) << 48 >>> 48);
      int var10003 = (int)var0;
      String var6 = var2.get("alpha").getAsString();
      MountCouldNotLoadVehicle.Inner_b var10000 = null;
      var10003 = -1782552000 + -((char)-23273);
      String var7 = var2.get("name").getAsString();
      var10003 = var2.get("cls").getAsInt();
      float[] var11 = n(var3, (char)var5, var2.getAsJsonArray("base"));
      float var14 = var2.get("metal").getAsFloat();
      float var17 = var2.get("rough").getAsFloat();
      int var10010 = (int)var0;
      float var20 = var2.get("coat").getAsFloat();
      var10010 = -1782552000 + -32679;
      float[] var23 = n(var3, (char)var5, var2.getAsJsonArray("emissive"));
      var10010 = -1782552000 + -((char)-23246);
      float var26 = var2.get("emissive_gain").getAsFloat();
      if (var6.equals("BLEND")) {
         var10010 = 2;
      } else {
         var10010 = var6.equals("MASK") ? 1 : 0;
      }

      int var10014 = (int)var0;
      float var33 = var2.get("cutoff").getAsFloat();
      var10014 = -1782552000 + -((char)-26230);
      int var10015 = (int)var0;
      float var37 = var2.get("normal_scale").getAsFloat();
      var10014 = -1782552000 + -((char)-23295);
      var10015 = -1782552000 + -((char)-25994);
      int var10016 = (int)var0;
      float var41 = var2.get("tint").getAsFloat();
      var10015 = -1782552000 + -((char)-23244);
      var10016 = -1782552000 + -((char)-12683);
      var10014 = var2.get("tex_base").getAsInt();
      var10016 = -1782552000 + -((char)-23268);
      var10015 = var2.get("tex_mr").getAsInt();
      var10016 = var2.get("tex_normal").getAsInt();
      var10000 = new MountCouldNotLoadVehicle.Inner_b(
         var7,
         var10003,
         var11,
         var14,
         var17,
         var20,
         var23,
         var26,
         var10010,
         var33,
         var37,
         var41,
         var10014,
         var10015,
         var10016,
         var2.get("tex_emissive").getAsInt()
      );
      return var10000;
   }
   private static float[] n(long var0, char var2, JsonArray var3) {
      long var4 = var0 << 16 | (long)var2 << 48 >>> 48;
      float[] var7 = new float[var3.size()];
      int var8 = 0;
      byte var6 = 0;

      float[] var10000;
      label28:
      while (true) {
         if (var8 < var7.length) {
            var10000 = var7;
            int var10001 = var6;
            if (var0 > 0L) {
               if (var6 != 0) {
                  break;
               }

               var10001 = var8;
            }

            var7[var10001] = var3.get(var8).getAsFloat();
            var8++;
            if (var6 == 0) {
               continue;
            }
         }

         while (var0 <= 1L) {
            var8++;
            if (var6 == 0) {
               continue label28;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   private static MountCouldNotLoadVehicle.Inner_t c(byte[] var0, String var1, long var2) throws IOException {
      long var4 = (var2 ^ 40845794010589L) >>> 8;
      int var6 = (int)((var2 ^ 40845794010589L) << 56 >>> 56);
      BufferedImage var8 = ImageIO.read(new ByteArrayInputStream(var0));
      boolean var7 = false;
      BufferedImage var10000 = var8;
      if (!var7) {
         if (var8 == null) {
            int var30 = -1010156490 + -((char)-23020);
            int var34 = 1010156490 + 16840;
            throw new IOException("undecodable texture");
         }

         var10000 = var8;
      }

      int var9 = var10000.getWidth();
      short var23 = 32450;
      int var10 = var8.getHeight();
      long var10001 = 5580426254017328531L ^ var2;
      int[] var11 = var8.getRGB(0, 0, var9, var10, null, 0, var9);
      int var12 = 32 - Integer.numberOfLeadingZeros(Math.min(var9, var10));
      ByteBuffer[] var13 = new ByteBuffer[var12];
      int var26 = -1010156490 + -((char)-23049);
      boolean var14 = var1.equals("normal");
      int var15 = var9;
      int var16 = var10;
      int var17 = 0;

      while (var17 < var12) {
         ByteBuffer var18 = MemoryUtil.memAlloc(var15 * var16 * 4);
         int[] var19 = var11;
         int var20 = var11.length;
         int var21 = 0;

         label50: {
            while (true) {
               if (var21 < var20) {
                  int var22 = var19[var21];
                  if (var7) {
                     break;
                  }

                  short var27 = 4709;
                  long var31 = 9203306315284781372L ^ var2;
                  ByteBuffer var24 = var18.put((byte)(var22 >> 16));
                  var27 = 4243;
                  long var32 = 7426461616578927572L ^ var2;
                  ByteBuffer var25 = var24.put((byte)(var22 >> 8)).put((byte)var22);
                  var27 = 14609;
                  long var33 = 7945970301195301442L ^ var2;
                  var25.put((byte)(var22 >>> 24));
                  var21++;
                  if (!var7) {
                     continue;
                  }
               }

               var18.flip();
               if (var7) {
                  break label50;
               }

               var13[var17] = var18;
               break;
            }

            if (var17 + 1 < var12) {
               var11 = e(var11, var15, var16, var4, var14, (byte)var6);
               var15 = Math.max(1, var15 >> 1);
               var16 = Math.max(1, var16 >> 1);
            }

            var17++;
         }

         if (var7) {
            break;
         }
      }

      return new MountCouldNotLoadVehicle.Inner_t(var9, var10, var1, var13);
   }

   private static int[] e(int[] var0, int var1, int var2, long var3, boolean var5, byte var6) {
      long var7 = var3 << 8 | (long)var6 << 56 >>> 56;
      int var10 = Math.max(1, var1 >> 1);
      byte var9 = 0;
      int var11 = Math.max(1, var2 >> 1);
      int[] var12 = new int[var10 * var11];
      int var13 = 0;

      while (var13 < var11) {
         int var14 = Math.min(var2 - 1, var13 * 2);
         int var15 = Math.min(var2 - 1, var13 * 2 + 1);
         int var16 = 0;

         int var10000;
         label70: {
            while (true) {
               if (var16 < var10) {
                  int var17 = Math.min(var1 - 1, var16 * 2);
                  var10000 = var9;
                  if (var6 <= 0) {
                     break label70;
                  }

                  int var18 = Math.min(var1 - 1, var16 * 2 + 1);
                  if (var9 != 0) {
                     break;
                  }

                  label64: {
                     label79: {
                        int var19 = var0[var14 * var1 + var17];
                        var10000 = var9;
                        int var20 = var0[var14 * var1 + var18];
                        int var21 = var0[var15 * var1 + var17];
                        int var22 = var0[var15 * var1 + var18];
                        int var23 = (var19 >>> a(19849, 5068554049711940358L ^ var7))
                              + (var20 >>> a(19849, 5068554049711940358L ^ var7))
                              + (var21 >>> a(19849, 5068554049711940358L ^ var7))
                              + (var22 >>> a(19849, 5068554049711940358L ^ var7))
                              + 2
                           >> 2;
                        int var24 = (var19 >> a(4378, 2388473488704438159L ^ var7) & a(1847, 2850622151484664229L ^ var7))
                              + (var20 >> a(4378, 2388473488704438159L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + (var21 >> a(4378, 2388473488704438159L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + (var22 >> a(4378, 2388473488704438159L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + 2
                           >> 2;
                        int var25 = (var19 >> a(260, 4374826052004507547L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + (var20 >> a(260, 4374826052004507547L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + (var21 >> a(260, 4374826052004507547L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + (var22 >> a(260, 4374826052004507547L ^ var7) & a(4218, 2710348001808678652L ^ var7))
                              + 2
                           >> 2;
                        int var26 = (var19 & a(4218, 2710348001808678652L ^ var7))
                              + (var20 & a(4218, 2710348001808678652L ^ var7))
                              + (var21 & a(4218, 2710348001808678652L ^ var7))
                              + (var22 & a(4218, 2710348001808678652L ^ var7))
                              + 2
                           >> 2;
                        if (var3 > 0L) {
                           if (var9 != 0) {
                              break label79;
                           }

                           var10000 = ((var5) ? 1 : 0);
                        }

                        label57: {
                           label80: {
                              if (var3 > 0L) {
                                 if (var10000 == 0) {
                                    break label80;
                                 }

                                 var10000 = var24;
                              }

                              if (var6 < 0) {
                                 break label64;
                              }

                              float var27 = (float)var10000 / 127.5F - 1.0F;
                              if (var9 != 0) {
                                 break label79;
                              }

                              float var28 = (float)var25 / 127.5F - 1.0F;
                              float var29 = (float)var26 / 127.5F - 1.0F;
                              if (var3 < 1L) {
                                 break label57;
                              }

                              float var30 = (float)Math.sqrt((double)(var27 * var27 + var28 * var28 + var29 * var29));
                              if (var30 > 1.0E-4F) {
                                 var24 = Math.clamp((long)Math.round((var27 / var30 + 1.0F) * 127.5F), 0, a(4218, 2710348001808678652L ^ var7));
                                 var25 = Math.clamp((long)Math.round((var28 / var30 + 1.0F) * 127.5F), 0, a(4218, 2710348001808678652L ^ var7));
                                 var26 = Math.clamp((long)Math.round((var29 / var30 + 1.0F) * 127.5F), 0, a(4218, 2710348001808678652L ^ var7));
                              }
                           }

                           var12[var13 * var10 + var16] = var23 << a(19849, 5068554049711940358L ^ var7)
                              | var24 << a(4378, 2388473488704438159L ^ var7)
                              | var25 << a(260, 4374826052004507547L ^ var7)
                              | var26;
                        }

                        var16++;
                     }

                     var10000 = var9;
                  }

                  if (var10000 == 0) {
                     continue;
                  }
               }

               if (var3 >= 0L) {
                  var13++;
               }
               break;
            }

            var10000 = var9;
         }

         if (var10000 != 0) {
            break;
         }
      }

      return var12;
   }
   static {
      String[] var13 = new String[48];
      int var11 = 0;
      String var10 = "Ùk\u0014\u009f>\u0007ßX Ø\u008eSd\u0012\u0012ÐrÖíé\u000b¤¬\u0013\u0003)®ÿ]l^\u009dMãþ¾W\b\u009b°\u0000\u0082½\u0005#¹¡\u0083¡\u0002óF\u0005\fâ(wN\u0004èÀ¢,\ftb}Æ¾4éÆ\u0006Ý·\u0099\fö£~\u0087\u0091i¾L\f\u0084þ»\u0006\\(x\u008f\u0016\u0002\u0005\u001eÏÈ\tµ\u0004U½o\u0003\u0005Æ2 \u00119\u0005fEôQ.\u0002\u008c\u0088\u0002,\u009d\u0005±\u0086\bG«\tÅ?}Ó$ïG&Ú\u0003\u009f\u00036\u0007¿\b¦×\\îi\u0004w\u0011\u000b\u000e\u0004ËÁU\f\u0004uö±4\u000f:ÞDÐ}3¦ÔkJLKùkà\u0005cé×\u009c¶\u0012iú\u008báé\r\u0098\u0013Ï³ã]#ô8ß°Æ\u0004JZ\u008fu\u0006\u001fÿéW¢;\u0006ßrn\u001b\"é\u0006ö¾~$\u0091\u001d\u0002ßJ\bU-h\u008ez\u0097ò\u0082\u0005ÍËõì¢\b\u0001\u0016ÓHléNæ\u0003æ8/\r@³ÙÙ\u000fz\u0014\u009diläl\u008a\u0002°U\u0005VM2þ{\u0004½\u0085Ê\u0095\u0004×d\u0007\u0098\u0003\u000e÷Ì\u0004Ë\u009c`¯\b\u001dØr´z×º(\bmy^\u008eÊly1\u0016ØäÓ¾\u0001\u008b\u0004Wá$,$å\u0014$¿^\u0012ä,*Ò\u0005ÞÕ`\u001b@\u0004Ö7ÌÛ";
      int var12 = "Ùk\u0014\u009f>\u0007ßX Ø\u008eSd\u0012\u0012ÐrÖíé\u000b¤¬\u0013\u0003)®ÿ]l^\u009dMãþ¾W\b\u009b°\u0000\u0082½\u0005#¹¡\u0083¡\u0002óF\u0005\fâ(wN\u0004èÀ¢,\ftb}Æ¾4éÆ\u0006Ý·\u0099\fö£~\u0087\u0091i¾L\f\u0084þ»\u0006\\(x\u008f\u0016\u0002\u0005\u001eÏÈ\tµ\u0004U½o\u0003\u0005Æ2 \u00119\u0005fEôQ.\u0002\u008c\u0088\u0002,\u009d\u0005±\u0086\bG«\tÅ?}Ó$ïG&Ú\u0003\u009f\u00036\u0007¿\b¦×\\îi\u0004w\u0011\u000b\u000e\u0004ËÁU\f\u0004uö±4\u000f:ÞDÐ}3¦ÔkJLKùkà\u0005cé×\u009c¶\u0012iú\u008báé\r\u0098\u0013Ï³ã]#ô8ß°Æ\u0004JZ\u008fu\u0006\u001fÿéW¢;\u0006ßrn\u001b\"é\u0006ö¾~$\u0091\u001d\u0002ßJ\bU-h\u008ez\u0097ò\u0082\u0005ÍËõì¢\b\u0001\u0016ÓHléNæ\u0003æ8/\r@³ÙÙ\u000fz\u0014\u009diläl\u008a\u0002°U\u0005VM2þ{\u0004½\u0085Ê\u0095\u0004×d\u0007\u0098\u0003\u000e÷Ì\u0004Ë\u009c`¯\b\u001dØr´z×º(\bmy^\u008eÊly1\u0016ØäÓ¾\u0001\u008b\u0004Wá$,$å\u0014$¿^\u0012ä,*Ò\u0005ÞÕ`\u001b@\u0004Ö7ÌÛ"
         .length();
      char var9 = 23;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var85;
            label65: {
               char[] var47 = var10000.toCharArray();
               int var10003 = var47.length;
               int var14 = 0;
               var85 = var47;
               int _vf_len_1 = var10003;
               char[] var95;
               int var10004;
               if (var10003 <= 1) {
                  var95 = var47;
                  var10004 = var14;
               } else {
                  var85 = var47;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var95 = var47;
                  var10004 = var14;
               }

               while (true) {
                  var95[var10004] = (char)(var95[var10004] ^ switch (var14 % 7) {
                     case 0 -> 16;
                     case 1 -> 106;
                     case 2 -> 115;
                     case 3 -> 81;
                     case 4 -> 109;
                     case 5 -> 31;
                     default -> 51;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var95 = var85;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var95 = var85;
                     var10004 = var14;
                  }
               }
            }

            String var102 = new String(var85).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var102;
                  if ((var17 += var9) >= var12) {
                     b = var13;
                     t = new String[48];
                     long var0 = 138608947283635L;
                     long[] var6 = new long[36];
                     int var3 = 0;
                     String var4 = "º\u001cpró¹±\u0013Ú\u008fX5aãEÕ|\u001al0\u007f¬\\dÛµ\t»¥c\u0000\u00914\u00adÑíD\u00ad\u0013û:aµ/\u0091\u0016\u0084¹j»\u008fç\u008bq\u0091\töÒ QB\u0099ÕñM´ÿ&\t2×\r§þ \u0093\u009aq<<w±\u0003bñ»\u0017µ\u0097\u0002'ì\u0004&JýÁ\u008eaõ\u0004Uº\u007fú#X\u0085D!NæX¤hÐ?.}\u0096ã\u008dïv\"@á\u0080\u0004}G[ÕÉ\u0084¢ùõ «#÷Ñ»¬{\u0080\u009c\u0010\u008a(ye\u0086%ù\u009bD{6y·4Àè¿\u0086>ÁèÝ\u008c-mßú\n\u0014Çn\r\u007f\u0015ß§Ë×34y\u0092g\u001e¬}4è\u009b\u0093ù\u0097\u000f\u0003\u008d`\u001d \u001a\"èl|\u0087\u001bsÚ\ní\u0088Õ\"íÆ$!vÞÁ~Úþ\u0094\u0095þ\u0015À\u0002\t\u0082k¹Ù\u000fAÊ6\u0085C±(O\f\u0097d\u0019û\u009b>\u009a9Í'\u0001êð7¾'é\u001d]`";
                     int var5 = "º\u001cpró¹±\u0013Ú\u008fX5aãEÕ|\u001al0\u007f¬\\dÛµ\t»¥c\u0000\u00914\u00adÑíD\u00ad\u0013û:aµ/\u0091\u0016\u0084¹j»\u008fç\u008bq\u0091\töÒ QB\u0099ÕñM´ÿ&\t2×\r§þ \u0093\u009aq<<w±\u0003bñ»\u0017µ\u0097\u0002'ì\u0004&JýÁ\u008eaõ\u0004Uº\u007fú#X\u0085D!NæX¤hÐ?.}\u0096ã\u008dïv\"@á\u0080\u0004}G[ÕÉ\u0084¢ùõ «#÷Ñ»¬{\u0080\u009c\u0010\u008a(ye\u0086%ù\u009bD{6y·4Àè¿\u0086>ÁèÝ\u008c-mßú\n\u0014Çn\r\u007f\u0015ß§Ë×34y\u0092g\u001e¬}4è\u009b\u0093ù\u0097\u000f\u0003\u008d`\u001d \u001a\"èl|\u0087\u001bsÚ\ní\u0088Õ\"íÆ$!vÞÁ~Úþ\u0094\u0095þ\u0015À\u0002\t\u0082k¹Ù\u000fAÊ6\u0085C±(O\f\u0097d\u0019û\u009b>\u009a9Í'\u0001êð7¾'é\u001d]`"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var54 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var54, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var54 = var3++;
                        long var91 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var103 = -1;

                        while (true) {
                           long var106 = var91 ^ var0;
                           switch (var103) {
                              case 0:
                                 var19[var54] = var106;
                                 if (var2 >= var5) {
                                    C = var6;
                                    G = new Integer[36];
                                    short var20 = 32246;
                                    u = 4;
                                    short var21 = 23693;
                                    s = 24;
                                    short var22 = 30806;
                                    j = 9;
                                    short var23 = 9073;
                                    R = 8;
                                    short var24 = 18818;
                                    U = 14;
                                    short var25 = 21625;
                                    A = 6;
                                    short var26 = 16202;
                                    l = 5;
                                    short var27 = 1016;
                                    F = 16;
                                    short var28 = 27189;
                                    Y = 28;
                                    short var29 = 1370;
                                    m = 10;
                                    short var30 = 22158;
                                    Z = 2;
                                    short var31 = 22158;
                                    H = 2;
                                    short var32 = 17736;
                                    W = 13;
                                    short var33 = 21625;
                                    v = 6;
                                    short var34 = 5322;
                                    i = 15;
                                    short var35 = 32246;
                                    p = 4;
                                    short var36 = 21203;
                                    g = 3;
                                    short var37 = 1568;
                                    e = 7;
                                    short var38 = 1568;
                                    w = 7;
                                    short var39 = 9073;
                                    J = 8;
                                    short var40 = 18082;
                                    n = 12;
                                    short var41 = 21203;
                                    O = 3;
                                    short var42 = 16202;
                                    c = 5;
                                    short var43 = 22158;
                                    T = 2;
                                    short var44 = 1997;
                                    E = 11;
                                    short var45 = 30806;
                                    r = 9;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var54] = var106;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "ßÞü¸?ª\\ÉC\u001bzñ\u0019\u0095ép";
                                 var5 = "ßÞü¸?ª\\ÉC\u001bzñ\u0019\u0095ép".length();
                                 var2 = 0;
                           }

                           int var56 = var2;
                           var2 += 8;
                           var7 = var4.substring(var56, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var54 = var3++;
                           var91 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var103 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var102;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u0019ìÐ\u0017\u0000\fO\u009d¸n\u0004\\É§\r";
                  var12 = "\u0019ìÐ\u0017\u0000\fO\u009d¸n\u0004\\É§\r".length();
                  var9 = '\n';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 22709) & 65535;
      if (t[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 24;
            case 1 -> 106;
            case 2 -> 198;
            case 3 -> 40;
            case 4 -> 213;
            case 5 -> 168;
            case 6 -> 181;
            case 7 -> 107;
            case 8 -> 105;
            case 9 -> 78;
            case 10 -> 69;
            case 11 -> 162;
            case 12 -> 65;
            case 13 -> 152;
            case 14 -> 212;
            case 15 -> 28;
            case 16 -> 25;
            case 17 -> 237;
            case 18 -> 255;
            case 19 -> 158;
            case 20 -> 220;
            case 21 -> 172;
            case 22 -> 132;
            case 23 -> 86;
            case 24 -> 217;
            case 25 -> 203;
            case 26 -> 14;
            case 27 -> 84;
            case 28 -> 219;
            case 29 -> 55;
            case 30 -> 207;
            case 31 -> 15;
            case 32 -> 58;
            case 33 -> 31;
            case 34 -> 236;
            case 35 -> 192;
            case 36 -> 117;
            case 37 -> 53;
            case 38 -> 42;
            case 39 -> 231;
            case 40 -> 68;
            case 41 -> 109;
            case 42 -> 34;
            case 43 -> 120;
            case 44 -> 97;
            case 45 -> 83;
            case 46 -> 54;
            case 47 -> 108;
            case 48 -> 235;
            case 49 -> 228;
            case 50 -> 200;
            case 51 -> 75;
            case 52 -> 210;
            case 53 -> 193;
            case 54 -> 88;
            case 55 -> 159;
            case 56 -> 227;
            case 57 -> 141;
            case 58 -> 129;
            case 59 -> 8;
            case 60 -> 87;
            case 61 -> 19;
            case 62 -> 1;
            case 63 -> 37;
            case 64 -> 147;
            case 65 -> 247;
            case 66 -> 139;
            case 67 -> 214;
            case 68 -> 164;
            case 69 -> 71;
            case 70 -> 94;
            case 71 -> 186;
            case 72 -> 45;
            case 73 -> 153;
            case 74 -> 150;
            case 75 -> 163;
            case 76 -> 26;
            case 77 -> 218;
            case 78 -> 136;
            case 79 -> 62;
            case 80 -> 187;
            case 81 -> 154;
            case 82 -> 126;
            case 83 -> 250;
            case 84 -> 221;
            case 85 -> 23;
            case 86 -> 240;
            case 87 -> 197;
            case 88 -> 103;
            case 89 -> 72;
            case 90 -> 11;
            case 91 -> 4;
            case 92 -> 149;
            case 93 -> 113;
            case 94 -> 82;
            case 95 -> 143;
            case 96 -> 243;
            case 97 -> 223;
            case 98 -> 254;
            case 99 -> 233;
            case 100 -> 161;
            case 101 -> 32;
            case 102 -> 253;
            case 103 -> 64;
            case 104 -> 174;
            case 105 -> 21;
            case 106 -> 234;
            case 107 -> 12;
            case 108 -> 241;
            case 109 -> 114;
            case 110 -> 16;
            case 111 -> 222;
            case 112 -> 89;
            case 113 -> 232;
            case 114 -> 92;
            case 115 -> 135;
            case 116 -> 30;
            case 117 -> 0;
            case 118 -> 93;
            case 119 -> 190;
            case 120 -> 35;
            case 121 -> 123;
            case 122 -> 98;
            case 123 -> 85;
            case 124 -> 146;
            case 125 -> 128;
            case 126 -> 226;
            case 127 -> 145;
            case 128 -> 157;
            case 129 -> 101;
            case 130 -> 170;
            case 131 -> 99;
            case 132 -> 191;
            case 133 -> 208;
            case 134 -> 215;
            case 135 -> 115;
            case 136 -> 127;
            case 137 -> 91;
            case 138 -> 57;
            case 139 -> 195;
            case 140 -> 10;
            case 141 -> 216;
            case 142 -> 39;
            case 143 -> 111;
            case 144 -> 80;
            case 145 -> 188;
            case 146 -> 38;
            case 147 -> 173;
            case 148 -> 76;
            case 149 -> 122;
            case 150 -> 142;
            case 151 -> 90;
            case 152 -> 48;
            case 153 -> 73;
            case 154 -> 125;
            case 155 -> 60;
            case 156 -> 148;
            case 157 -> 169;
            case 158 -> 131;
            case 159 -> 156;
            case 160 -> 61;
            case 161 -> 140;
            case 162 -> 44;
            case 163 -> 166;
            case 164 -> 137;
            case 165 -> 22;
            case 166 -> 178;
            case 167 -> 165;
            case 168 -> 175;
            case 169 -> 9;
            case 170 -> 79;
            case 171 -> 5;
            case 172 -> 130;
            case 173 -> 36;
            case 174 -> 29;
            case 175 -> 47;
            case 176 -> 20;
            case 177 -> 133;
            case 178 -> 209;
            case 179 -> 112;
            case 180 -> 95;
            case 181 -> 225;
            case 182 -> 7;
            case 183 -> 96;
            case 184 -> 3;
            case 185 -> 49;
            case 186 -> 119;
            case 187 -> 160;
            case 188 -> 138;
            case 189 -> 2;
            case 190 -> 176;
            case 191 -> 251;
            case 192 -> 211;
            case 193 -> 194;
            case 194 -> 67;
            case 195 -> 183;
            case 196 -> 242;
            case 197 -> 102;
            case 198 -> 244;
            case 199 -> 50;
            case 200 -> 116;
            case 201 -> 144;
            case 202 -> 252;
            case 203 -> 118;
            case 204 -> 239;
            case 205 -> 238;
            case 206 -> 100;
            case 207 -> 6;
            case 208 -> 229;
            case 209 -> 155;
            case 210 -> 41;
            case 211 -> 104;
            case 212 -> 205;
            case 213 -> 17;
            case 214 -> 199;
            case 215 -> 151;
            case 216 -> 189;
            case 217 -> 121;
            case 218 -> 171;
            case 219 -> 81;
            case 220 -> 224;
            case 221 -> 248;
            case 222 -> 206;
            case 223 -> 185;
            case 224 -> 201;
            case 225 -> 204;
            case 226 -> 182;
            case 227 -> 184;
            case 228 -> 124;
            case 229 -> 13;
            case 230 -> 167;
            case 231 -> 230;
            case 232 -> 110;
            case 233 -> 77;
            case 234 -> 63;
            case 235 -> 180;
            case 236 -> 66;
            case 237 -> 33;
            case 238 -> 52;
            case 239 -> 56;
            case 240 -> 74;
            case 241 -> 245;
            case 242 -> 27;
            case 243 -> 177;
            case 244 -> 179;
            case 245 -> 202;
            case 246 -> 249;
            case 247 -> 59;
            case 248 -> 70;
            case 249 -> 51;
            case 250 -> 18;
            case 251 -> 46;
            case 252 -> 246;
            case 253 -> 196;
            case 254 -> 43;
            default -> 134;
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

         t[var3] = new String(var4).intern();
      }

      return t[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17865;
      if (G[var3] == null) {
         G[var3] = (int)(C[var3] ^ var1);
      }

      return G[var3];
   }

   public static record Inner_b(
      String E, int i, float[] g, float K, float N, float A, float[] t, float X, int L, float z, float J, float C, int T, int B, int f, int G
   ) {
      public String name() {
         return this.E;
      }

      public int cls() {
         return this.i;
      }

      public float[] base() {
         return this.g;
      }

      public float metal() {
         return this.K;
      }

      public float rough() {
         return this.N;
      }

      public float coat() {
         return this.A;
      }

      public float[] emissive() {
         return this.t;
      }

      public float gain() {
         return this.X;
      }

      public int alpha() {
         return this.L;
      }

      public float cutoff() {
         return this.z;
      }

      public float normalScale() {
         return this.J;
      }

      public float tint() {
         return this.C;
      }

      public int texBase() {
         return this.T;
      }

      public int texMr() {
         return this.B;
      }

      public int texNormal() {
         return this.f;
      }

      public int texEmissive() {
         return this.G;
      }
   }

   public static record Inner_g(int d, int F, int k, int i, int h, int n) {
      public int material() {
         return this.d;
      }

      public int part() {
         return this.F;
      }

      public int baseVertex() {
         return this.k;
      }

      public int vertexCount() {
         return this.i;
      }

      public int firstIndex() {
         return this.h;
      }

      public int indexCount() {
         return this.n;
      }
   }

   public static final class Inner_t {
      public final int r;
      public final int A;
      public final String Y;
      public ByteBuffer[] O;

      Inner_t(int var1, int var2, String var3, ByteBuffer[] var4) {
         this.r = var1;
         this.A = var2;
         this.Y = var3;
         this.O = var4;
      }
   }
}
