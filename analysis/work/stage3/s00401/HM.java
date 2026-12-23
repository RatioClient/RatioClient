package net.badlion.a;
import mc.*;

public class HM extends Aq<HM> {
   protected final HJ Dw;
   protected At.a VK;
   protected boolean Hx = false;

   public HM(HJ var1) {
      this.Dw = var1;
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.CURSOR_TYPE, Kc.LOSE_FOCUS});
   }

   public void l(At.a var1) {
      this.VK = var1;
   }

   @Override
   public boolean H(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.VV.width, this.height);
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : null;
   }

   @Override
   public void a(IR var1) {
      gM var2 = this.nv();
      Ji var3 = var2.oe();
      if (this.Hx) {
         float var4 = this.Dw.Gc().width;
         net.badlion.a.zw var5 = this.Dw.Gc().Bj();
         if (var5 != null && var5.Bz() != null) {
            gL var6 = var5.Bz();
            Jj var7 = this.Dw.Gc().nv().nV();
            if (var6.nI() > var6.nH() || var7.IP()) {
               var4 -= var7.nm().Kg() + var7.nm().Kh() + 9.0F;
            }
         }

         if (var3.IA()) {
            gI.c(
               this.x,
               this.y,
               var4,
               this.height,
               var3.IC() ? var3.IG() : 0.0F,
               var3.IE() ? var3.II() : 0.0F,
               var3.ID() ? var3.IH() : 0.0F,
               var3.IF() ? var3.IJ() : 0.0F,
               var2.oh()
            );
         } else {
            gI.a(this.x, this.y, var4, this.height, var2.oh());
         }
      }

      this.a(var2.op(), var3);
      super.a(var1);
   }

   @Override
   public void onClick() {
      if (this.VK != null) {
         this.VK.onClick();
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      return this.Hx = this.H(var1, var2);
   }

   @Override
   public void o(int var1, int var2, int var3) {
      super.o(var1, var2, var3);
      this.Hx = false;
   }
}
