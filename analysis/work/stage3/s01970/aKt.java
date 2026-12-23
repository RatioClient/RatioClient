package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.SystemUtils;
import org.lwjgl.opengl.ARBVertexArrayObject;
import org.lwjgl.opengl.GL30;

public class aKt {
   private static final boolean aAo = !db.iW.aeA() && db.iW.aeS();
   private static final boolean cKz = SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX;

   public static int bDY() {
      if (aAo) {
         return cKz ? db.jh.glGenVertexArraysAPPLE() : ARBVertexArrayObject.glGenVertexArrays();
      } else {
         return GL30.glGenVertexArrays();
      }
   }

   public static void iO(int var0) {
      if (aAo) {
         if (cKz) {
            db.jh.glBindVertexArrayAPPLE(var0);
            return;
         }

         ARBVertexArrayObject.glBindVertexArray(var0);
      } else {
         GL30.glBindVertexArray(var0);
      }
   }

   public static void iP(int var0) {
      if (aAo) {
         if (cKz) {
            db.jh.glDeleteVertexArraysAPPLE(var0);
            return;
         }

         ARBVertexArrayObject.glDeleteVertexArrays(var0);
      } else {
         GL30.glDeleteVertexArrays(var0);
      }
   }

   public static boolean iQ(int var0) {
      if (aAo) {
         return cKz ? db.jh.glIsVertexArrayAPPLE(var0) : ARBVertexArrayObject.glIsVertexArray(var0);
      } else {
         return GL30.glIsVertexArray(var0);
      }
   }

   public static boolean isSupported() {
      return db.iW.aeA() || aAo;
   }
}
