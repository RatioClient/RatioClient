package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class TE implements Ui<V> {
   TE(Tr var1, Qd var2, Ui var3) {
      this.aKk = var1;
      this.aJN = var2;
      this.aKp = var3;
   }

   @Override
   public void onChange(@Nullable V var1) {
      this.aJN.TM();
      this.aKp.onChange(this.aJN.TK());
   }
}
