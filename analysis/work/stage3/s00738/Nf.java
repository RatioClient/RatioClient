package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.GL30;

public class Nf {
   private static final boolean aAo = !db.iW.aeA() && db.iW.aeH();
   public static final int GL_FRAMEBUFFER = aAo ? '赀' : '赀';
   public static final int GL_RENDERBUFFER = aAo ? '赁' : '赁';
   public static final int GL_COLOR_ATTACHMENT0 = aAo ? '賠' : '賠';
   public static final int GL_COLOR_ATTACHMENT1 = aAo ? '賡' : '賡';
   public static final int GL_DEPTH_ATTACHMENT = aAo ? '贀' : '贀';
   public static final int GL_STENCIL_ATTACHMENT = aAo ? '贠' : '贠';
   public static final int GL_STENCIL_INDEX16 = aAo ? '赉' : '赉';
   public static final int GL_DEPTH24_STENCIL8 = aAo ? '裰' : '裰';
   public static final int GL_READ_FRAMEBUFFER = aAo ? '貨' : '貨';
   public static final int GL_DRAW_FRAMEBUFFER = aAo ? '販' : '販';

   private Nf() {
   }

   public static int Qe() {
      return aAo ? ARBFramebufferObject.glGenFramebuffers() : GL30.glGenFramebuffers();
   }

   public static void at(int var0, int var1) {
      if (aAo) {
         ARBFramebufferObject.glBindFramebuffer(var0, var1);
      } else {
         GL30.glBindFramebuffer(var0, var1);
      }
   }

   public static int Qf() {
      return aAo ? ARBFramebufferObject.glGenRenderbuffers() : GL30.glGenRenderbuffers();
   }

   public static void ce(int var0) {
      if (aAo) {
         ARBFramebufferObject.glBindRenderbuffer(GL_RENDERBUFFER, var0);
      } else {
         GL30.glBindRenderbuffer(GL_RENDERBUFFER, var0);
      }
   }

   public static void a(boolean var0, int var1, int var2, int var3, int var4) {
      if (var0) {
         if (aAo) {
            ARBFramebufferObject.glRenderbufferStorageMultisample(GL_RENDERBUFFER, var1, var2, var3, var4);
         } else {
            GL30.glRenderbufferStorageMultisample(GL_RENDERBUFFER, var1, var2, var3, var4);
         }
      } else {
         if (aAo) {
            ARBFramebufferObject.glRenderbufferStorage(GL_RENDERBUFFER, var2, var3, var4);
         } else {
            GL30.glRenderbufferStorage(GL_RENDERBUFFER, var2, var3, var4);
         }
      }
   }

   public static void au(int var0, int var1) {
      if (aAo) {
         ARBFramebufferObject.glFramebufferRenderbuffer(GL_FRAMEBUFFER, var1, GL_RENDERBUFFER, var0);
      } else {
         GL30.glFramebufferRenderbuffer(GL_FRAMEBUFFER, var1, GL_RENDERBUFFER, var0);
      }
   }

   public static void av(int var0, int var1) {
      if (aAo) {
         ARBFramebufferObject.glFramebufferTexture2D(GL_FRAMEBUFFER, var0, 3553, var1, 0);
      } else {
         GL30.glFramebufferTexture2D(GL_FRAMEBUFFER, var0, 3553, var1, 0);
      }
   }

   public static void cf(int var0) {
      if (aAo) {
         ARBFramebufferObject.glDeleteFramebuffers(var0);
      } else {
         GL30.glDeleteFramebuffers(var0);
      }
   }

   public static void cg(int var0) {
      if (aAo) {
         ARBFramebufferObject.glDeleteRenderbuffers(var0);
      } else {
         GL30.glDeleteRenderbuffers(var0);
      }
   }

   public static void b(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (aAo) {
         ARBFramebufferObject.glBlitFramebuffer(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         GL30.glBlitFramebuffer(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   public static boolean isSupported() {
      return db.iW.aeA() || aAo;
   }
}
