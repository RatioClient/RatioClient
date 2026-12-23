package net.badlion.a;
import mc.*;

import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class Mz {
   Quaternionf axl = new Quaternionf();
   Quaternionf axm = new Quaternionf();
   Quaternionf axn = new Quaternionf();
   float dK;
   float dL;
   float dM;
   double axo;
   double axp;
   double axq;
   double axr;
   double axs;
   double axt;

   public void a(float var1, Matrix4f var2) {
      net.badlion.clientcommon.util.bj.a(this.axm, var1, this.axl, this.axn);
      Vw var3 = db.minecraft.getRenderManager();
      double var4 = this.axo + (this.axr - this.axo) * var1 - var3.acs();
      double var6 = this.axp + (this.axs - this.axp) * var1 - var3.act();
      double var8 = this.axq + (this.axt - this.axq) * var1 - var3.acu();
      this.axn.get(var2);
      var2.m30((float)var4);
      var2.m31((float)var6);
      var2.m32((float)var8);
      var2.scale(this.dK, this.dL, this.dM);
   }

   public void a(Matrix4f var1, double var2, double var4, double var6) {
      this.axl.set(this.axm);
      this.axo = this.axr;
      this.axp = this.axs;
      this.axq = this.axt;
      var1.getUnnormalizedRotation(this.axm.identity());
      this.axr = var1.m30() + var2;
      this.axs = var1.m31() + var4;
      this.axt = var1.m32() + var6;
      this.dK = Math.sqrt(var1.m00() * var1.m00() + var1.m01() * var1.m01() + var1.m02() * var1.m02());
      this.dL = Math.sqrt(var1.m10() * var1.m10() + var1.m11() * var1.m11() + var1.m12() * var1.m12());
      this.dM = Math.sqrt(var1.m20() * var1.m20() + var1.m21() * var1.m21() + var1.m22() * var1.m22());
   }
}
