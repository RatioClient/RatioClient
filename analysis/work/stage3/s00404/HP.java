package net.badlion.a;
import mc.*;

public class HP extends IH<HP> {
   private final vP ajS;
   private final vP.a ajT;

   public HP(vP var1) {
      super(gP.xq, "- " + LC.b("No Schematic") + " -");
      this.ajS = var1;
      this.ajT = null;
      this.bT("schematica-menu-schematica-element-container");
   }

   public HP(vP var1, vP.a var2) {
      super(gP.xq, var2.getDisplayName());
      this.ajS = var1;
      this.ajT = var2;
      this.bT("schematica-menu-schematica-element-container");
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         this.ajS.QA = this.ajT;
         return true;
      } else {
         return false;
      }
   }
}
