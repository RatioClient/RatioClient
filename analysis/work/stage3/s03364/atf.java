package net.badlion.a;
import mc.*;

import java.util.List;

class atf implements zJ.b {
   atf(asZ.a var1, zJ.b var2, asY var3) {
      this.bYv = var1;
      this.bYx = var2;
      this.bYs = var3;
   }

   public List<String> get() {
      List var1 = this.bYx.get();
      var1.add("");
      int var2 = this.bYs.aSk();
      var1.add(LC.b("Current Durability: {0}", var2));
      var1.add(LC.b("Right Click to set Minimum Durability"));
      return var1;
   }
}
