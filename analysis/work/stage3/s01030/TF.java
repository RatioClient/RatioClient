package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class TF implements Ui<V> {
   TF(Tr var1, String var2) {
      this.aKk = var1;
      this.aKq = var2;
   }

   @Override
   public void onChange(@Nullable V var1) {
      db.getInstance().fM().k(this.aKq, var1);
   }
}
