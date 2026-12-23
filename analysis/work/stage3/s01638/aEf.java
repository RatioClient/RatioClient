package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import org.joml.Vector3f;

class aEf extends aKo<Vector3f> {
   private final Vector3f cxb;
   private final Vector3f cxc;
   private final Vector3f cxd;
   private final Vector3f cxe;

   aEf(aEc var1, int var2, int var3, int var4, FloatBuffer var5) {
      super(var2, var3, var4, var5);
      this.cxk = var1;
      this.cxb = new Vector3f();
      this.cxc = new Vector3f();
      this.cxd = new Vector3f();
      this.cxe = new Vector3f();
   }

   public void a(Vector3f var1, int var2, FloatBuffer var3) {
      int var4 = var2 / 3;
      int var5 = var4 * 5;
      if (var4 % 2 == 0) {
         this.cxb.set(var5, var3);
         this.cxc.set(var5 + 5, var3);
         this.cxd.set(var5 + 10, var3);
      } else {
         this.cxb.set(var5 + 5, var3);
         this.cxc.set(var5, var3);
         this.cxd.set(var5 + 10, var3);
      }

      this.cxc.sub(this.cxb, var1);
      this.cxd.sub(this.cxb, this.cxe);
      float var6 = var1.y * this.cxe.z - var1.z * this.cxe.y;
      float var7 = var1.z * this.cxe.x - var1.x * this.cxe.z;
      float var8 = var1.x * this.cxe.y - var1.y * this.cxe.x;
      var1.set(var6, var7, var8).normalize();
   }
}
