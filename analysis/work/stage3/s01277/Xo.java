package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

class Xo implements Xl.b {
   Xo(Xl var1, char var2, char var3) {
      this.aNK = var1;
      this.aNO = var2;
      this.aNP = var3;
   }

   @Override
   public List<Xl.a> apply(Xl.a var1) {
      if (var1.text != null && Objects.equals(var1.text.charAt(0), this.aNO)) {
         if (this.aNP == 0) {
            var1.text = null;
         } else {
            var1.text = Character.toString(this.aNP);
         }
      }

      return Collections.singletonList(var1);
   }
}
