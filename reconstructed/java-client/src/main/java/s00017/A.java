package net.badlion.a;
import mc.*;

public class A extends mc.avr {
   double dc;

   public A(double var1, int var3) {
      super(mc.ave.A(), var3);
      this.dc = var1;
   }

   @Override
   public double d() {
      return super.d() - super.d() * this.dc;
   }

   @Override
   public double c() {
      return super.c() - super.c() * this.dc;
   }

   @Override
   public int b() {
      return super.b() - (int)(super.b() * this.dc);
   }

   @Override
   public int a() {
      return super.a() - (int)(super.a() * this.dc);
   }
}
