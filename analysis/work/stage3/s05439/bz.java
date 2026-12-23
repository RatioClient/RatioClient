package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.awx;

class bz implements net.badlion.clientcommon.util.cx<String> {
   bz(bw var1, awx var2) {
      this.ccB = var1;
      this.ccA = var2;
   }

   public void av(String var1) {
      try {
         this.ccA.hs(Integer.parseInt(var1));
      } catch (NumberFormatException var3) {
      }
   }
}
