package net.badlion.clientcommon.manager.buffer;
import mc.*;

import java.nio.ByteBuffer;
import net.badlion.a.LW;
import net.badlion.a.aKl;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.util.glu.GLU;

public class c extends a {
   private static final int asM = 128000;
   int asN;
   int size;
   int asO;
   public boolean deleted;
   static int asP = GL15.glGenBuffers();
   static boolean debug = false;
   boolean asQ;
   Runnable asR;
   private final String owner;

   public c(String var1, Runnable var2) {
      this(var1, true, 1000000, var2);
   }

   public c(String var1) {
      this(var1, true, 1000000, null);
   }

   public c(String var1, boolean var2) {
      this(var1, var2, 1000000, null);
   }

   public c(String var1, int var2) {
      this(var1, true, var2, null);
   }

   public c(String var1, boolean var2, int var3, Runnable var4) {
      this.owner = var1;
      this.asQ = var2;
      if (var2) {
         this.asO = GL30.glGenVertexArrays();
      }

      this.asN = GL15.glGenBuffers();
      if (var2) {
         GL30.glBindVertexArray(this.asO);
      }

      this.size = var3;
      GL15.glBindBuffer(34962, this.asN);
      if (this.asQ) {
         if (var4 != null) {
            var4.run();
            this.asR = var4;
         } else {
            LW.MX();
         }
      }

      GL15.glBufferData(34962, this.size, 35044);
      GL15.glBindBuffer(34962, db.iW.aeJ());
      if (var2) {
         GL30.glBindVertexArray(db.iW.aeI());
      }

      this.Mw();
      db.getInstance().fp().gj().b(this.owner, var3);
   }

   @Override
   public void a(ByteBuffer var1, int var2) {
      if (!this.deleted) {
         if (var2 + var1.limit() > this.size) {
            this.bE(var2 + var1.limit());
         }

         GL15.glBindBuffer(34962, this.asN);
         GL15.glBufferSubData(34962, var2, var1);
         GL15.glBindBuffer(34962, db.iW.aeJ());
         this.Mw();
      }
   }

   @Override
   public void r(int var1, int var2, int var3) {
      if (!this.deleted) {
         int var4 = var2 - var1;
         if (var4 != 0) {
            if (var3 + var4 > this.size) {
               this.bE(var3 + var4);
            }

            int var5 = var3 + var4;
            boolean var6 = var3 >= var1 && var3 <= var2 || var5 >= var1 && var5 <= var2 || var3 <= var2 && var5 >= var2;
            if (!var6) {
               GL15.glBindBuffer(36662, this.asN);
               GL15.glBindBuffer(36663, this.asN);
               aKl.glCopyBufferSubData(36662, 36663, var1, var3, var4);
               this.Mw();
            } else {
               int var7;
               int var8;
               byte var9;
               if (var3 < var1) {
                  var7 = var1;
                  var8 = var3;
                  var9 = 1;
               } else {
                  var7 = var2 - Math.min(100000, var4);
                  var8 = var5 - Math.min(100000, var4);
                  var9 = -1;
               }

               while (var4 > 0) {
                  int var10 = 100000;
                  if (var4 < 100000) {
                     var10 = var4;
                     var4 = 0;
                  } else {
                     var4 -= 100000;
                  }

                  GL15.glBindBuffer(36662, this.asN);
                  GL15.glBindBuffer(36663, asP);
                  aKl.glCopyBufferSubData(36662, 36663, var7, 0L, var10);
                  this.Mw();
                  GL15.glBindBuffer(36662, asP);
                  GL15.glBindBuffer(36663, this.asN);
                  aKl.glCopyBufferSubData(36662, 36663, 0L, var8, var10);
                  this.Mw();
                  GL15.glBufferData(36662, 100000L, 35044);
                  if (var4 < 100000 && var9 == -1) {
                     var7 -= var4;
                     var8 -= var4;
                  } else {
                     var7 += var10 * var9;
                     var8 += var10 * var9;
                  }
               }
            }

            GL15.glBindBuffer(36662, 0);
            GL15.glBindBuffer(36663, 0);
            this.Mw();
         }
      }
   }

   public void bE(int var1) {
      if (!this.deleted) {
         int var2 = var1 - this.size;
         if (var2 < 128000) {
            var1 = this.size + 128000;
            var2 = 128000;
         }

         db.getInstance().fp().gj().b(this.owner, var2);
         int var3 = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, var3);
         GL15.glBufferData(34962, var1, 35044);
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(36662, this.asN);
         GL15.glBindBuffer(36663, var3);
         aKl.glCopyBufferSubData(36662, 36663, 0L, 0L, this.size);
         GL15.glBindBuffer(36662, 0);
         GL15.glBindBuffer(36663, 0);
         GL15.glDeleteBuffers(this.asN);
         this.Mw();
         this.size = var1;
         this.asN = var3;
         if (this.asQ) {
            GL30.glBindVertexArray(this.asO);
         }

         GL15.glBindBuffer(34962, this.asN);
         if (this.asQ) {
            if (this.asR != null) {
               this.asR.run();
            } else {
               LW.MX();
            }
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         if (this.asQ) {
            GL30.glBindVertexArray(db.iW.aeI());
         }

         this.Mw();
      }
   }

   public void Mw() {
      int var1;
      if (debug) {
         while ((var1 = GL11.glGetError()) != 0) {
            String var2 = GLU.gluErrorString(var1);
            System.out.println("########## GL BufferManager ERROR ##########");
            System.out.println(var1 + " message " + var2);
            StackTraceElement[] var3 = Thread.currentThread().getStackTrace();
            if (var3[2].toString().contains("shiftData")) {
               GL15.glBindBuffer(34962, this.asN);
               int var4 = GL15.glGetBufferParameteri(34962, 34660);
               System.out.println("size:" + var4);
               GL15.glBindBuffer(34962, db.iW.aeJ());
            }

            System.out.println(var3[2]);
            System.out.println(var3[3]);
            System.out.println(var3[4]);
         }
      }
   }

   public void delete() {
      this.deleted = true;
      GL15.glDeleteBuffers(this.asN);
      db.getInstance().fp().gj().c(this.owner, this.size);
      if (this.asQ) {
         GL30.glDeleteVertexArrays(this.asO);
      }
   }

   public int Mx() {
      return this.asN;
   }

   public void bind() {
      if (this.asQ) {
         GL30.glBindVertexArray(this.asO);
      }
   }

   public void My() {
      if (this.asQ) {
         GL30.glBindVertexArray(db.iW.aeI());
      }

      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   static {
      GL15.glBindBuffer(34962, asP);
      GL15.glBufferData(34962, 100000L, 35044);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }
}
