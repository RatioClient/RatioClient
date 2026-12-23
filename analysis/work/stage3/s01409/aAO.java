package net.badlion.a;
import mc.*;

import org.joml.Vector2i;

public class aAO extends aAw {
   public aAO() {
      super(Wa.a.PLAYER_RIGHT_ARMWEAR);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public aAt a(aAC var1) {
      byte var2 = 4;
      byte var3 = 12;
      byte var4 = 4;
      Vector2i var5;
      Vector2i var6;
      switch (var1) {
         case UP:
         default:
            var5 = new Vector2i(44, 32);
            var6 = new Vector2i(var2, var4);
            break;
         case DOWN:
            var5 = new Vector2i(48, 32);
            var6 = new Vector2i(var2, var4);
            break;
         case WEST:
            var5 = new Vector2i(40, 36);
            var6 = new Vector2i(var4, var3);
            break;
         case NORTH:
            var5 = new Vector2i(44, 36);
            var6 = new Vector2i(var2, var3);
            break;
         case EAST:
            var5 = new Vector2i(48, 36);
            var6 = new Vector2i(var4, var3);
            break;
         case SOUTH:
            var5 = new Vector2i(52, 36);
            var6 = new Vector2i(var2, var3);
      }

      return new aAt(this, var1, var5, var6.x, var6.y);
   }

   @Override
   public boolean a(aBo var1) {
      return var1.getHeight() == 64;
   }

   @Override
   public float bpo() {
      return -3.25F;
   }

   @Override
   public float bpp() {
      return -2.25F;
   }

   @Override
   public float bpq() {
      return -2.25F;
   }
}
