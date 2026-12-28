package net.badlion.a;
import mc.*;


import org.joml.Vector4f;
import org.lwjgl.opengl.GL20;

public class Pv extends Pk<Vector4f> {






   public Pv(String var1) {
      super(var1);
   }

   public void x(float var1, float var2, float var3, float var4) {
      for (Integer var6 : this.aFA) {
         this.a(var6, var1, var2, var3, var4);
      }
   }

   protected void a(int var1, Vector4f var2) {
      this.a(var1, var2.x, var2.y, var2.z, var2.w);
   }

   protected void d(int var1, Vector4f var2) {
      this.a(var1, var2);
   }

   protected void a(int var1, Float var2, Float var3, Float var4, Float var5) {
      GL20.glUniform4f(var1, var2, var3, var4, var5);
   }
}
