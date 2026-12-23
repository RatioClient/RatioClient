package net.badlion.clientcommon.util;
import mc.*;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL43;

public class cr {
   int aAT;
   int size;
   int width;
   int height;

   public cr(int var1, int var2, int var3) {
      this.size = var1;
      this.width = var2;
      this.height = var3;
      this.aAT = GL11.glGenTextures();
      GL11.glBindTexture(35866, this.aAT);
      GL11.glTexParameteri(35866, 10241, 9728);
      GL11.glTexParameteri(35866, 10240, 9728);
      GL11.glTexParameterf(35866, 33082, 0.0F);
      GL11.glTexParameterf(35866, 34049, 0.0F);
      GL11.glTexParameteri(35866, 33085, 0);
      GL12.glTexImage3D(35866, 0, 32856, var2, var3, var1, 0, 32993, 5121, (ByteBuffer)null);
      GL11.glBindTexture(35866, 0);
   }

   public void ce(int var1, int var2) {
      GL43.glCopyImageSubData(var1, 3553, 0, 0, 0, 0, this.aAT, 35866, 0, 0, 0, var2, this.width, this.height, 1);
   }

   public void bind() {
      GL11.glBindTexture(35866, this.aAT);
   }

   public int getSize() {
      return this.size;
   }
}
