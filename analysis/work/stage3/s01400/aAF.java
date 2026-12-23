package net.badlion.a;
import mc.*;

public class aAF {
   public final float x;
   public final float y;
   public final float z;
   public final float cqT;
   public final float cqU;
   public final int cqV;
   private byte aXX;

   public aAF(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.cqT = var4;
      this.cqU = var5;
      this.cqV = net.badlion.clientcommon.util.V.ARGB.to(net.badlion.clientcommon.util.V.RGBA, var6);
   }

   public void c(aAC var1) {
      byte var2 = e(var1);
      this.aXX |= var2;
   }

   public boolean d(aAC var1) {
      byte var2 = e(var1);
      return (var2 & this.aXX) == var2;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte e(aAC var0) {
      switch (var0) {
         case UP:
            return 1;
         case DOWN:
            return 2;
         case NORTH:
            return 4;
         case SOUTH:
            return 8;
         case EAST:
            return 16;
         case WEST:
            return 32;
         default:
            return 0;
      }
   }
}
