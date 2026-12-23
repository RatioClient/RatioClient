package net.badlion.a;
import mc.*;

import org.joml.Vector3f;
import org.joml.Vector4f;

@aNJ
public class aOf {
   private Vector3f translate;
   private Vector4f rotate;
   private Vector3f scale;

   public aOf(Vector3f var1) {
      this.translate = var1;
   }

   public aOf() {
   }

   public Vector3f bIH() {
      return this.translate;
   }

   public Vector4f bII() {
      return this.rotate;
   }

   public Vector3f bIJ() {
      return this.scale;
   }

   public void j(Vector3f var1) {
      this.translate = var1;
   }

   public void h(Vector4f var1) {
      this.rotate = var1;
   }

   public void k(Vector3f var1) {
      this.scale = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOf)) {
         return false;
      } else {
         aOf var2 = (aOf)var1;
         if (!var2.G(this)) {
            return false;
         } else {
            Vector3f var3 = this.bIH();
            Vector3f var4 = var2.bIH();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               Vector4f var5 = this.bII();
               Vector4f var6 = var2.bII();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  Vector3f var7 = this.bIJ();
                  Vector3f var8 = var2.bIJ();
                  return var7 == null ? var8 == null : var7.equals(var8);
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOf;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      Vector3f var3 = this.bIH();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      Vector4f var4 = this.bII();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      Vector3f var5 = this.bIJ();
      return var2 * 59 + (var5 == null ? 43 : var5.hashCode());
   }

   @Override
   public String toString() {
      return "PerspectiveData(translate=" + this.bIH() + ", rotate=" + this.bII() + ", scale=" + this.bIJ() + ")";
   }
}
