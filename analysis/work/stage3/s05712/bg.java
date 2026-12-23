package net.badlion.clientcommon.util;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.db;
import org.lwjgl.opengl.GL15;

public class bg {
   private final bg.a cGG;
   private final int target;
   private final int anx;
   private final int cGH;
   private final float cGI;
   private long cGJ = -1L;

   public bg(int var1, int var2, int var3, float var4, int var5) {
      this.target = var1;
      this.anx = var2;
      this.cGH = var3;
      this.cGI = var4;
      this.cGJ = var5 == 0 ? -1L : var5;
      this.cGG = bg.a.getBufferObjectType(var1);
      if (var1 != 34962 && var1 != 34963 && var1 != 37074) {
         throw new RuntimeException("Unsupported target: " + this.target);
      }
   }

   public bg(int var1, int var2) {
      this(var1, var2, 0.75F);
   }

   public bg(int var1, int var2, float var3) {
      this.target = var1;
      this.anx = GL15.glGenBuffers();
      this.cGH = var2;
      this.cGI = var3;
      this.cGG = bg.a.getBufferObjectType(var1);
   }

   public void h(ByteBuffer var1) {
      GL15.glBindBuffer(this.target, this.anx);
      long var2 = var1.remaining();
      if (this.aI(var2)) {
         GL15.glBufferData(this.target, var1, this.cGH);
         this.cGJ = var2;
      } else {
         GL15.glBufferSubData(this.target, 0L, var1);
      }
   }

   public void b(IntBuffer var1) {
      GL15.glBindBuffer(this.target, this.anx);
      long var2 = var1.remaining() * 4L;
      if (this.aI(var2)) {
         GL15.glBufferData(this.target, var1, this.cGH);
         this.cGJ = var2;
      } else {
         GL15.glBufferSubData(this.target, 0L, var1);
      }
   }

   public void d(FloatBuffer var1) {
      GL15.glBindBuffer(this.target, this.anx);
      long var2 = var1.remaining() * 4L;
      if (this.aI(var2)) {
         GL15.glBufferData(this.target, var1, this.cGH);
         this.cGJ = var2;
      } else {
         GL15.glBufferSubData(this.target, 0L, var1);
      }
   }

   public int byK() {
      return this.anx;
   }

   public void delete() {
      GL15.glDeleteBuffers(this.anx);
   }

   public void aWD() {
      GL15.glBindBuffer(this.target, this.anx);
   }

   public void restore() {
      this.cGG.restore();
   }

   private boolean aI(long var1) {
      return this.cGJ == -1L || var1 > this.cGJ || (float)((double)var1 / this.cGJ) < this.cGI;
   }

   private static enum a {
      VERTEX(34962),
      ELEMENT(34963),
      DRAW_INDIRECT(36671),
      SHADER(37074);

      private static final bg.a[] VALUES = values();
      private final int target;

      private a(int var3) {
         this.target = var3;
      }

      public void restore() {
         switch (this) {
            case VERTEX:
               GL15.glBindBuffer(this.target, db.iW.aeJ());
               break;
            case ELEMENT:
               GL15.glBindBuffer(this.target, db.iW.aeK());
         }
      }

      public static bg.a getBufferObjectType(int var0) {
         for (bg.a var4 : VALUES) {
            if (var4.target == var0) {
               return var4;
            }
         }

         throw new RuntimeException("Unsupported buffer target: " + var0);
      }
   }
}
