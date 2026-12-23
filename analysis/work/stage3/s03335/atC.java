package net.badlion.a;
import mc.*;

class atC implements Iq.a {
   atC(atn var1) {
      this.bZf = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      if (!atn.e(this.bZf)) {
         atn.b(this.bZf, true);
         qk var3 = new qk(
            LC.b("Anticheat Notice"),
            LC.b("The following option may be considered an unfair advantage and may be punished: {0}* Fly Speed", "\n"),
            LC.b("Okay"),
            null,
            null
         );
         db.getInstance().fI().a(var3, true);
      }

      atn.f(this.bZf).setValue(var2);
   }
}
