package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

class afp implements Xl.b {
   afp(afo var1) {
      this.bbt = var1;
   }

   @Override
   public List<Xl.a> apply(Xl.a var1) {
      var1.text = afo.a(this.bbt, var1.text);
      return Collections.singletonList(var1);
   }
}
