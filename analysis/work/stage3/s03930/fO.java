package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fO extends Event {
   private final ash.a ry;
   private final double rz;

   public fO(ash.a var1, double var2) {
      super(net.badlion.clientcommon.event.a.SKYBLOCK_EXPERIENCE_UPDATE);
      this.ry = var1;
      this.rz = var2;
   }

   public ash.a lI() {
      return this.ry;
   }

   public double lJ() {
      return this.rz;
   }

   public boolean lH() {
      return !XG.F(this.lJ(), 0.0, 0.1);
   }
}
