package net.badlion.a;
import mc.*;

class auM implements net.badlion.clientcommon.util.cx<String> {
   auM(auK var1, auV var2) {
      this.cig = var1;
      this.cif = var2;
   }

   public void av(String var1) {
      try {
         if (db.getInstance().fr().is1_12AndUp()) {
            return;
         }

         int var2 = Integer.parseInt(var1);
         this.cif.hl(var2);
         String var3 = this.cif.BB().aaF().replace("minecraft:", "");
         Vg var4 = net.badlion.clientcommon.util.aW.H(var3, var2);
         if (!var4.isEmpty()) {
            this.cif.x(var4);
            this.cif.setName(var4.getDisplayName());
         }
      } catch (Exception var5) {
      }
   }
}
