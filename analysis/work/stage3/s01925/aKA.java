package net.badlion.a;
import mc.*;

import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3ic;

public final class aKA {
   private aKA() {
      throw new IllegalStateException();
   }

   public static Vector2d m(Vector3dc var0) {
      return new Vector2d(var0.x(), var0.z());
   }

   public static XH c(Vector3ic var0) {
      return new XH(var0.x(), var0.y(), var0.z());
   }

   public static Vector3d a(Vector3d var0, float var1) {
      float var2 = (float)XG.cos(var1);
      float var3 = (float)XG.sin(var1);
      double var4 = var0.x() * var2 + var0.z() * var3;
      double var6 = var0.z() * var2 - var0.x() * var3;
      var0.x = var4;
      var0.z = var6;
      return var0;
   }
}
