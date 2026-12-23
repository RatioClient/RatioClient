package net.badlion.a;
import mc.*;

import org.joml.Vector3d;

public class ahZ extends ahU {
   private float rO;
   private Vector3d pos = null;
   private Vector3d bgn = null;

   public ahZ(ahX var1) {
      super(var1);
   }

   @Override
   protected void aBB() {
      if (db.getInstance().fC().ayv() && db.getInstance().fC().ayt().isPaused() && this.pos != null && this.bgn != null) {
         double var1 = this.bgn.x + (this.pos.x - this.bgn.x) * this.rO;
         double var3 = this.bgn.y + (this.pos.y - this.bgn.y) * this.rO;
         double var5 = this.bgn.z + (this.pos.z - this.bgn.z) * this.rO;
         this.bfX.n(var1, var3, var5);
      }
   }

   @Override
   protected void endUpdate() {
   }

   @Override
   protected void P(float var1, float var2) {
   }

   @Override
   protected void Q(float var1, float var2) {
   }

   @Override
   protected void R(float var1, float var2) {
   }

   @Override
   protected void S(float var1, float var2) {
   }

   @Override
   protected void T(float var1, float var2) {
   }

   @Override
   protected void U(float var1, float var2) {
   }

   @Override
   public void tick() {
      if (db.getInstance().fC().ayv() && db.getInstance().fC().ayt().isPaused()) {
         if (this.pos == null) {
            this.bgn = this.bfX.dN();
         } else {
            this.bgn = new Vector3d(this.pos.x, this.pos.y, this.pos.z);
         }

         this.bfX.forceUpdate();
         this.pos = this.bfX.dM();
      } else {
         this.pos = null;
         this.bgn = null;
      }

      super.tick();
   }

   protected void cV(float var1) {
      this.rO = var1;
   }
}
