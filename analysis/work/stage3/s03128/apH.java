package net.badlion.a;
import mc.*;

public abstract class apH extends ajU {
   protected apH(String var1, ajW var2) {
      super(var1, var2);
   }

   @Override
   protected boolean f(ais var1) {
      asw var2 = asw.getCurrentLocation();
      return var2 != asw.OUBLIETTE && var2 != asw.STILLGORE_CHATEAU && var2 != asw.FAIRYLOSPHER_TOWER
         ? !var1.hideHealthBarInRift.isTrue() || !asw.isInTheRift()
         : true;
   }

   @Override
   public String aDP() {
      return LC.b("Health Bar");
   }
}
