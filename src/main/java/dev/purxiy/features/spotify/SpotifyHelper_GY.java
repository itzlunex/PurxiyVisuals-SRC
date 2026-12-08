package dev.purxiy.features.spotify;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

final class SpotifyHelper_GY<S> {
   final List<SpotifyHelper_GY.Inner_h<S>> h = new ArrayList<>();
   private int J;
   @Nullable
   private SpotifyInstrumental.Inner_m<?> f;
   private int i;
   private float S;

   void update(SpotifyInstrumental<?> var1, double var2, boolean var4, SpotifyHelper_GY.Inner_i<S> var5) {
      boolean var16 = false;
      long var6 = 128392513063360L;
      long var8 = var6 ^ 57094780861591L;
      float var10 = var1.clock();
      SpotifyInstrumental.Inner_m var11 = var4 ? var1.front() : null;
      if (var11 != null && var11.C && var11.t.k == SpotifyInstrumental.Inner_a.G && !var11.U) {
         SpotifyInstrumental.Inner_n var12 = var11.t;
         if (var11 != this.f) {
            this.f = var11;
            this.i = 0;
         }

         int var13 = this.i;

         while (var13 < var12.o.length && var2 >= (double)(var12.F[var13] - var12.j)) {
            var13++;
         }

         for (this.i = Math.max(this.i, var13 - 2); this.i < var13; this.i++) {
            SpotifyHelper_GY.Inner_h var14 = new SpotifyHelper_GY.Inner_h(var12, this.i, this.J++, var10);

            for (SpotifyHelper_GY.Inner_h _f_var16 : this.h) {
               if (!_f_var16.leaving() && _f_var16.M == var14.M) {
                  _f_var16.e = var10;
               }
            }

            var14.Y = var5.place(var14, this.h);
            this.h.add(var14);
         }
      }

      float var17 = 1.0F - (float)Math.exp((double)(-7.0F * Math.max(0.0F, var10 - this.S)));
      this.S = var10;
      SpotifyHelper_GY.Inner_h var18 = null;

      for (int var19 = this.h.size() - 1; var19 >= 0; var19--) {
         SpotifyHelper_GY.Inner_h var20 = this.h.get(var19);
         if (var20.leaving() || var20.Y != null && this.N(var1, var8, var20.W)) {
            if (!var20.leaving() && !var5.keeps(var20)) {
               var20.e = var10;
               var20.z = true;
            }
         } else {
            var20.e = var10;
         }

         if (var20.leaving() && var10 - var20.e > SpotifyISO88591.breakTime(var20)) {
            this.h.remove(var19);
         } else {
            boolean var21 = !var20.leaving() && var18 == null;
            if (var21) {
               var18 = var20;
            }

            var20.V = var20.V + ((float)(var21 ? 1 : 0) - var20.V) * var17;
         }
      }
   }

   void leaveAll(float var1) {
      boolean var3 = false;
      for (SpotifyHelper_GY.Inner_h _f_var3 : this.h) {
         if (!_f_var3.leaving()) {
            _f_var3.e = var1;
         }
      }
   }

   void clear() {
      this.h.clear();
      this.f = null;
   }

   private boolean N(SpotifyInstrumental var1, long var2, SpotifyInstrumental.Inner_n var4) {
      Iterator var6 = var1.X.iterator();
      boolean var5 = false;

      while (var6.hasNext()) {
         boolean var8;
         label46: {
            label55: {
               SpotifyInstrumental.Inner_m var7 = (SpotifyInstrumental.Inner_m)var6.next();
               SpotifyInstrumental.Inner_m var10000 = var7;
               boolean var10001 = var5;
               if (var2 >= 1L) {
                  if (!var5) {
                     if (var7.t != var4) {
                        break label55;
                     }

                     var10000 = var7;
                  }

                  var10001 = var5;
               }

               if (!var10001) {
                  var8 = var10000.leaving();
                  if (var2 <= 1L) {
                     break label46;
                  }

                  if (var8) {
                     break label55;
                  }

                  var10000 = var7;
               }

               if (var5) {
                  return var10000.U;
               }

               if (!var10000.U) {
                  return true;
               }
            }

            var8 = var5;
         }

         if (var8) {
            break;
         }
      }

      return false;
   }

