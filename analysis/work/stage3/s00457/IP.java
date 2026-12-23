package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class IP {
   private int alI = GL11.glGenTextures();
   private int width;
   private int height;

   public IP() {
      db.iW.cw(this.alI);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10241, 9728);
      db.iW.cw(0);
   }

   public void setWidth(int var1) {
      this.width = var1;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public int Da() {
      return this.alI;
   }

   public void free() {
      if (db.minecraft.isMainThread()) {
         GL11.glDeleteTextures(this.alI);
      } else {
         db.minecraft.q(() -> GL11.glDeleteTextures(this.alI));
      }

      this.alI = -1;
   }
}
