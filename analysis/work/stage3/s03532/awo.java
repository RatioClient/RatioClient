package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;

public class awo implements awn {
   private static final ByteBuffer cki = ByteBuffer.allocateDirect(9216);
   private final awp ckj;
   private final int aaS;

   awo(awp var1) {
      this.ckj = var1;
      this.aaS = GL11.glGenTextures();
      short var2 = 768;
      GL11.glBindTexture(3553, this.aaS);
      GL11.glTexImage2D(3553, 0, 6408, var2, var2, 0, 6408, 5121, (IntBuffer)null);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10242, 33069);
      GL11.glTexParameteri(3553, 10243, 33069);
      GL11.glBindTexture(3553, 0);
   }

   public void b(int var1, int var2, int[] var3) {
      ((Buffer)cki).clear();
      cki.asIntBuffer().put(var3);
      ((Buffer)cki).rewind();
      GL11.glPixelStorei(3314, 48);
      GL11.glPixelStorei(3317, 4);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glBindTexture(3553, this.aaS);
      GL11.glTexSubImage2D(3553, 0, var1 * 48, var2 * 48, 48, 48, 6408, 5121, cki);
      GL11.glPixelStorei(3314, 0);
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   public int Da() {
      return this.aaS;
   }

   @Override
   public void cleanUp() {
      GL11.glDeleteTextures(this.aaS);
   }

   @Override
   public void recycle() {
      this.ckj.a(this);
   }
}
