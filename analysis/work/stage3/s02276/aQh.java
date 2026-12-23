package net.badlion.a;
import mc.*;

public class aQh implements WD {
   private final avb cWY;

   public aQh(avb var1) {
      this.cWY = var1;
   }

   @Override
   public String getDescription() {
      return bnq.a(this.cWY.g(), new Object[0]);
   }

   @Override
   public String mq() {
      return this.cWY.e();
   }

   @Override
   public boolean ahW() {
      return this.cWY.d();
   }

   @Override
   public boolean isPressed() {
      return this.cWY.f();
   }

   @Override
   public void setPressed(boolean var1) {
      this.cWY.setPressed(var1);
   }

   @Override
   public String ahX() {
      return avh.c(this.cWY.i());
   }

   @Override
   public int getKeyCode() {
      return this.cWY.i();
   }

   @Override
   public void n(int var1, boolean var2) {
      if (var2) {
         var1 += -100;
      }

      this.cWY.b(var1);
   }

   @Override
   public int ahY() {
      return this.cWY.h();
   }

   @Override
   public void ahZ() {
      this.cWY.b(this.cWY.h());
   }

   @Override
   public boolean aia() {
      return this.cWY.i() != 0;
   }
}
