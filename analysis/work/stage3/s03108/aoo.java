package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aoo extends aoq {
   private static final aCN bDY = new aCN(2013200384);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient UI bDZ;

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Blood Ichor Highlight"), this.enabled);
   }

   @aiK(
      aDT = 5
   )
   private void update() {
      if (this.bDZ == null) {
         this.aRq();
      } else {
         if (this.bDZ.isDead()) {
            this.bDZ = null;
         }
      }
   }

   private void aRq() {
      this.Q(4.0, 3.0, 1.0).forEach(var1 -> {
         if (this.bDZ == null) {
            if (var1.WL() && !var1.WM() && var1.XB() != null && !var1.XB().isEmpty()) {
               Vg var2 = var1.XB();
               String var3 = asA.ah(var2).orElse(null);
               if (var3 != null) {
                  if (var3.endsWith("/492f08c1294829d471a8e0109a06fb6ae717e5faf3e0808408a66d889227dac7")) {
                     this.bDZ = var1;
                  }
               }
            }
         }
      });
   }

   @aiG
   private void c(fY var1) {
      if (this.bDZ != null) {
         net.badlion.clientcommon.util.ci.a(this.bDZ.lO() - 0.5, this.bDZ.lP(), this.bDZ.lQ() - 0.5, bDY, true, var1.lY());
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
