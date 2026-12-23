package net.badlion.a;
import mc.*;

public class go {
   protected int screenWidth;
   protected int screenHeight;
   public static final double rZ = 32.0;

   public void p(int var1, int var2) {
      this.screenWidth = var1;
      this.screenHeight = var2;
   }

   public int ab(int var1) {
      double var2 = db.minecraft.UH() / 32.0;
      return (int)Math.floor(var1 / var2);
   }

   public int ac(int var1) {
      double var2 = db.minecraft.UI() / 32.0;
      return (int)Math.floor(var1 / var2);
   }

   public double a(double var1, int var3) {
      double var4 = db.minecraft.UH() / 32.0;
      return var1 - var4 * var3;
   }

   public double b(double var1, int var3) {
      double var4 = db.minecraft.UI() / 32.0;
      return var1 - var4 * var3;
   }

   public double mw() {
      return db.minecraft.UH() / 32.0;
   }

   public double mx() {
      return db.minecraft.UI() / 32.0;
   }

   public double ad(int var1) {
      return var1 / 32.0;
   }

   public double ae(int var1) {
      return var1 / 32.0;
   }
}
