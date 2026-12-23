package net.badlion.a;
import mc.*;

class jN implements At.a {
   jN(jL var1) {
      this.Cb = var1;
   }

   @Override
   public void onClick() {
      this.Cb.close(true);
      if (this.Cb.BC != null) {
         db.getInstance().eY().a(this.Cb.BC.buK(), new jO(this));
      }
   }
}
