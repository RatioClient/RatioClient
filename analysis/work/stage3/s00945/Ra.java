package net.badlion.a;
import mc.*;

class Ra implements net.badlion.clientcommon.util.ac<Boolean> {
   Ra(QZ var1) {
      this.aIk = var1;
   }

   public void o(Boolean var1) {
      if (var1) {
         db.minecraft.getGameSettings().ahU();
         Sf var2 = new Sf(this.aIk.aIi.aJp);
         new QX(var2);
      } else {
         db.minecraft.k((Wr)this.aIk.aIj.get());
      }
   }
}
