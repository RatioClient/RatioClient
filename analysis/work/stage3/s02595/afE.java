package net.badlion.a;
import mc.*;

public class afE extends afD {
   private transient int total = 0;
   private transient int bbR = 0;

   public afE() {
      super(null);
   }

   public afE(afG var1) {
      super(var1);
   }

   @Override
   public void l(int var1, float var2) {
      this.total += var1;
      if (var2 > 0.0F) {
         this.bbR = (int)(this.bbR + var2);
      }
   }

   @Override
   public void axI() {
      this.bbR = 0;
      this.total = 0;
   }

   @Override
   public float axJ() {
      return this.total == 0 ? 100.0F : (float)this.bbR / this.total * 100.0F;
   }

   @Override
   public String a(abo.b var1, boolean var2) {
      return var2 ? var1.cL(this.axJ()) : this.bbR + "/" + this.total;
   }

   @Override
   public boolean axK() {
      return true;
   }
}
