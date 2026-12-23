package net.badlion.a;
import mc.*;

import java.util.Collection;

public abstract class tq extends yM {
   public tq() {
      this.aM(true);
   }

   protected final void setup() {
      zt var1 = new zt()
         .bT("replay-common-menu-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("replay-common-menu-main-container"))
                  .d(new zu[]{new Aa(LC.b("Create Preset")).d(new tr(this)), new zt().bT("replay-common-menu-content-container").l(this.wE())})
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   protected abstract Collection<zu<?>> wE();
}
