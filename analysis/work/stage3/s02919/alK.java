package net.badlion.a;
import mc.*;

public enum alK {
   ONE_BY_ONE("1x1"),
   TWO_BY_TWO("2x2"),
   ONE_BY_TWO("1x2"),
   ONE_BY_THREE("1x3"),
   ONE_BY_FOUR("1x4"),
   L_SHAPE("L-shape"),
   TRAP("Trap"),
   PUZZLE("Puzzle"),
   GENERAL("General"),
   NONE("???");

   public String name;

   private alK(String var3) {
      this.name = var3;
   }
}
