package net.badlion.a;
import mc.*;

class mI implements At.a {
   mI(mF var1) {
      this.FX = var1;
   }

   @Override
   public void onClick() {
      if (mF.a(this.FX).bhW()) {
         qk var1 = new qk(
            LC.b("Cannot Add Text Block"), LC.b("This custom text is already at maximum length. Remove some text to add more."), LC.b("Okay"), null, null
         );
         db.getInstance().fI().a(var1, true);
      } else {
         if (mF.a(this.FX).bid().isEmpty()) {
            mF.a(this.FX).bhN();
         }

         mF.a(this.FX).bhO().kP("");
         this.FX.rR();
      }
   }
}
