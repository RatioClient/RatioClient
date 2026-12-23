package com.mlomb.freetypejni;
import mc.*;


public class Kerning {
   private final int x;
   private final int y;

   public Kerning(int var1, int var2) {
      this.x = var1;
      this.y = var2;
   }

   public int getHorizontalKerning() {
      return this.x;
   }

   public int getVerticalKerning() {
      return this.y;
   }

   @Override
   public String toString() {
      return "Kerning(" + this.x + ", " + this.y + ")";
   }
}
