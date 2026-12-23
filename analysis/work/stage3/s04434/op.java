package net.badlion.a;
import mc.*;

import java.util.Map.Entry;

class op implements At.a {
   op(on var1, Entry var2) {
      this.HP = var1;
      this.HQ = var2;
   }

   @Override
   public void onClick() {
      this.HP.close();
      db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().eQ(true);
      db.minecraft.UP().dP(((afL)this.HQ.getValue()).ayc());
   }
}
