package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import org.joml.Vector3dc;

public class adV {
   private final int x;
   private final int z;

   public adV(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }

   public static adV bg(int var0, int var1) {
      return new adV(var0 / 4, var1 / 4);
   }

   public static adV bh(int var0, int var1) {
      return new adV(Math.floorDiv(var0, 64), Math.floorDiv(var1, 64));
   }

   public static adV b(DataInputStream var0) {
      return new adV(var0.readInt(), var0.readInt());
   }

   public void write(DataOutputStream var1) {
      var1.writeInt(this.x);
      var1.writeInt(this.z);
   }

   public int auM() {
      return this.x * 4;
   }

   public int auN() {
      return this.z * 4;
   }

   public int auO() {
      return this.x * 16 * 4;
   }

   public int auP() {
      return this.z * 16 * 4;
   }

   public int auQ() {
      return (this.x + 1) * 16 * 4 - 1;
   }

   public int auR() {
      return (this.z + 1) * 16 * 4 - 1;
   }

   public long asLong() {
      return this.x & 4294967295L | (this.z & 4294967295L) << 32;
   }

   @Override
   public int hashCode() {
      int var1 = 1664525 * this.x + 1013904223;
      int var2 = 1664525 * (this.z ^ -559038737) + 1013904223;
      return var1 ^ var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof adV)) {
         return false;
      } else {
         adV var2 = (adV)var1;
         return this.x == var2.x && this.z == var2.z;
      }
   }

   public double auS() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return Double.MAX_VALUE;
      } else {
         double var2 = var1.lO() - this.auO() - 32.0;
         double var4 = Math.max(0.0, Math.abs(var1.lP() - 150.0) - 170.0);
         double var6 = var1.lQ() - this.auP() - 32.0;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }
   }

   public double c(Vector3dc var1) {
      double var2 = var1.x() - this.auO() - 32.0;
      double var4 = var1.z() - this.auP() - 32.0;
      return var2 * var2 + var4 * var4;
   }

   public adV es(int var1) {
      return new adV(this.x / var1, this.z / var1);
   }

   public int auT() {
      return this.x;
   }

   public int auU() {
      return this.z;
   }

   public double a(adV var1) {
      return Math.pow(var1.auO() - this.auO(), 2.0) + Math.pow(var1.auP() - this.auP(), 2.0);
   }
}
