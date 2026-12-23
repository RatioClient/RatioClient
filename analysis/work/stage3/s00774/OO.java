package net.badlion.a;
import mc.*;

public class OO {
   private OP aEj = null;

   public void c(OP var1) {
      if (var1 == null && this.aEj != null && this.aEj.getProgram() != -1) {
         this.aEj.disable();
      }

      this.aEj = var1;
      if (this.aEj != null && var1.getProgram() != -1) {
         this.aEj.enable();
      }
   }

   public void RD() {
      this.c(null);
   }
}
