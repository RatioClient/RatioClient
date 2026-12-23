package net.badlion.a;
import mc.*;

class js extends Ch {
   js(jn var1, aNM var2) {
      this.BR = var1;
      this.BT = var2;
   }

   @Override
   public gN getTexture() {
      return gP.vL;
   }

   public void d(aCU var1) {
      var1.getModColor().d(aCN.a.STATIC);
      aNL var2 = this.BT.bHL();
      int var3 = (int)(var2.bqZ() * 255.0F);
      int var4 = (int)(var2.bra() * 255.0F);
      int var5 = (int)(var2.brb() * 255.0F);
      int var6 = (int)(var2.getAlpha() * 255.0F);
      var1.getModColor().b(new net.badlion.clientcommon.util.U(var3, var4, var5, var6));
      var1.awq();
      db.getInstance().eY().P(var1);
   }
}
