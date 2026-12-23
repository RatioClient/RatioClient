package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public final class MB {
   private final net.badlion.clientcommon.util.S axw;
   private int axx = -1;
   private int axy = -1;

   public MB() {
      int var1;
      while ((var1 = GL11.glGetError()) != 0) {
         System.out.println("old error: " + var1);
      }

      db.iW.dh(33986);
      this.axw = new net.badlion.clientcommon.util.S(new net.badlion.clientcommon.util.cr(128, 64, 64));
      db.iW.dh(33984);
   }

   public void Os() {
      if (this.axx == -1) {
         this.axx = db.minecraft.UM().b(db.jd.n("minecraft", "textures/entity/steve.png"), true);
         this.axw.ih(this.axx);
      }

      if (this.axy == -1) {
         this.axy = db.minecraft.UM().b(db.jd.n("minecraft", "textures/entity/alex.png"), true);
         this.axw.ih(this.axy);
      }
   }

   public void reset() {
      this.axw.clear();
      if (this.axx != -1) {
         this.axw.ih(this.axx);
      }

      if (this.axy != -1) {
         this.axw.ih(this.axy);
      }
   }

   public boolean isFull() {
      return this.axw.isFull();
   }

   public net.badlion.clientcommon.util.cr Ot() {
      return this.axw.Ot();
   }
}
