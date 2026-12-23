package net.badlion.a;
import mc.*;

public class afF extends afD {
   private transient float bbS;

   public afF() {
      super(null);
   }

   public afF(afG var1) {
      super(var1);
   }

   @Override
   public void l(int var1, float var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         if (var2 < 0.0F) {
            this.bbS -= var2;
         } else {
            this.bbS += var2;
         }
      }
   }

   @Override
   public void axI() {
      this.bbS = 0.0F;
   }

   @Override
   public float axJ() {
      return this.bbS;
   }

   @Override
   public String a(abo.b var1, boolean var2) {
      return var1.cL(this.bbS);
   }
}
