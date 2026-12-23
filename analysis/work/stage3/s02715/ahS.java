package net.badlion.a;
import mc.*;

import org.joml.Vector3d;
import org.joml.Vector3dc;

public final class ahS {
   private ahS() {
   }

   public static Vector3dc a(Vector3dc var0, Vector3dc var1, Vector3dc var2, float var3) {
      double var4 = (1.0F - var3) * (1.0F - var3) * var0.x() + (1.0F - var3) * 2.0F * var3 * var1.x() + var3 * var3 * var2.x();
      double var6 = (1.0F - var3) * (1.0F - var3) * var0.y() + (1.0F - var3) * 2.0F * var3 * var1.y() + var3 * var3 * var2.y();
      double var8 = (1.0F - var3) * (1.0F - var3) * var0.z() + (1.0F - var3) * 2.0F * var3 * var1.z() + var3 * var3 * var2.z();
      return new Vector3d(var4, var6, var8);
   }

   public static Vector3dc a(Vector3dc var0, Vector3dc var1, Vector3dc var2, Vector3dc var3, float var4) {
      double var5 = (1.0F - var4) * (1.0F - var4) * (1.0F - var4) * var0.x()
         + (1.0F - var4) * (1.0F - var4) * 3.0F * var4 * var1.x()
         + (1.0F - var4) * 3.0F * var4 * var4 * var2.x()
         + var4 * var4 * var4 * var3.x();
      double var7 = (1.0F - var4) * (1.0F - var4) * (1.0F - var4) * var0.y()
         + (1.0F - var4) * (1.0F - var4) * 3.0F * var4 * var1.y()
         + (1.0F - var4) * 3.0F * var4 * var4 * var2.y()
         + var4 * var4 * var4 * var3.y();
      double var9 = (1.0F - var4) * (1.0F - var4) * (1.0F - var4) * var0.z()
         + (1.0F - var4) * (1.0F - var4) * 3.0F * var4 * var1.z()
         + (1.0F - var4) * 3.0F * var4 * var4 * var2.z()
         + var4 * var4 * var4 * var3.z();
      return new Vector3d(var5, var7, var9);
   }
}
