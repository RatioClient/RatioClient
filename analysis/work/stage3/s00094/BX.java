package net.badlion.a;
import mc.*;

public class BX extends zu<BX> {
   private aCU aag;

   public BX(aCU var1) {
      this.aag = var1;
      this.a(new Kc[]{Kc.RENDER});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (db.getInstance().eY().Q(this.aag)) {
         aNM var2 = db.getInstance().eY().a(this.aag.bru(), this.aag.brv());
         aCN var3 = this.aag.getModColor();
         if (var2.bHM() && var3 != null && var3.brj()) {
            db.iW.dg(7425);
            gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.height, var3);
            db.iW.dg(7424);
         } else {
            gI.b(this.x, this.y, 0.0F, 0.0F, this.width, this.height);
         }

         if (this.aag.isLocked()) {
            JM.anp.r(this.x, this.y, this.width, this.height);
         }
      }
   }

   public void E(aCU var1) {
      this.aag = var1;
   }
}
