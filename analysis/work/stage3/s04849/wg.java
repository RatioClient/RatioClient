package net.badlion.a;
import mc.*;

class wg implements At.a {
   wg(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      yM var1 = db.getInstance().fI().k(vY.class);
      if (var1 != null) {
         var1.g(wf.class);
      }

      this.QT.close();
   }
}
