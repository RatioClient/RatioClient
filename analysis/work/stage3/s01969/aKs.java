package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL15;

public class aKs {
   private final net.badlion.clientcommon.util.aK amP;
   private final float[] cJR;
   private final int anx;
   private int cKx = 0;
   private int cKy;

   public aKs() {
      this(1024, 1024);
   }

   public aKs(int var1, int var2) {
      this.amP = new net.badlion.clientcommon.util.aK(var2);
      this.cJR = new float[var1];
      this.anx = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.anx);
      GL15.glBufferData(34962, this.amP.bBz().capacity(), 35048);
      this.cKy = this.amP.bBz().capacity();
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void gJ() {
      this.bDX();
      this.amP.flip();
   }

   public void bind() {
      this.hE(false);
   }

   public void hE(boolean var1) {
      int var2 = this.amP.bBz().limit();
      GL15.glBindBuffer(34962, this.anx);
      if (this.cKy >= var2 && (!var1 || this.cKy == var2)) {
         GL15.glBufferSubData(34962, 0L, this.amP.bBz());
      } else {
         GL15.glBufferData(34962, this.amP.bBz(), 35048);
         this.cKy = var2;
      }
   }

   public void My() {
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void clear() {
      this.amP.clear();
   }

   public void ed(float var1) {
      this.cJR[this.cKx++] = var1;
      if (this.cKx >= this.cJR.length) {
         this.bDX();
      }
   }

   public void d(float... var1) {
      for (float var5 : var1) {
         this.ed(var5);
      }
   }

   private void bDX() {
      if (this.cKx > 0) {
         this.amP.a(this.cJR, 0, this.cKx);
         this.cKx = 0;
      }
   }
}
