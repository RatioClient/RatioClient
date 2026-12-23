package net.badlion.a;
import mc.*;

class xF implements At.a {
   xF(xB var1, IS var2, IR var3) {
      this.Sh = var1;
      this.Sg = var2;
      this.Si = var3;
   }

   @Override
   public void onClick() {
      String var1 = xB.b(this.Sh).Eg().DU();
      if (var1 != null && !var1.isEmpty() && this.Sg.cD(var1) == null) {
         this.Sg.m(this.Si);
         this.Sg.k(this.Si);
         this.Si.setName(var1);
         this.Sg.j(this.Si);
         this.Sg.l(this.Si);
         if (this.Sg.HX() == this.Si) {
            db.getInstance().fu().O(this.Si.getName());
         }

         this.Sh.close();
         xB.a(this.Sh).update(true);
      } else {
         this.Sh.close();
         xB.a(this.Sh).update(false);
      }
   }
}
