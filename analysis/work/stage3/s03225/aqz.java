package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class aqz extends aqh {
   private static final aqy bOL = new aqy(-5000, -5000, 0, 0);

   public aqz(aqg var1) {
      super(var1);
   }

   public void w(int var1, int var2, int var3, int var4) {
      if (this.aWd().bNW == null) {
         this.x(var1, var2, var3, var4);
      } else {
         aqy var5 = this.aWd().bNW;
         this.aWd().bNW = var5.a(new aqy(var1, var2, var3, var4));
         if (this.aWd().bNW.w < 0 || this.aWd().bNW.h < 0) {
            this.aWd().bNW = bOL;
         }

         this.aWF();
      }
   }

   public void x(int var1, int var2, int var3, int var4) {
      this.aWd().bNW = new aqy(var1, var2, var3, var4);
      this.aWF();
   }

   private void aWF() {
      if (this.aWi().aWB() <= 0 && this.aWd().bNW != null) {
         aqy var1 = this.aWd().bNW;
         GL11.glEnable(3089);
         GL11.glScissor(
            (int)(var1.x * net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOa),
            (int)(
               (db.minecraft.UI() / (net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOb) - var1.y - var1.h)
                  * net.badlion.clientcommon.util.cb.bCT()
                  * this.aWd().bOb
            ),
            (int)(var1.w * net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOa),
            (int)(var1.h * net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOb)
         );
      } else {
         GL11.glDisable(3089);
      }
   }

   public void update() {
      this.aWF();
   }

   public boolean by(int var1, int var2) {
      return this.aWd().bNW == null ? true : this.aWd().bNW.contains(var1, var2);
   }

   public boolean G(int var1, int var2, int var3, int var4) {
      if (!this.aWd().bNZ) {
         return false;
      } else {
         int var5 = 0;
         int var6 = 0;
         int var7 = (int)(db.minecraft.UH() / (net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOa));
         int var8 = (int)(db.minecraft.UI() / (net.badlion.clientcommon.util.cb.bCT() * this.aWd().bOb));
         if (this.aWd().bNW != null) {
            var5 = this.aWd().bNW.x;
            var6 = this.aWd().bNW.y;
            var7 = this.aWd().bNW.w;
            var8 = this.aWd().bNW.h;
         }

         return var1 + var3 < var5 || var2 + var4 < var6 || var1 > var5 + var7 || var2 > var6 + var8;
      }
   }
}
