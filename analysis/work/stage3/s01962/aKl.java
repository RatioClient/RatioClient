package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.GL31;

public class aKl {
   public static final boolean aAo = !db.iW.aeB() && db.iW.aeV();
   public static final boolean cKt = db.iW.aeB() || db.iW.aeV();

   private aKl() {
   }

   public static void glCopyBufferSubData(int var0, int var1, long var2, long var4, long var6) {
      if (aAo) {
         ARBCopyBuffer.glCopyBufferSubData(var0, var1, var2, var4, var6);
      } else {
         GL31.glCopyBufferSubData(var0, var1, var2, var4, var6);
      }
   }
}
