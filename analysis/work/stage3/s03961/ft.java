package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class ft extends Event {
   private final double rc;
   private final double rd;
   private final double re;
   private final double xOffset;
   private final double yOffset;
   private final double rf;
   private final UJ rg;

   public ft(double var1, double var3, double var5, double var7, double var9, double var11, UJ var13) {
      super(net.badlion.clientcommon.event.a.PARTICLE_EVENT);
      this.rc = var1;
      this.rd = var3;
      this.re = var5;
      this.xOffset = var7;
      this.yOffset = var9;
      this.rf = var11;
      this.rg = var13;
   }

   public double lk() {
      return this.rc;
   }

   public double ll() {
      return this.rd;
   }

   public double lm() {
      return this.re;
   }

   public double ln() {
      return this.xOffset;
   }

   public double lo() {
      return this.yOffset;
   }

   public double lp() {
      return this.rf;
   }

   public UJ lq() {
      return this.rg;
   }
}
