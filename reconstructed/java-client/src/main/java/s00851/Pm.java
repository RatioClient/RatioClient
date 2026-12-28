package net.badlion.a;
import mc.*;


import org.lwjgl.opengl.GL20;

public class Pm extends Pk<Float> {






   public Pm(String var1) {
      super(var1);
   }

   protected void d(int var1, Float var2) {
      GL20.glUniform1f(var1, var2);
   }

   protected void a(int var1, Float var2) {
      GL20.glUniform1f(var1, var2);
   }
}
