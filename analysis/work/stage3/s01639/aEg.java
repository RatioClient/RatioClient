package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector4f;

public class aEg {
   private aDC cxl;
   private Vector4f cxm;
   private Vector3f cxn;
   private float scale;

   public aEg(aDC var1, Vector4f var2, Vector3f var3, float var4) {
      this.cxl = var1;
      this.cxm = var2;
      this.cxn = var3;
      this.scale = var4;
   }

   public float bvy() {
      if (this.cxm != null) {
         db.iW.A(this.cxm.x, this.cxm.y, this.cxm.z, this.cxm.w);
      }

      if (this.cxn != null) {
         db.iW.s(this.cxn.x, this.cxn.y, this.cxn.z);
      }

      return this.scale;
   }

   public boolean bum() {
      return this.cxl.buO();
   }

   public void bun() {
      this.cxl.aj(null);
   }
}
