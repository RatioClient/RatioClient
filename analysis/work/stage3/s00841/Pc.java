package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class Pc {
   private final Vector3f aEV;
   private final Pb aEW;
   private final float aEX;
   private final float aEY;
   private Vector4f aEZ;
   private float minX;
   private float minY;
   private float minZ;
   private float maxX;
   private float maxY;
   private float maxZ;
   private Matrix4f aFa;
   private Matrix4f aFb;

   public Pc(Vector3f var1, Pb var2, float var3, float var4) {
      this.aEV = var1;
      this.aEW = var2;
      this.aEX = var3;
      this.aEY = var4;
      this.Sn();
   }

   private void Sn() {
      Matrix4f var1 = this.Sq();
      Vector4f var2 = var1.transform(this.Sr());
      this.c(var2);
      Vector4f[] var3 = this.aEW.I(this.aEX, this.aEY);

      for (Vector4f var7 : var3) {
         var1.transform(var7);
         this.d(var7);
      }

      this.So();
      this.Sp();
   }

   private void So() {
      float var1 = this.minX - this.aEZ.x;
      float var2 = this.maxX - this.aEZ.x;
      float var3 = this.minY - this.aEZ.y;
      float var4 = this.maxY - this.aEZ.y;
      axb var5 = db.getInstance().getWrapper().getActiveModProfile().getShaders();
      double var6 = var5.bkR();
      float var8 = 16.0F * (float)var6;
      float var9 = this.maxZ - this.minZ;
      var9 = Math.min(var9, var8);
      var9 = Math.max(var9, 384.0F);
      this.aFa = net.badlion.clientcommon.util.bi.bBW().ortho(var1, var2, var3, var4, 0.05F, var9);
   }

   private void Sp() {
      Vector4f var1 = this.Sr();
      Vector3f var2 = net.badlion.clientcommon.util.bi.N(var1.x, var1.y, var1.z);
      Vector3f var3 = this.aEV.add(var2, net.badlion.clientcommon.util.bi.bBQ());
      Vector3f var4 = net.badlion.clientcommon.util.bi.N(0.0F, 1.0F, 0.0F);
      this.aFb = net.badlion.clientcommon.util.bi.bBW().lookAt(var3, var2, var4);
   }

   private Matrix4f Sq() {
      Vector3f var1 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, 0.0F);
      Vector3f var2 = net.badlion.clientcommon.util.bi.N(0.0F, 1.0F, 0.0F);
      return net.badlion.clientcommon.util.bi.bBW().lookAt(this.aEV, var1, var2);
   }

   private void c(Vector4f var1) {
      this.aEZ = var1;
      this.minX = var1.x;
      this.minY = var1.y;
      this.minZ = var1.z;
      this.maxX = var1.x;
      this.maxY = var1.y;
      this.maxZ = var1.z;
   }

   private void d(Vector4f var1) {
      this.minX = Math.min(var1.x, this.minX);
      this.minY = Math.min(var1.y, this.minY);
      this.minZ = Math.min(var1.z, this.minZ);
      this.maxX = Math.max(var1.x, this.maxX);
      this.maxY = Math.max(var1.y, this.maxY);
      this.maxZ = Math.max(var1.z, this.maxZ);
   }

   public Vector4f Sr() {
      return this.aEW.bP(this.aEX + (this.aEY - this.aEX) / 2.0F);
   }

   public Matrix4f Ss() {
      return this.aFa;
   }

   public Matrix4f St() {
      return this.aFb;
   }
}
