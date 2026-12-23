package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.ARBSync;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GLSync;

public class aKn {
   private static final boolean cKu = db.iW.aeC();
   private static final boolean aAo = db.iW.aeU();

   public static GLSync bDR() {
      if (cKu) {
         return GL32.glFenceSync(37143, 0);
      } else {
         return aAo ? ARBSync.glFenceSync(37143, 0) : null;
      }
   }

   public static int a(GLSync var0) {
      if (cKu) {
         return GL32.glGetSynci(var0, 37140);
      } else {
         return aAo ? ARBSync.glGetSynci(var0, 37140) : -1;
      }
   }

   public static void glDeleteSync(GLSync var0) {
      if (cKu) {
         GL32.glDeleteSync(var0);
      } else if (aAo) {
         ARBSync.glDeleteSync(var0);
      }
   }
}
