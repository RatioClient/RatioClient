package net.badlion.a;
import mc.*;

import java.util.Collection;

public abstract class rD extends qH {
   private final String ED;

   public rD() {
      this(db.eX() ? "lite" : "");
   }

   public rD(String var1) {
      this.ED = var1;
   }

   protected final void bp(String var1) {
      Ab var2 = (Ab)((Ab)new Ab().c(new String[]{"profile-modal-container", this.ED + "-profile-modal-container"}))
         .d(
            new zu[]{
               ((Ab)new Ab().c(new String[]{"profile-modal-main-container", this.ED + "-profile-modal-main-container"}))
                  .d(
                     new zu[]{
                        ((Aa)new Aa(var1).bT(this.ED + "-profile-modal-header")).BU(),
                        new zt().c(new String[]{"profile-modal-content-container", this.ED + "-profile-modal-content-container"}).l(this.vR())
                     }
                  )
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public abstract Collection<zu<?>> vR();
}
