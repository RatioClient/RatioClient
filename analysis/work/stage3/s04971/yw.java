package net.badlion.a;
import mc.*;

public class yw {
   private final azC Tc;

   public yw(azC var1) {
      this.Tc = var1;
   }

   public void zg() {
      this.aD(false);
   }

   public void aD(boolean var1) {
      if (this.Tc.boC() && !var1) {
         db.getInstance().fI().a(new yJ(LC.b("Join"), var1x -> {
            net.badlion.a.aza.bny().a(this.Tc, var1x);
            this.zh();
         }), true);
      } else {
         net.badlion.a.aza.bny().a(this.Tc, null);
         this.zh();
      }
   }

   private void zh() {
      net.badlion.a.aza.bnA().a(aHH.a.INFO, LC.b("Joining {0}, please wait...", this.Tc.aLL()));
   }
}
