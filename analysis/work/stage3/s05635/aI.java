package net.badlion.clientcommon.util;
import mc.*;

final class aI implements aF.b {
   aI(String var1, boolean var2) {
      this.cGj = var1;
      this.cdj = var2;
   }

   @Override
   public void close() {
      aF.glPopMatrix(this.cGj, this.cdj);
   }
}
