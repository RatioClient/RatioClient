package net.badlion.a;
import mc.*;

class aLG implements net.badlion.clientcommon.util.co<WJ> {
   aLG(aLD var1) {
      this.cOb = var1;
   }

   public WJ FU() {
      aMb.a var1 = this.cOb.bGr();

      try {
         return aMp.cQt.parse(var1.getFileName() + ".png", var1);
      } catch (Exception var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
