package net.badlion.a;
import mc.*;

import org.joml.Vector2i;

public class aAU extends aAw {
   public aAU() {
      super(Wa.a.BIPED_HEADWEAR);
   }

   @Override
   public aAt a(aAC var1) {
      byte var2 = 8;
      Vector2i var3;
      switch (var1) {
         case UP:
         default:
            var3 = new Vector2i(40, 0);
            break;
         case DOWN:
            var3 = new Vector2i(48, 0);
            break;
         case NORTH:
            var3 = new Vector2i(40, 8);
            break;
         case SOUTH:
            var3 = new Vector2i(56, 8);
            break;
         case WEST:
            var3 = new Vector2i(32, 8);
            break;
         case EAST:
            var3 = new Vector2i(48, 8);
      }

      return new aAt(this, var1, var3, var2, var2);
   }

   @Override
   public boolean a(aBo var1) {
      return true;
   }

   @Override
   public float bpo() {
      return -4.5F;
   }

   @Override
   public float bpp() {
      return -8.5F;
   }

   @Override
   public float bpq() {
      return -4.5F;
   }

   @Override
   protected float bpt() {
      return 1.0F;
   }
}
