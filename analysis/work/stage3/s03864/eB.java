package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector3f;

public class eB {
   public int index;
   public String name;
   public String pI;
   public eB pJ;
   public Vector3f pK;
   public Vector3f pL;
   public float x;
   public float y;
   public float z;
   public float pA;
   public float pB;
   public float pC;
   public float dK = 1.0F;
   public float dL = 1.0F;
   public float dM = 1.0F;
   public Matrix4f pM = new Matrix4f();
   public Matrix4f pN;
   public Matrix4f pO = new Matrix4f();
   public Matrix4f pP = new Matrix4f();

   public eB(int var1, String var2, String var3, Vector3f var4, Matrix4f var5) {
      this.index = var1;
      this.name = var2;
      this.pI = var3;
      this.pN = var5;
      this.pK = new Vector3f(var5.m30(), var5.m31(), var5.m32());
      this.pL = var4;
      this.pO.set(var5).invert();
   }

   public Matrix4f kh() {
      return this.i(0.0F, 0.0F);
   }

   public Matrix4f i(float var1, float var2) {
      Matrix4f var3 = this.a(new Matrix4f(), var1, var2);
      this.pM.set(var3);
      var3.mul(this.pO);
      return var3;
   }

   public Matrix4f a(Matrix4f var1, float var2, float var3) {
      this.pM.set(this.pP);
      this.pM.translate(this.x, this.y, this.z);
      this.pM.scale(this.dK, this.dL, this.dM);
      if (this.pC != 0.0F) {
         this.pM.rotateZ(this.pC);
      }

      float var4 = this.pB + var2;
      float var5 = this.pA + var3;
      if (var4 != 0.0F) {
         this.pM.rotateY(var4);
      }

      if (var5 != 0.0F) {
         this.pM.rotateX(var5);
      }

      if (this.pJ != null) {
         var1.set(this.pJ.pM);
      }

      return var1.mul(this.pM);
   }

   public void reset() {
      this.x = this.y = this.z = 0.0F;
      this.pA = this.pB = this.pC = 0.0F;
      this.dK = this.dL = this.dM = 1.0F;
   }
}
