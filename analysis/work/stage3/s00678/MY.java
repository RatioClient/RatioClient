package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

class MY implements Runnable {
   MY(MX var1) {
      this.azZ = var1;
   }

   @Override
   public void run() {
      GL15.glDeleteBuffers(MX.b(this.azZ));
      if (MX.c(this.azZ)) {
         GL30.glDeleteVertexArrays(MX.d(this.azZ));
      }
   }
}
