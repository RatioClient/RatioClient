package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class asT implements Function<Boolean, Boolean> {
   asT(asQ var1) {
      this.bYg = var1;
   }

   public Boolean d(Boolean var1) {
      if (!var1 || !this.bYg.a(asV.DEATH_COUNTER)) {
         return var1;
      } else if (!db.minecraft.Vt()) {
         return var1;
      } else {
         String var2 = db.minecraft.VK();
         if (var2 == null) {
            return var1;
         } else {
            asQ.b(this.bYg).bbO().remove(var2);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Survival")).lN(LC.b("Reset the deaths counter for this world")).a(aHH.a.INFO).aC(2500L).byS());
            return true;
         }
      }
   }
}
