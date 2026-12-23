package net.badlion.a;
import mc.*;

import java.util.Objects;

@aBN
public class dT {
   private final int cosmeticId;
   private final String emoteName;

   public dT(int var1, String var2) {
      this.cosmeticId = var1;
      this.emoteName = var2;
   }

   public String jx() {
      return this.emoteName;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         dT var2 = (dT)var1;
         return this.cosmeticId == var2.cosmeticId && Objects.equals(this.emoteName, var2.emoteName);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.cosmeticId, this.emoteName);
   }
}
