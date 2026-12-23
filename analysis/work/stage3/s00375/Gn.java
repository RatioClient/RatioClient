package net.badlion.a;
import mc.*;

import java.util.Objects;

public class Gn extends zU<Gn> {
   private final II ahN;
   private String ahO;

   public Gn(String var1, String var2) {
      super(3, 30, 5, var1);
      this.ahO = var2;
      this.cr(var2);
      this.y(this.ahN = new II(var2).cC(true).a(IJ.a.MOUSE_BOTTOM));
   }

   public boolean cr(String var1) {
      if (this.AQ() && var1 != null && !var1.isEmpty() && !Objects.equals(this.ahO, var1)) {
         this.ahO = var1;
         this.ahN.cA(var1);
         this.ahN.Bl();
      }

      return false;
   }
}
