package net.badlion.a;
import mc.*;

import java.util.BitSet;

public class aet {
   public static final byte aYQ = -16;
   private final Yh[] aYR;
   private final adV aXz;
   private final BitSet aYS = new BitSet();
   private final byte[] aYT;
   private final Xx aYU = db.minecraft.Vr().U(0, 0, 0);

   public aet(Yh[] var1, adV var2) {
      this.aYR = var1;
      this.aXz = var2;
      this.aYT = new byte[var1.length * 16 * 16 * 382 - -68];
   }

   public void avc() {
      this.avd();
      this.ave();
   }

   private void avd() {
      for (int var1 = 382; var1 > -68; var1--) {
         for (int var2 = 0; var2 < 64; var2++) {
            for (int var3 = 0; var3 < 64; var3++) {
               XX var4 = this.X(var2, var1, var3);
               if (var4.ams()) {
                  int var5 = this.u(var2, var1, var3);
                  this.aYS.set(var5);
               }
            }
         }
      }
   }

   private void ave() {
      for (int var1 = 382; var1 > -68; var1--) {
         for (int var2 = 0; var2 < 64; var2++) {
            for (int var3 = 0; var3 < 64; var3++) {
               int var4 = this.Y(var2, var1, var3);
               if (var4 > 0) {
                  this.b(var2, var1, var3, var4, true);
               }
            }
         }
      }
   }

   private void b(int var1, int var2, int var3, int var4, boolean var5) {
      int var6 = this.u(var1, var2, var3);
      boolean var7 = this.aYS.get(var6);
      if (!var7 || var5) {
         if (!var7) {
            byte var8 = this.aYT[var6];
            byte var9 = (byte)(var8 & 15);
            if (var4 <= var9) {
               return;
            }

            this.aYT[var6] = (byte)(var8 & 240 | var4);
         }

         if (var4 != 1) {
            if (var1 < 63) {
               this.b(var1 + 1, var2, var3, var4 - 1, false);
            }

            if (var1 > 0) {
               this.b(var1 - 1, var2, var3, var4 - 1, false);
            }

            if (var2 < 381) {
               this.b(var1, var2 + 1, var3, var4 - 1, false);
            }

            if (var2 > -68) {
               this.b(var1, var2 - 1, var3, var4 - 1, false);
            }

            if (var3 < 63) {
               this.b(var1, var2, var3 + 1, var4 - 1, false);
            }

            if (var3 > 0) {
               this.b(var1, var2, var3 - 1, var4 - 1, false);
            }
         }
      }
   }

   private XX X(int var1, int var2, int var3) {
      int var4 = var1 / 16;
      int var5 = var3 / 16;
      int var6 = var4 * 4 + var5;
      Yh var7 = this.aYR[var6];
      return var7.k(this.aYU.N(var1 % 16, var2, var3 % 16));
   }

   private int Y(int var1, int var2, int var3) {
      int var4 = var1 / 16;
      int var5 = var3 / 16;
      int var6 = var4 * 4 + var5;
      Yh var7 = this.aYR[var6];
      return var7.r(this.aYU.N(var1 % 16, var2, var3 % 16));
   }

   public byte Z(int var1, int var2, int var3) {
      var1 -= this.aXz.auO();
      var3 -= this.aXz.auP();
      int var4 = this.u(var1, var2, var3);
      return this.aYS.get(var4) ? -16 : (byte)(this.aYT[var4] | -16);
   }

   private int u(int var1, int var2, int var3) {
      int var4 = var1 & (1 << 4 + adT.aXg) - 1;
      int var5 = XG.O(var2, -68, 382);
      int var6 = var3 & (1 << 4 + adT.aXg) - 1;
      return (var5 - -68 << 8 + (adT.aXg << 1)) + (var4 << 4 + adT.aXg) + var6;
   }
}
