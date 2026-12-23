package net.badlion.a;
import mc.*;

public final class PM implements Comparable<PM> {
   private final int x;
   private final int y;
   private final int width;
   private final int height;

   public PM(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public int getX() {
      return this.x;
   }

   public int getY() {
      return this.y;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public float cs(int var1) {
      return this.e(var1, 0.0F);
   }

   public float ct(int var1) {
      return this.f(var1, 0.0F);
   }

   public float cu(int var1) {
      return this.g(var1, 0.0F);
   }

   public float cv(int var1) {
      return this.h(var1, 0.0F);
   }

   public float e(int var1, float var2) {
      float var3 = 1.0F / var1;
      return (this.x + var2) * var3;
   }

   public float f(int var1, float var2) {
      float var3 = 1.0F / var1;
      return (this.y + var2) * var3;
   }

   public float g(int var1, float var2) {
      float var3 = 1.0F / var1;
      return (this.x + this.width - var2) * var3;
   }

   public float h(int var1, float var2) {
      float var3 = 1.0F / var1;
      return (this.y + this.height - var2) * var3;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PM var2 = (PM)var1;
         return this.x == var2.x && this.y == var2.y && this.width == var2.width && this.height == var2.height;
      } else {
         return false;
      }
   }

   public int b(PM var1) {
      int var2 = Math.min(this.width, this.height) - Math.min(var1.width, var1.height);
      return var2 != 0 ? var2 : Math.max(this.width, this.height) - Math.max(var1.width, var1.height);
   }

   @Override
   public String toString() {
      return "SpriteRegion{x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + '}';
   }
}
