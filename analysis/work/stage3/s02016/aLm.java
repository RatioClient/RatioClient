package net.badlion.a;
import mc.*;

public class aLm extends aLb {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int e(aKU var1) {
      Xk var2 = var1.qx;
      int var3 = 0;
      int var4 = 0;
      switch (var1.cLZ) {
         case DOWN:
            var3 = var2.getX();
            var4 = var2.getZ();
            break;
         case UP:
            var3 = var2.getX();
            var4 = -var2.getZ();
            break;
         case NORTH:
            var3 = -var2.getX();
            var4 = var2.getY();
            break;
         case SOUTH:
            var3 = var2.getX();
            var4 = var2.getY();
            break;
         case WEST:
            var3 = var2.getZ();
            var4 = var2.getY();
            break;
         case EAST:
            var3 = -var2.getZ();
            var4 = var2.getY();
      }

      int var5 = var1.getWidth();
      int var6 = var1.getHeight();
      int var7 = var3 % var5;
      int var8 = var4 % var6;
      if (var1.bFe() == aLt.OPPOSITE) {
         if (var7 < 0) {
            var7 = var5 - Math.abs(var7);
         }

         if (var8 < 0) {
            var8 = var6 - Math.abs(var8);
         }
      } else {
         var7 = Math.abs(var7);
         var8 = Math.abs(var8);
      }

      return var7 + var8 * var5;
   }
}
