package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aMv {
   public static final aMo<aMv> cNx = new aMw();
   public final List<String> names = new ArrayList<>();

   public boolean az(Vg var1) {
      String var2 = var1.aaF();

      for (String var4 : this.names) {
         if (var4.equals(var2)) {
            return true;
         }
      }

      return false;
   }
}
