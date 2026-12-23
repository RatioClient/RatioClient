package net.badlion.a;
import mc.*;

class PZ extends Up {
   PZ(PY var1, boolean var2, String[] var3) {
      super(var2);
      this.aHf = var1;
      this.aHe = var3;
   }

   @Override
   public String[] Tx() {
      return this.aHe;
   }
}
