package net.badlion.a;
import mc.*;

class jh implements At.a {
   jh(je var1) {
      this.BD = var1;
   }

   @Override
   public void onClick() {
      this.BD.close();
      if (this.BD.BC != null) {
         db.getInstance().eY().a(this.BD.BC.buK(), new ji(this));
      }
   }
}
