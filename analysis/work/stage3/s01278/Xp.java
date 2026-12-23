package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

class Xp implements Xl.b {
   Xp(Xl var1, String var2, String var3) {
      this.aNK = var1;
      this.aNQ = var2;
      this.aNR = var3;
   }

   @Override
   public List<Xl.a> apply(Xl.a var1) {
      var1.text = var1.text.replaceAll(this.aNQ, this.aNR);
      return Collections.singletonList(var1);
   }
}
