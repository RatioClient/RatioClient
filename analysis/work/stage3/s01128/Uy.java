package net.badlion.a;
import mc.*;

public class Uy {
   private final Uw aLd;
   public double x;
   public double y;
   public double z;

   public Uy(Uw var1, double var2, double var4, double var6) {
      this.aLd = var1;
      this.x = var2;
      this.y = var4;
      this.z = var6;
   }

   public void c(Uw var1) {
      Uw var2 = this.aLd;
      this.x = var1.a(var2, this.x);
      this.y = var1.b(var2, this.y);
      this.z = var1.c(var2, this.z);
   }
}
