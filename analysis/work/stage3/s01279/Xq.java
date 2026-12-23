package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

class Xq implements Xl.b {
   Xq(Xl var1, MutableInt var2, int var3, int var4, Xu var5) {
      this.aNK = var1;
      this.aNS = var2;
      this.aNT = var3;
      this.aNU = var4;
      this.aNV = var5;
   }

   @Override
   public List<Xl.a> apply(Xl.a var1) {
      if (this.aNS.getValue() >= this.aNT && this.aNS.getValue() < this.aNU) {
         var1.aNY = this.aNV;
      }

      this.aNS.increment();
      return Collections.singletonList(var1);
   }
}
