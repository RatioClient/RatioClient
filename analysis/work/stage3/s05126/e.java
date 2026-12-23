package net.badlion.clientcommon.manager.buffer;
import mc.*;

public final class e {
   public final int id;
   public final h asU;

   public e(int var1, h var2) {
      this.id = var1;
      this.asU = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         e var2 = (e)var1;
         return this.id != var2.id ? false : this.asU.equals(var2.asU);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.id;
      return 31 * var1 + this.asU.hashCode();
   }
}
