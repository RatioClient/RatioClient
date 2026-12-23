package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class bP extends bN {
   @Override
   public void a(adf var1) {
      GL11.glEnableClientState(32884);
      bqs.l(bqs.q);
      GL11.glEnableClientState(32888);
      bqs.l(bqs.r);
      GL11.glEnableClientState(32888);
      bqs.l(bqs.q);
      GL11.glEnableClientState(32886);
      if (this.b) {
         if (ave.A().t.ofRenderRegions) {
            this.renderChunkLayer(this.a, this, var1);
         } else {
            for (bht var3 : this.a) {
               bmt var4 = var3.b(var1.ordinal());
               bfl.E();
               this.a(var3);
               var3.f();
               var4.a();
               W.cX();
               var4.a(7);
               bfl.F();
            }
         }

         bqs.g(bqs.R, 0);
         bfl.G();
         this.a.clear();
      }

      for (bmv var9 : bms.a.h()) {
         bmv.b var5 = var9.b();
         int var6 = var9.d();
         switch (var5) {
            case a:
               GL11.glDisableClientState(32884);
               break;
            case d:
               bqs.l(bqs.q + var6);
               GL11.glDisableClientState(32888);
               bqs.l(bqs.q);
               break;
            case c:
               GL11.glDisableClientState(32886);
               bfl.G();
         }
      }
   }

   @Override
   public void ee() {
      if (this.b) {
         GL11.glEnableClientState(32884);
         GL11.glEnableClientState(32886);

         for (bS var2 : this.gD) {
            bmt var3 = var2.b(adf.d.ordinal());
            bfl.E();
            this.a(var2);
            var2.f();
            var3.a();
            this.ef();
            var3.a(7);
            bfl.F();
         }

         bqs.g(bqs.R, 0);
         bfl.G();
         this.gD.clear();
         GL11.glDisableClientState(32886);
         GL11.glDisableClientState(32884);
      }
   }

   private void ef() {
      GL11.glVertexPointer(3, 5126, 16, 0L);
      GL11.glColorPointer(4, 5121, 16, 12L);
   }
}
