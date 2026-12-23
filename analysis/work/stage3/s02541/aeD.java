package net.badlion.a;
import mc.*;

import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL43;

public class aeD {
   public static final boolean bad = db.iW.aeF();
   public static final boolean bae = db.iW.aeC();
   private final net.badlion.clientcommon.util.aM baf = new net.badlion.clientcommon.util.aM(128);
   private final net.badlion.clientcommon.util.aM bag = new net.badlion.clientcommon.util.aM(128);
   private final net.badlion.clientcommon.util.aJ bah = new net.badlion.clientcommon.util.aJ(128);
   private final net.badlion.clientcommon.util.aM bai = new net.badlion.clientcommon.util.aM(128);
   private boolean baj = false;
   private net.badlion.clientcommon.util.bg bak;
   private boolean bal;

   public void eO(boolean var1) {
      this.bal = var1;
      if (!var1) {
         this.baf.clear();
         this.bag.clear();
         this.bah.clear();
         this.bai.clear();
      }
   }

   public void eP(boolean var1) {
      this.baj = var1;
   }

   public boolean auJ() {
      return this.baj;
   }

   public void g(int[] var1) {
      if (bad) {
         this.baf.h(var1, 0, var1.length);
      } else {
         for (int var2 = 0; var2 < var1.length / 5; var2++) {
            this.bag.addInt(var1[var2 * 5]);
            this.bai.addInt(var1[var2 * 5 + 3]);
            this.bah.aG(0L);
         }
      }
   }

   public void bk(int var1, int var2) {
      this.baf.addInt(var1);
      this.baf.addInt(var2);
   }

   public void flip() {
      this.baf.flip();
      this.bag.flip();
      this.bai.flip();
      this.bah.flip();
   }

   public void avH() {
      if (bad) {
         IntBuffer var1 = this.baf.bBA();
         int var2 = var1.position();

         for (int var3 = 0; var3 < var2 / 10; var3++) {
            int var4 = var3 * 5;
            int var5 = var2 - var4 - 5;

            for (int var6 = 0; var6 < 5; var6++) {
               int var7 = var1.get(var4 + var6);
               var1.put(var4 + var6, var1.get(var5 + var6));
               var1.put(var5 + var6, var7);
            }
         }
      } else {
         this.bag.reverse();
         this.bai.reverse();
         this.bah.reverse();
      }
   }

   public void eQ(int var1) {
      if (!bad) {
         this.eR(var1);
      } else {
         if (this.bak == null) {
            this.bak = new net.badlion.clientcommon.util.bg(36671, 35048);
         }

         if (!this.bal) {
            this.bak.b(this.baf.bBA());
         } else {
            this.bak.aWD();
         }

         if (this.baf.bBA().remaining() != 0) {
            if (this.auJ()) {
               GL43.glMultiDrawArraysIndirect(5, 0L, this.baf.bBA().remaining() >> 2, 16);
            } else {
               GL43.glMultiDrawElementsIndirect(4, var1, 0L, this.baf.bBA().remaining() / 5, 20);
            }
         }
      }
   }

   private void eR(int var1) {
      if (bae) {
         if (this.bag.bBA().remaining() != 0) {
            db.jh.a(4, this.bag.bBA(), var1, this.bah.getByteBuffer(), this.bai.bBA());
         }
      } else {
         for (int var2 = 0; var2 < this.baf.bBA().remaining() >> 1; var2++) {
            int var3 = this.baf.bBA().get(var2 << 1);
            int var4 = this.baf.bBA().get((var2 << 1) + 1);
            GL15.glBindBuffer(34962, var3);
            byte var5 = 10;
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, var5, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 4, 5121, true, var5, 12L);
            GL11.glDrawElements(4, var4, var1, 0L);
         }
      }
   }

   public void delete() {
      if (this.bak != null) {
         this.bak.delete();
         this.bak = null;
      }

      this.baf.clear();
   }
}
