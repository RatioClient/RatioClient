package net.badlion.a;
import mc.*;

class mJ implements Iq.a {
   mJ(mF var1) {
      this.FX = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      mF.a(this.FX).hg((int)var2);
      mF.b(this.FX).ca(LC.b("Add or Subtract Background Width: {0}", (int)var2));
   }
}
