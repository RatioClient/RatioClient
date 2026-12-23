package net.badlion.a;
import mc.*;

public class awj {
   private int x;
   private int z;

   public awj() {
   }

   public awj(int var1, int var2) {
      this.bG(var1, var2);
   }

   public awj bG(int var1, int var2) {
      this.x = var1;
      this.z = var2;
      return this;
   }

   public boolean J(int var1, int var2, int var3, int var4) {
      int var5 = this.x;
      int var6 = this.z;
      int var7 = this.x + 16;
      int var8 = this.z + 16;
      return var5 <= var3 && var6 <= var4 && var1 <= var7 && var2 <= var8;
   }

   public int getX() {
      return this.x;
   }

   public int getZ() {
      return this.z;
   }

   public int auM() {
      return this.x * 16;
   }

   public int auN() {
      return this.z * 16;
   }

   public int bjU() {
      return this.auM() << 4;
   }

   public int bjV() {
      return this.auN() << 4;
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
      } else if (!(var1 instanceof awj)) {
         return false;
      } else {
         awj var2 = (awj)var1;
         return this.x == var2.x && this.z == var2.z;
      }
   }

   public static awj b(WT var0) {
      return bH(var0.aNq, var0.aNr);
   }

   public static awj bH(int var0, int var1) {
      return new awj(var0 / 16, var1 / 16);
   }
}
