package net.badlion.a;
import mc.*;

import org.joml.Vector3d;

class agI extends ahK<Vector3d> {
   agI(agF var1, ahL var2, boolean var3) {
      super(var2, var3);
      this.bee = var1;
   }

   public double d(Vector3d var1) {
      return var1.z;
   }

   public Vector3d a(Vector3d var1, double var2) {
      return new Vector3d(var1.x, var1.y, var2);
   }
}
