package net.badlion.a;
import mc.*;

@aBN
public class aCW {
   private final int cosmeticId;
   private final aNH cosmeticType;

   public aCW(int var1, aNH var2) {
      this.cosmeticId = var1;
      this.cosmeticType = var2;
   }

   public int bru() {
      return this.cosmeticId;
   }

   public aNH brv() {
      return this.cosmeticType;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aCW)) {
         return false;
      } else {
         aCW var2 = (aCW)var1;
         return var2.cosmeticId == this.cosmeticId && var2.cosmeticType == this.cosmeticType;
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.cosmeticId + this.cosmeticType.hashCode();
   }

   @Override
   public String toString() {
      return "CosmeticKey{cosmeticId=" + this.cosmeticId + ", cosmeticType=" + this.cosmeticType + '}';
   }
}
