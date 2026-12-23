package net.badlion.a;
import mc.*;

public final class agO {
   private String name = "";
   private int time;
   private double x;
   private double y;
   private double z;
   private float dQ;
   private float pitch;
   private float bej;
   private float anP;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getTime() {
      return this.time;
   }

   public void eW(int var1) {
      this.time = var1;
   }

   public double getX() {
      return this.x;
   }

   public void B(double var1) {
      this.x = var1;
   }

   public double getY() {
      return this.y;
   }

   public void C(double var1) {
      this.y = var1;
   }

   public double lg() {
      return this.z;
   }

   public void D(double var1) {
      this.z = var1;
   }

   public float getYaw() {
      return this.dQ;
   }

   public void cQ(float var1) {
      this.dQ = var1;
   }

   public float getPitch() {
      return this.pitch;
   }

   public void setPitch(float var1) {
      this.pitch = var1;
   }

   public float aAz() {
      return this.bej;
   }

   public void cR(float var1) {
      this.bej = var1;
   }

   public float aAA() {
      return this.anP;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof agO)) {
         return false;
      } else {
         agO var2 = (agO)var1;
         if (this.time != var2.time) {
            return false;
         } else if (Double.compare(var2.x, this.x) != 0) {
            return false;
         } else if (Double.compare(var2.y, this.y) != 0) {
            return false;
         } else if (Double.compare(var2.z, this.z) != 0) {
            return false;
         } else if (Float.compare(var2.dQ, this.dQ) != 0) {
            return false;
         } else if (Float.compare(var2.pitch, this.pitch) != 0) {
            return false;
         } else if (Float.compare(var2.bej, this.bej) != 0) {
            return false;
         } else {
            return this.name != null ? this.name.equals(var2.name) : var2.name == null;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.name != null ? this.name.hashCode() : 0;
      var1 = 31 * var1 + this.time;
      long var2 = Double.doubleToLongBits(this.x);
      var1 = 31 * var1 + (int)(var2 ^ var2 >>> 32);
      var2 = Double.doubleToLongBits(this.y);
      var1 = 31 * var1 + (int)(var2 ^ var2 >>> 32);
      var2 = Double.doubleToLongBits(this.z);
      var1 = 31 * var1 + (int)(var2 ^ var2 >>> 32);
      var1 = 31 * var1 + (this.dQ != 0.0F ? Float.floatToIntBits(this.dQ) : 0);
      var1 = 31 * var1 + (this.pitch != 0.0F ? Float.floatToIntBits(this.pitch) : 0);
      return 31 * var1 + (this.bej != 0.0F ? Float.floatToIntBits(this.bej) : 0);
   }

   @Override
   public String toString() {
      return "Marker{name='"
         + this.name
         + '\''
         + ", time="
         + this.time
         + ", x="
         + this.x
         + ", y="
         + this.y
         + ", z="
         + this.z
         + ", yaw="
         + this.dQ
         + ", pitch="
         + this.pitch
         + ", roll="
         + this.bej
         + '}';
   }
}
