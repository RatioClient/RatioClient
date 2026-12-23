package net.badlion.a;
import mc.*;

import java.util.List;

public class aqv extends aqh {
   private List<String> bOy = null;
   private boolean bOz = false;

   public aqv(aqg var1) {
      super(var1);
   }

   @Override
   public void end() {
      if (this.bOy != null) {
         db.iW.y(1.0 / this.aWd().bOa, 1.0 / this.aWd().bOb, 1.0 / this.aWd().bOc);
         this.bNS.aWf().a((int)(this.aWr().kY() * this.aWd().bOa), (int)(this.aWr().kZ() * this.aWd().bOb), this.bOy);
         db.iW.y(this.aWd().bOa, this.aWd().bOb, this.aWd().bOc);
         this.bOy = null;
         if (this.bOz) {
            this.bOz = false;
            ais.bhm.aHf();
         }
      }
   }

   public void au(List<String> var1) {
      this.bOy = var1;
   }

   public void c(List<String> var1, boolean var2) {
      this.bOy = var1;
      this.bOz = var2;
   }
}
