package net.badlion.a;
import mc.*;

class vG implements At.a {
   vG(vC var1) {
      this.Qt = var1;
   }

   @Override
   public void onClick() {
      if (vC.k(this.Qt).isEmpty()) {
         qk var3 = new qk(LC.b("Empty Name"), LC.b("Please provide a file name first!"), LC.b("Ok"), null, null);
         db.getInstance().fI().a(var3, true);
      } else {
         String var1 = vC.k(this.Qt) + awW.getExtension(vC.h(this.Qt));
         Yc var2 = db.minecraft.kA();
         if (var2 != null && awE.a(db.minecraft.UP(), vC.Qf, var1, vC.h(this.Qt), db.minecraft.kA(), awE.ckZ, awE.cla)) {
            vC.b(this.Qt, "");
            vC.l(this.Qt).ck("");
         }

         this.Qt.close();
      }
   }
}
