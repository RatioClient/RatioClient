package net.badlion.a;
import mc.*;

import org.joml.AxisAngle4f;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4f;

public abstract class aHF {
   @aBP
   protected double x;
   @aBP
   protected double y;
   @aBP
   protected double z;
   @aBP
   private net.badlion.clientcommon.util.U color;
   protected transient Vector3f topLeft;
   protected transient Vector3f bottomLeft;
   protected transient Vector3f bottomRight;
   protected transient Vector3f topRight;
   protected transient Xk blockPos;
   protected transient float size = 1.0F;

   public aHF(double var1, double var3, double var5, net.badlion.clientcommon.util.U var7) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
      this.color = var7;
   }

   public net.badlion.clientcommon.util.U Ay() {
      return this.color;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double lg() {
      return this.z;
   }

   public float getSize() {
      return this.size;
   }

   public void b(Vector3d var1) {
      this.x = var1.x;
      this.y = var1.y;
      this.z = var1.z;
   }

   public void G(double var1, double var3, double var5) {
      this.x = var1;
      this.y = var3;
      this.z = var5;
   }

   public Xk awn() {
      if (this.blockPos == null) {
         this.blockPos = db.minecraft.Vr().T((int)this.x, (int)this.y, (int)this.z);
      }

      return this.blockPos;
   }

   public void cO(float var1) {
      this.size = var1;
      this.topLeft = new Vector3f(var1 / 2.0F, var1 / 2.0F, 0.0F);
      this.bottomLeft = new Vector3f(var1 / 2.0F, -var1 / 2.0F, 0.0F);
      this.bottomRight = new Vector3f(-var1 / 2.0F, -var1 / 2.0F, 0.0F);
      this.topRight = new Vector3f(-var1 / 2.0F, var1 / 2.0F, 0.0F);
      float var2 = 0.0F;
      float var3 = (float)Math.toRadians(-90.0);
      if (db.minecraft.kA() != null) {
         var2 = (float)Math.toRadians(-db.minecraft.getRenderManager().getPlayerViewY());
         var3 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
      }

      Quaternionf var4 = new Quaternionf(new AxisAngle4f(var2, 0.0F, 1.0F, 0.0F));
      Quaternionf var5 = new Quaternionf(new AxisAngle4f(var3, 1.0F, 0.0F, 0.0F));
      float var6 = (float)db.minecraft.getRenderManager().acs();
      float var7 = (float)db.minecraft.getRenderManager().act();
      float var8 = (float)db.minecraft.getRenderManager().acu();
      Vector3f var9 = new Vector3f(var6, var7, var8);
      Vector3f var10 = new Vector3f((float)this.x, (float)this.y, (float)this.z);
      this.topLeft.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.bottomLeft.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.bottomRight.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.topRight.rotate(var5).rotate(var4).add(var10).sub(var9);
   }

   public void cM(float var1) {
      Vector4f var2 = new Vector4f(this.Ay().getRed() / 255.0F, this.Ay().getGreen() / 255.0F, this.Ay().getBlue() / 255.0F, var1);
      db.ja.A(this.topLeft.x, this.topLeft.y, this.topLeft.z).b(0.0, 0.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(this.bottomLeft.x, this.bottomLeft.y, this.bottomLeft.z).b(0.0, 1.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(this.bottomRight.x, this.bottomRight.y, this.bottomRight.z).b(1.0, 1.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
      db.ja.A(this.topRight.x, this.topRight.y, this.topRight.z).b(1.0, 0.0).B(var2.x, var2.y, var2.z, var2.w).endVertex();
   }

   public abstract String getTexture();
}
