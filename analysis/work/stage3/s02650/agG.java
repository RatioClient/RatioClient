package net.badlion.a;
import mc.*;

import org.joml.Vector3d;

class agG extends ahK<Vector3d> {
   agG(agF var1, ahL var2, boolean var3) {
      super(var2, var3);
      this.bee = var1;
   }

   public double d(Vector3d var1) {
      return var1.x;
   }

   public Vector3d a(Vector3d var1, double var2) {
      return new Vector3d(var2, var1.y, var1.z);
   }
}
