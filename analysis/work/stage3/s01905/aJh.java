package net.badlion.a;
import mc.*;

import java.util.Objects;

public class aJh {
   private final String cBK;
   private final String cBL;

   public aJh(String var1, String var2) {
      this.cBK = var1;
      this.cBL = var2;
   }

   public String bzF() {
      return this.cBK;
   }

   public String bzG() {
      return this.cBL;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aJh var2 = (aJh)var1;
         return this.cBK.equals(var2.cBK) && this.cBL.equals(var2.cBL);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.cBK, this.cBL);
   }
}
