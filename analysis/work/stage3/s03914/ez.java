package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class ez {
   public ArrayList<eD> pD = new ArrayList<>();

   public int ke() {
      int var1 = 0;

      for (eD var3 : this.pD) {
         var1 = Math.max(var1, var3.ke());
      }

      return var1;
   }
}
