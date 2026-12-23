package net.badlion.clientcommon.util;
import mc.*;

public class an {
   private static final Object UNSET = new Object();
   public Object cER;
   private Object cES = UNSET;
   private Object cET = UNSET;

   public boolean a(Object var1, Object var2, Object var3) {
      if (this.cER == var1 && this.cES == var2 && this.cET == var3) {
         return false;
      } else {
         this.cER = var1;
         this.cES = var2;
         this.cET = var3;
         return true;
      }
   }

   public void invalidate() {
      this.cES = UNSET;
   }
}
