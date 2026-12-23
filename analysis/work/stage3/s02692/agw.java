package net.badlion.a;
import mc.*;

import org.joml.Vector3d;

public class agw {
   public static final agw bdH = new agw(0.0, 0.0, 0.0, 0.0F, 0.0F);
   public Vector3d bdI = new Vector3d(0.0, 0.0, 0.0);
   public agu bdJ = new agu(0.0F, 0.0F);

   public agw() {
   }

   public agw(Vector3d var1, agu var2) {
      this.bdI = var1;
      this.bdJ = var2;
   }

   public agw(double var1, double var3, double var5, float var7, float var8) {
      this.bdI.set(var1, var3, var5);
      this.bdJ.set(var7, var8);
   }

   public agw(double var1, double var3, double var5, float var7, float var8, float var9) {
      this.bdI.set(var1, var3, var5);
      this.bdJ.set(var7, var8, var9);
   }

   public void a(agw var1) {
      this.bdI.set(var1.bdI);
      this.bdJ.set(var1.bdJ);
   }

   public void b(agw var1) {
      this.bdI.set(var1.bdI.x, var1.bdI.y, var1.bdI.z);
      this.bdJ.set(var1.bdJ.aAc(), var1.bdJ.aAd(), var1.bdJ.aAe());
   }
}
