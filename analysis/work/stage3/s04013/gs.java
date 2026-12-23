package net.badlion.a;
import mc.*;

public class gs {
   private double sg;
   private double sh;
   private double si;
   private double sj;
   private double sk;
   private double sl;

   public gs(double var1, double var3, double var5, double var7) {
      this.sg = var1;
      this.si = var3;
      this.sh = var1 + var5;
      this.sj = var3 + var7;
      this.sl = var1 + var5 / 2.0;
      this.sk = var3 + var7 / 2.0;
   }

   public gs(f var1) {
      this.sg = var1.getX();
      this.si = var1.getY();
      this.sh = var1.getX() + var1.getWidth();
      this.sj = var1.getY() + var1.getHeight();
      this.sl = var1.getX() + var1.getWidth() / 2.0;
      this.sk = var1.getY() + var1.getHeight() / 2.0;
   }

   public boolean a(gs var1) {
      double var2 = this.sh - this.sg;
      double var4 = this.sj - this.si;
      double var6 = var1.sh - var1.sg;
      double var8 = var1.sj - var1.si;
      if (!(var6 <= 0.0) && !(var8 <= 0.0) && !(var2 <= 0.0) && !(var4 <= 0.0)) {
         double var10 = this.sg;
         double var12 = this.si;
         double var14 = var1.sg;
         double var16 = var1.si;
         var6 += var14;
         var8 += var16;
         var2 += var10;
         var4 += var12;
         return (var6 < var14 || var6 > var10) && (var8 < var16 || var8 > var12) && (var2 < var10 || var2 > var14) && (var4 < var12 || var4 > var16);
      } else {
         return false;
      }
   }

   public double mF() {
      return this.sj;
   }

   public double mG() {
      return this.sg;
   }

   public double mH() {
      return this.si;
   }

   public double mI() {
      return this.sh;
   }

   public double getCenterX() {
      return this.sl;
   }

   public double getCenterY() {
      return this.sk;
   }
}
