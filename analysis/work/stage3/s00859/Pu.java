package net.badlion.a;
import mc.*;

import org.joml.Vector3fc;
import org.lwjgl.opengl.GL20;

public class Pu extends Pk<Vector3fc> {
   public Pu(String var1) {
      super(var1);
   }

   public void m(float var1, float var2, float var3) {
      for (Integer var5 : this.aFA) {
         this.a(var5, var1, var2, var3);
      }
   }

   protected void a(int var1, Vector3fc var2) {
      this.a(var1, var2.x(), var2.y(), var2.z());
   }

   protected void a(int var1, float var2, float var3, float var4) {
      GL20.glUniform3f(var1, var2, var3, var4);
   }
}
