package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL20;

public class Pl extends Pk<Boolean> {
   public Pl(String var1) {
      super(var1);
   }

   protected void b(int var1, Boolean var2) {
      GL20.glUniform1f(var1, var2 ? 1.0F : 0.0F);
   }
}
