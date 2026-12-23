package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.gb;

class bO implements net.badlion.clientcommon.util.cx<gb> {
   bO(bF var1, bF[] var2) {
      this.cdg = var1;
      this.cdm = var2;
   }

   public void c(gb var1) {
      for (bF var5 : this.cdm) {
         var5.selectedRenderMode = var1;
         var5.aSw();
         var5.aSx();
      }

      this.cdg.selectedRenderMode = var1;
      this.cdg.aSw();
      this.cdg.aSx();
      this.cdg.refreshSettingsPage();
   }
}
