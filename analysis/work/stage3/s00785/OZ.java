package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class OZ {
   private final int width;
   private final int height;
   private final int Wf;
   private final int aEN;

   public OZ(int var1, int var2, int var3, int var4) {
      this.width = var3;
      this.height = var4;
      this.Wf = var2;
      this.aEN = this.cp(var1);
   }

   public void cleanUp() {
      GL30.glDeleteFramebuffers(this.aEN);
   }

   public void Sb() {
      GL30.glBindFramebuffer(36160, this.aEN);
      GL11.glClear(16640);
      GL11.glViewport(0, 0, this.width, this.height);
      GL20.glDrawBuffers(0);
   }

   public void Sc() {
      int var1 = db.minecraft.Vv().getId();
      GL30.glBindFramebuffer(36160, var1 == -1 ? 0 : var1);
      if (var1 != -1 && var1 != 0) {
         GL11.glViewport(0, 0, db.minecraft.Vv().getWidth(), db.minecraft.Vv().getHeight());
      }

      GL20.glDrawBuffers(36064);
   }

   private int cp(int var1) {
      int var2 = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(36160, var2);
      GL30.glFramebufferTextureLayer(36160, 36096, var1, 0, this.Wf);
      GL20.glDrawBuffers(0);
      GL30.glBindFramebuffer(36160, db.minecraft.VY());
      return var2;
   }
}
