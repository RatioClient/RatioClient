package net.badlion.a;
import mc.*;

class xA implements At.a {
   xA(xw var1, IS var2) {
      this.Sf = var1;
      this.Sg = var2;
   }

   @Override
   public void onClick() {
      String var1 = xw.b(this.Sf).Eg().DU();
      if (var1 != null && !var1.isEmpty() && this.Sg.cD(var1) == null) {
         String var2 = (String)xw.c(this.Sf).getSelectedValue();
         IR var3 = this.Sg.cD(var2);
         if (var3 != null) {
            IR var4 = var3.Hy();
            String var5 = db.iR.toJson(var3);
            Jx var6 = (Jx)db.iR.fromJson(var5, Jx.class);
            var6.setName(var1);
            var6.i(var4);
            var6.cJ(true);
            var6.cK(db.eX());
            var4.h(var6);
            var6.GI();
            this.Sg.j(var6);
            this.Sg.l(var6);
            this.Sg.cE(var6.getName());
            db.getInstance().fu().O(var6.getName());
            db.getInstance().fB();
            this.Sf.close();
            xw.a(this.Sf).update(true);
         }
      }
   }
}
