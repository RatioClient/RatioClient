package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fF extends Event {
   private final UP rq;
   private final double x;
   private final double y;
   private final double z;

   public fF(UP var1, double var2, double var4, double var6) {
      super(net.badlion.clientcommon.event.a.PLAYER_RENDER);
      this.rq = var1;
      this.x = var2;
      this.y = var4;
      this.z = var6;
   }

   public UP lx() {
      return this.rq;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double lg() {
      return this.z;
   }
}
