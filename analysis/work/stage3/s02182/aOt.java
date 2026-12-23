package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class aOt extends aOq implements UO {
   private final pr cUc;

   public aOt(pr var1) {
      super(var1);
      this.cUc = var1;
   }

   @NotNull
   @Override
   public Vg cI(int var1) {
      zx var2 = this.cUc.p(var1);
      return var2 == null ? aOE.cUp : var2.getBadlionItemStack();
   }

   @Override
   public XX Yl() {
      if (!(this.cUc instanceof vo)) {
         return null;
      } else {
         alz var1 = ((vo)this.cUc).cm();
         return var1 == null ? null : new aQE(var1);
      }
   }

   @Override
   public float Ym() {
      return this.cUc.aI;
   }

   @Override
   public float Yn() {
      return this.cUc.aJ;
   }

   @Override
   public int Yo() {
      return this.cUc.ax;
   }

   @Override
   public Vector3dc bY(float var1) {
      aui var2 = this.cUc.d(var1);
      return new Vector3d(var2.a, var2.b, var2.c);
   }

   @Override
   public Vector3dc Yp() {
      return net.badlion.clientcommon.util.bi.cGQ;
   }

   @Override
   public float bZ(float var1) {
      return 0.0F;
   }

   @Override
   public boolean Yq() {
      return false;
   }

   @Override
   public float Yr() {
      return 0.0F;
   }

   @Override
   public boolean Ys() {
      return false;
   }

   @Override
   public boolean Yt() {
      return false;
   }

   @Override
   public boolean Yu() {
      return this.cUc.bJ();
   }

   @Override
   public float ca(float var1) {
      return 90.0F;
   }

   @Override
   public UA Yv() {
      if (this.cUc instanceof wn) {
         wn var1 = (wn)this.cUc;
         return UA.rotationToSleepDirection(var1.ce());
      } else {
         return UA.UP;
      }
   }

   @Override
   public float Yw() {
      return this.cUc.aS();
   }

   @Override
   public boolean Yx() {
      return false;
   }

   @Override
   public float Yy() {
      return this.cUc.aL;
   }

   @Override
   public float Yz() {
      return this.cUc.aK;
   }

   @Override
   public float cb(float var1) {
      return this.cUc.aC - this.cUc.aB * (1.0F - var1);
   }

   @Override
   public float cc(float var1) {
      return this.cUc.aA + (this.cUc.aB - this.cUc.aA) * var1;
   }

   @Override
   public boolean YA() {
      return this.cUc.ai();
   }

   @Override
   public float YB() {
      return this.cUc.bu();
   }

   @Override
   public boolean YC() {
      return false;
   }

   @Override
   public float cd(float var1) {
      return this.cUc.l(var1);
   }
}
