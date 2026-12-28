package net.badlion.a;
import mc.*;


import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;

public class Pr extends Pk<Matrix4f> {






   private final FloatBuffer aFF = BufferUtils.createFloatBuffer(16);
   private final boolean aFG;

   public Pr(String var1) {
      this(var1, false);
   }

   public Pr(String var1, boolean var2) {
      super(var1);
      this.aFG = var2;
   }

   protected void b(int var1, Matrix4f var2) {
      var2.get(this.aFF);
      ((Buffer)this.aFF).rewind();
      db.jh.glUniformMatrix4(var1, this.aFG, this.aFF);
   }

   protected void d(int var1, Matrix4f var2) {
      this.b(var1, var2);
   }
}
