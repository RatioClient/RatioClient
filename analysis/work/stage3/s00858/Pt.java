package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.lwjgl.opengl.GL20;

public class Pt extends Pk<Vector2f> {
   public Pt(String var1) {
      super(var1);
   }

   public void K(float var1, float var2) {
      for (Integer var4 : this.aFA) {
         this.a(var4, var1, var2);
      }
   }

   protected void a(int var1, Vector2f var2) {
      this.a(var1, var2.x, var2.y);
   }

   protected void a(int var1, Float var2, Float var3) {
      GL20.glUniform2f(var1, var2, var3);
   }
}
