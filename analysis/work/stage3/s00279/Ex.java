package net.badlion.a;
import mc.*;

class Ex implements At.a {
   Ex(Ew var1, aHj var2) {
      this.adK = var1;
      this.adH = var2;
   }

   @Override
   public void onClick() {
      Ew.a(this.adK).close();
      Class var1 = this.adH.getMenuSupplier().get();
      if (nc.class.isAssignableFrom(var1)) {
         nc.Gl = null;
      }

      yM var2 = db.getInstance().fI().k(var1).aY(true);
      var2.b(Ew.b(this.adK).zH());
   }
}
