package net.badlion.a;
import mc.*;

public abstract class aFg<D extends aFj> {
   public final void o(D var1) {
      if (var1 != null && var1.Cf != null && var1.cyb != null && var1.Cf.brI()) {
         dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
         if (xt.Sb) {
            if (!xt.Sc) {
               return;
            }
         } else {
            if (aFw.cyn == null) {
               if (!var1.cyb.dH() || !var2.getShowCloakParticles().isTrue() || !db.getInstance().eY().bsG()) {
                  return;
               }
            } else if (!db.getInstance().eY().bsH()) {
               return;
            }

            UP var3 = db.minecraft.UP();
            if (!var2.getShowOwnParticlesFP().booleanValue() && var3 != null && var3.WI().equals(var1.cyb.bsV()) && db.minecraft.getGameSettings().ahf() == 0) {
               return;
            }
         }

         aEJ.a var4 = db.getInstance().eY().bsM().ar(var1.Cf);
         if (var4 != null) {
            this.a((D)var1, var4);
         }
      }
   }

   protected abstract void a(D var1, aEJ.a<?> var2);

   protected final void a(NH var1) {
      if (aFw.cyn != null) {
         aFw.cyn.c(var1);
      } else {
         db.jt.b(var1);
      }
   }
}
