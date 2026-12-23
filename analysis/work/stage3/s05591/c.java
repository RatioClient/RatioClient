package net.badlion.clientcommon.type.transformer;
import mc.*;

public class c {
   private String name;
   private String type;

   public c(String var1, String var2) {
      this.name = var1;
      this.type = var2;
   }

   public String getName() {
      return this.name;
   }

   public String getType() {
      return this.type;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   @Override
   public int hashCode() {
      int var1 = 7;
      var1 = 31 * var1 + this.name.hashCode();
      return 31 * var1 + this.type.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof c && ((c)var1).name.equals(this.name) && ((c)var1).type.equals(this.type);
   }
}
