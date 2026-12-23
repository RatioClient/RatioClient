package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class aDz implements aDA {
   private static final Logger LOGGER = LogManager.getLogger(aDU.class);
   private static final float cvb = 0.0625F;
   protected final aCX kd;
   protected boolean cvc = false;

   public aDz(aCX var1) {
      this.kd = var1;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      aNM var4 = this.kd.a(var3.bru(), var3.brv());
      if (var4 == null) {
         return false;
      } else {
         Map var5 = this.kd.bsB().btT().get(var3.brv());
         if (var5 == null && !this.cvc) {
            return false;
         } else {
            aDl var6 = null;
            if (var5 != null) {
               var6 = (aDl)var5.get(var4.bHI());
               if (var6 == null && !this.cvc) {
                  LOGGER.info("Boots Missing Model: " + var3.brv() + " id: " + var3.bru());
                  return false;
               }

               if (var6 != null && !var6.bum()) {
                  return false;
               }
            }

            db.iW.aeq();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.iW.aeo();
            boolean var7 = db.iW.adU();
            db.iW.adW();
            db.iW.aes();
            this.b(var1, var2, var3);
            aOa var8 = var4.bHy();
            if (var8 != null) {
               db.iW.s(var8.bpo(), var8.bpp(), var8.bpq());
               db.iW.r(var8.getScale(), var8.getScale(), var8.getScale());
            }

            if (var6 != null && this.kd.Q(var3)) {
               float var9 = 0.0625F;
               Wa.a[] var10 = new Wa.a[]{Wa.a.BIPED_LEFT_LEG, Wa.a.BIPED_RIGHT_LEG};

               for (Wa.a var14 : var10) {
                  db.iW.aes();
                  if (var1.lL()) {
                     db.iW.s(0.0F, 0.2F, 0.0F);
                  }

                  var2.a(var14, var9);
                  aDC.cvy = var6.bup().bIz() || var4.bHM();
                  db.iW.r(1.0F, -1.0F, 1.0F);
                  db.iW.r(var9, var9, var9);
                  db.iW.s(0.0F, -12.0F, 0.0F);
                  if (var1.bsX()) {
                     db.iW.r(1.5F, 1.0F, 1.5F);
                     db.iW.s(0.0F, -1.0F, 0.0F);
                  }

                  var6.a(0, false, var3);
                  aDC.cvy = false;
                  db.iW.aet();
               }
            }

            if (var7) {
               db.iW.adV();
            }

            db.iW.aet();
            return true;
         }
      }
   }

   protected abstract void b(aCZ var1, Wa var2, aCU var3);
}
