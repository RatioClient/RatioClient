package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class aKr {
   private final int unpackSkipPixels = GL11.glGetInteger(3316);
   private final int unpackSkipRows = GL11.glGetInteger(3315);
   private final int unpackRowLength = GL11.glGetInteger(3314);
   private final int unpackAlignment = GL11.glGetInteger(3317);
   private final int packAlignment = GL11.glGetInteger(3333);

   public void bDV() {
      this.X(this.unpackSkipPixels, this.unpackSkipRows, this.unpackRowLength, this.unpackAlignment);
   }

   public void X(int var1, int var2, int var3, int var4) {
      GL11.glPixelStorei(3316, var1);
      GL11.glPixelStorei(3315, var2);
      GL11.glPixelStorei(3314, var3);
      GL11.glPixelStorei(3317, var4);
   }

   public void bDW() {
      this.iN(this.packAlignment);
   }

   public void iN(int var1) {
      GL11.glPixelStorei(3333, var1);
   }
}
