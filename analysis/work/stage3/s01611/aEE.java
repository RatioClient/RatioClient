package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import org.joml.Vector3f;

class aEE extends aKo<Vector3f> {
   aEE(aED var1, int var2, int var3, int var4, FloatBuffer var5) {
      super(var2, var3, var4, var5);
      this.cxT = var1;
   }

   public void a(Vector3f var1, int var2, FloatBuffer var3) {
      var1.set(var2, var3);
   }
}
