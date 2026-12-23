package net.badlion.a;
import mc.*;

class mG implements At.a {
   mG(mF var1) {
      this.FX = var1;
   }

   @Override
   public void onClick() {
      if (mF.a(this.FX).bhW()) {
         qk var1 = new qk(
            LC.b("Cannot Add Line"), LC.b("This custom text is already at maximum length. Remove some text to add more."), LC.b("Okay"), null, null
         );
         db.getInstance().fI().a(var1, true);
      } else {
         mF.a(this.FX).bhN();
         this.FX.rR();
      }
   }
}
