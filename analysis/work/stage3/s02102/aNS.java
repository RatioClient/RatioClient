package net.badlion.a;
import mc.*;

@aNJ
public class aNS {
   private final String modelName;
   private final String displayName;

   public aNS(String var1, String var2) {
      this.modelName = var1;
      this.displayName = var2;
   }

   public String bHI() {
      return this.modelName;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNS)) {
         return false;
      } else {
         aNS var2 = (aNS)var1;
         if (!var2.G(this)) {
            return false;
         } else {
            String var3 = this.bHI();
            String var4 = var2.bHI();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.getDisplayName();
               String var6 = var2.getDisplayName();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNS;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      String var3 = this.bHI();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      String var4 = this.getDisplayName();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   @Override
   public String toString() {
      return "PetEmote(modelName=" + this.bHI() + ", displayName=" + this.getDisplayName() + ")";
   }
}
