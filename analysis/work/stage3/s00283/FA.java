package net.badlion.a;
import mc.*;

public class FA extends Ab<FA> {
   private final nc GV;
   private final net.badlion.clientcommon.util.bo GS;

   public FA(nc var1, net.badlion.clientcommon.util.bo var2) {
      this.GV = var1;
      this.GS = var2;
      this.bT("mod-category-header")
         .d(
            new zu[]{
               new Av(90.0F, !var2.isOpen(), new FB(this, var1, var2)).bT("mod-category-header-icon"), new Ah(var2.getName()).bT("mod-category-header-text")
            }
         );
      this.c(Kc.MOUSE_CLICK);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         this.GV.b(this.GS);
         return true;
      } else {
         return false;
      }
   }

   public net.badlion.clientcommon.util.bo getCategory() {
      return this.GS;
   }
}
