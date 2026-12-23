package net.badlion.a;
import mc.*;

public abstract class acg {
   @aBP
   private boolean success;
   @aBP
   private String cause;

   public acg() {
   }

   public acg(boolean var1) {
      this.success = var1;
   }

   public boolean isSuccess() {
      return this.success;
   }

   public String getCause() {
      return this.cause;
   }

   public abstract ace asD();
}
