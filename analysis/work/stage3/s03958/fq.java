package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;

public class fq extends Event {
   private double x;
   private double y;
   private double z;
   private double qY;
   private float dQ;
   private float pitch;
   private boolean qZ;

   public fq(double var1, double var3, double var5, double var7, float var9, float var10, boolean var11) {
      super(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.x = var1;
      this.y = var5;
      this.z = var7;
      this.qY = var3;
      this.dQ = var9;
      this.pitch = var10;
      this.qZ = var11;
   }

   public double lf() {
      return this.qY;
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

   public float getYaw() {
      return this.dQ;
   }

   public float getPitch() {
      return this.pitch;
   }

   public boolean lh() {
      return this.qZ;
   }
}
