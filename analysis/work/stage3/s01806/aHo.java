package net.badlion.a;
import mc.*;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public class aHo {
   public int cAr;
   public Vector3f cAm;
   public Quaternionf cAv;

   public aHo() {
   }

   public aHo(Vector3f var1, Vector3f var2) {
      this.cAm = new Vector3f(var1);
      this.cAv = new Quaternionf(var2.x, var2.y, var2.z, 0.0F);
   }

   public aHo a(aHo var1) {
      this.cAr = var1.cAr;
      Vector3f var2 = this.cAm;
      if (var2 == null) {
         this.cAm = new Vector3f(var1.cAm);
      } else {
         var2.set(var1.cAm);
      }

      Quaternionf var3 = this.cAv;
      Quaternionf var4 = var1.cAv;
      if (var3 == null) {
         this.cAv = new Quaternionf(var4.x, var4.y, var4.z, var4.w);
      } else {
         var3.set(var4.x, var4.y, var4.z, var4.w);
      }

      return this;
   }

   public static aHo a(aHo var0, aHo var1, float var2, aHo var3) {
      var3.a(var0);
      var3.cAr = var0.cAr;
      Vector3f var4 = var3.cAm;
      if (var4 == null) {
         var4 = new Vector3f();
      }

      var3.cAm = var0.cAm.lerp(var1.cAm, var2, var4);
      Quaternionf var5 = var3.cAv;
      if (var5 == null) {
         var5 = new Quaternionf();
      }

      var3.cAv = var0.cAv.slerp(var1.cAv, var2, var5);
      return var3;
   }

   public static aHo a(aHo var0, aHo var1, float var2) {
      return a(var0, var1, var2, new aHo());
   }
}
