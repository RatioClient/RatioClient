package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;

public class Ps extends Pk<FloatBuffer> {
   private final boolean aFG;

   public Ps(String var1) {
      this(var1, false);
   }

   public Ps(String var1, boolean var2) {
      super(var1);
      this.aFG = var2;
   }

   protected void e(int var1, FloatBuffer var2) {
      db.jh.glUniformMatrix4(var1, this.aFG, var2);
   }
}
