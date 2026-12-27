package net.badlion.a;
import mc.*;


import java.util.List;
import java.util.Objects;

final class Uq extends Up {
   private final net.badlion.clientcommon.util.co aLb;
   String aKZ;
   String[] aLa;

   Uq(boolean var1, net.badlion.clientcommon.util.co var2) {
      super(var1);
      this.aLb = var2;
      this.aKZ = null;
      this.aLa = null;
   }

   @Override
   public String[] Tx() {
      String var1 = (String)this.aLb.get();
      if (!Objects.equals(var1, this.aKZ)) {
         this.aKZ = var1;
         if (var1 != null) {
            List<String> var2 = db.minecraft.UO().l(var1, 170);
            this.aLa = var2.toArray(new String[0]);
         } else {
            this.aLa = null;
         }
      }

      return this.aLa;
   }
}
