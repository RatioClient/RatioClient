package net.badlion.a;
import mc.*;

public class gC {
   private double x;
   private double y;
   private double width;
   private double height;
   private boolean sN;

   public gC(f var1) {
      this(var1.getX(), var1.getY(), var1.getWidth(), var1.getHeight());
   }

   public gC(double var1, double var3, double var5, double var7) {
      this(var1, var3, var5, var7, false);
   }

   public gC(double var1, double var3, double var5, double var7, boolean var9) {
      this.x = var1;
      this.y = var3;
      this.width = var5;
      this.height = var7;
      this.sN = var9;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getWidth() {
      return this.width;
   }

   public double getHeight() {
      return this.height;
   }

   public boolean nb() {
      return this.sN;
   }
}