   static final class Inner_h<S> {
      final SpotifyInstrumental.Inner_n W;
      final int g;
      final int M;
      final int F;
      final float P;
      float e = Float.NaN;
      boolean z;
      float V = 1.0F;
      @Nullable
      S Y;
      @Nullable
      private String[] A;
      private float[] k = new float[0];
      private float J;
      private float E;

      Inner_h(SpotifyInstrumental.Inner_n var1, int var2, int var3, float var4) {
         this.W = var1;
         this.g = var2;
         this.F = var3;
         this.M = (var2 & 1) == 0 ? -1 : 1;
         this.P = var4;
      }

      boolean leaving() {
         return !Float.isNaN(this.e);
      }

      String text() {
         return this.W.o[this.g];
      }

      float width() {
         return this.W.W[this.g];
      }

      String[] letters() {
         long var1 = 97942396084253L;
         long var3 = var1 ^ 19610058588283L;
         this.O(var3);
         return this.A;
      }

      float letterX(int var1) {
         long var2 = 89013063467912L;
         long var4 = var2 ^ 26606637605870L;
         this.O(var4);
         return this.k[var1];
      }

      float inkBelow() {
         long var1 = 25026093692889L;
         long var3 = var1 ^ 103375438157759L;
         this.O(var3);
         return this.J;
      }

      float inkAbove() {
         long var1 = 124896681094190L;
         long var3 = var1 ^ 63023970962504L;
         this.O(var3);
         return this.E;
      }

      private void O(long var1) {
         float var15 = 0.0F;
         boolean var3 = false;
         if (this.A == null) {
            String var4 = this.text();
            ArrayList var5 = new ArrayList();
            int var6 = 0;

            while (var6 < var4.length()) {
               int var7 = var6 + Character.charCount(var4.codePointAt(var6));
               if (var1 >= 0L) {
                  var5.add(var4.substring(var6, var7));
               }

               var6 = var7;
               if (false) {
                  break;
               }
            }

            this.A = (String[])var5.toArray(new String[0]);
            if (var1 >= 1L) {
               this.k = new float[this.A.length];
            }

            StringBuilder var10 = new StringBuilder();
            int var11 = 0;

            while (var11 < this.A.length) {
               String var8 = this.A[var11];
               dev.purxiy.gfx.font.FontResource var10000 = SpotifyInstrumental.T;
               String var10001 = String.valueOf(var10);
               if (var1 >= 1L) {
                  var10001 = var10001 + var8;
               }

               float var9 = var10000.measure(var10001, 64.0F, 0.0F);
               this.k[var11] = var9 - SpotifyInstrumental.T.measure(var8, 64.0F, 0.0F);
               var10.append(var8);
               var11++;
               if (false) {
                  break;
               }
            }

            float[] var12 = SpotifyInstrumental.T.inkExtent(var4);
            SpotifyHelper_GY.Inner_h var13 = this;
            float[] var14 = var12;
            if (var1 > 0L) {
               this.J = var12[0];
               var13 = this;
               var14 = var12;
            }

            label37: {
               if (var1 > 0L) {
                  if (!(var14[1] > 0.0F)) {
                     var15 = SpotifyInstrumental.T.capHeight;
                     break label37;
                  }

                  var14 = var12;
               }

               var15 = var14[1];
            }

            var13.E = var15;
         }
      }
   }

   interface Inner_i<S> {
      @Nullable
      S place(SpotifyHelper_GY.Inner_h<S> var1, List<SpotifyHelper_GY.Inner_h<S>> var2);

      boolean keeps(SpotifyHelper_GY.Inner_h<S> var1);
   }
}
