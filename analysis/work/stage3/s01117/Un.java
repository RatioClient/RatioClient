package net.badlion.a;
import mc.*;

public class Un {
   private Ul aKS;
   private int aKT;
   private int aKU;
   private boolean initialized;

   public void a(PO var1, int var2, int var3) {
      if (this.aKS != null && this.initialized && (var2 != this.aKT || var3 != this.aKU)) {
         this.aKS.onResize(var1, var2, var3);
      }

      this.aKT = var2;
      this.aKU = var3;
      this.initialized = true;
   }

   public void a(Ul var1) {
      this.aKS = var1;
   }
}
