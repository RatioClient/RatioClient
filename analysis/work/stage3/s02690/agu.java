package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector3fc;

public class agu extends Vector3f {
   public agu() {
   }

   public agu(Vector3fc var1) {
      super(var1);
   }

   public agu(float var1, float var2, float var3) {
      super(var1, var2, var3);
   }

   public agu(float var1, float var2) {
      super(var1, var2, 0.0F);
   }

   public void set(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public float aAc() {
      return this.x;
   }

   public void cQ(float var1) {
      this.x = var1;
   }

   public float aAd() {
      return this.y;
   }

   public void setPitch(float var1) {
      this.y = var1;
   }

   public float aAe() {
      return this.z;
   }

   public void cR(float var1) {
      this.z = var1;
   }
}
