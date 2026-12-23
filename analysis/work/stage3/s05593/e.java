package net.badlion.clientcommon.type.transformer;
import mc.*;

public class e {
   private String name;
   private String signature;

   public e(String var1, String var2) {
      this.name = var1;
      this.signature = var2;
   }

   public String getName() {
      return this.name;
   }

   public String getSignature() {
      return this.signature;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void lS(String var1) {
      this.signature = var1;
   }

   @Override
   public int hashCode() {
      int var1 = 7;
      var1 = 31 * var1 + this.name.hashCode();
      return 31 * var1 + this.signature.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof e && ((e)var1).name.equals(this.name) && ((e)var1).signature.equals(this.signature);
   }
}
