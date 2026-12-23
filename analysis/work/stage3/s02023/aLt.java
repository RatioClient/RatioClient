package net.badlion.a;
import mc.*;

public enum aLt {
   NONE("none"),
   OPPOSITE("opposite"),
   ALL("all");

   final String key;

   private aLt(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getOrdinalFacing(Xe var1) {
      switch (this) {
         case NONE:
            return var1.ordinal();
         case OPPOSITE:
            return var1.ordinal() / 2;
         case ALL:
         default:
            return 0;
      }
   }
}
