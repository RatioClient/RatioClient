package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector4f;

public class Pb {
   private final Matrix4f aET;
   private final Vector4f[] aEU;

   public Pb(Matrix4f var1) {
      this.aET = var1;
      this.aEU = this.Sm();
   }

   private Vector4f[] Sm() {
      Vector4f[] var1 = new Vector4f[]{
         new Vector4f(-1.0F, -1.0F, -1.0F, 1.0F),
         new Vector4f(1.0F, -1.0F, -1.0F, 1.0F),
         new Vector4f(1.0F, 1.0F, -1.0F, 1.0F),
         new Vector4f(-1.0F, 1.0F, -1.0F, 1.0F),
         new Vector4f(-1.0F, -1.0F, 1.0F, 1.0F),
         new Vector4f(1.0F, -1.0F, 1.0F, 1.0F),
         new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
         new Vector4f(-1.0F, 1.0F, 1.0F, 1.0F)
      };

      for (Vector4f var5 : var1) {
         this.b(var5);
      }

      return var1;
   }

   public Vector4f[] I(float var1, float var2) {
      return new Vector4f[]{
         this.aEU[0].lerp(this.aEU[4], var1, new Vector4f()),
         this.aEU[1].lerp(this.aEU[5], var1, new Vector4f()),
         this.aEU[2].lerp(this.aEU[6], var1, new Vector4f()),
         this.aEU[3].lerp(this.aEU[7], var1, new Vector4f()),
         this.aEU[0].lerp(this.aEU[4], var2, new Vector4f()),
         this.aEU[1].lerp(this.aEU[5], var2, new Vector4f()),
         this.aEU[2].lerp(this.aEU[6], var2, new Vector4f()),
         this.aEU[3].lerp(this.aEU[7], var2, new Vector4f())
      };
   }

   public Vector4f bP(float var1) {
      Vector4f var2 = new Vector4f(0.0F, 0.0F, -1.0F, 1.0F);
      Vector4f var3 = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);
      var2 = this.b(var2);
      var3 = this.b(var3);
      return var2.lerp(var3, var1);
   }

   public float bQ(float var1) {
      Vector4f var2 = new Vector4f(0.0F, 0.0F, -1.0F, 1.0F);
      Vector4f var3 = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);
      var2 = this.b(var2);
      var3 = this.b(var3);
      float var4 = var2.distance(var3);
      return var1 / var4;
   }

   public Vector4f b(Vector4f var1) {
      this.aET.transform(var1);
      var1.div(var1.w);
      var1.w = 1.0F;
      return var1;
   }
}
