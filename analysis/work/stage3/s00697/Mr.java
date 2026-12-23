package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL45;

public class Mr {
   private final int awo;
   private int alI;
   private int awp;
   private final Mp awq;
   private final Runnable awr;
   private int size;
   private final int format;

   public Mr(int var1, int var2, int var3, Runnable var4) {
      this.format = var1;
      this.size = var2;
      this.awo = var3;
      this.alI = GL11.glGenTextures();
      this.awp = GL45.glCreateBuffers();
      this.awq = new Mp(var2);
      this.awr = var4;
      GL45.glNamedBufferStorage(this.awp, var2, 256);
      GL11.glBindTexture(35882, this.alI);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL31.glTexBuffer(35882, var1, this.awp);
      GL11.glBindTexture(35882, 0);
   }

   public int NT() {
      return this.alI;
   }

   public int NU() {
      return this.awp;
   }

   public int bK(int var1) {
      long var2 = this.awq.l(var1);
      if (var2 == -1L) {
         if (!this.bL(var1)) {
            return -1;
         }

         var2 = this.awq.l(var1);
         if (var2 == -1L) {
            throw new RuntimeException("Failed to grow? " + var1);
         }
      }

      return (int)var2;
   }

   private boolean bL(int var1) {
      var1 = Math.max(16384, var1);
      int var2 = this.size + var1;
      if (var2 > this.awo) {
         this.awr.run();
         return false;
      } else {
         int var3 = GL45.glCreateBuffers();
         GL45.glNamedBufferStorage(var3, var2, 256);
         this.awq.bJ(var1);
         GL45.glCopyNamedBufferSubData(this.awp, var3, 0L, 0L, this.size);
         GL15.glDeleteBuffers(this.awp);
         GL11.glBindTexture(35882, this.alI);
         GL31.glTexBuffer(35882, this.format, var3);
         GL11.glBindTexture(35882, 0);
         this.awp = var3;
         this.size = var2;
         return true;
      }
   }

   public void bM(int var1) {
      this.awq.free(var1);
   }

   public void delete() {
      if (this.alI != -1) {
         GL11.glDeleteTextures(this.alI);
         GL15.glDeleteBuffers(this.awp);
         this.alI = -1;
         this.awp = -1;
      }
   }
}
