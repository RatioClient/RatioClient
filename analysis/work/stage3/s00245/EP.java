package net.badlion.a;
import mc.*;

public final class EP extends EW {
   public static final ET aff = new EP();

   private EP() {
      super("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?", new EQ());
   }
}
