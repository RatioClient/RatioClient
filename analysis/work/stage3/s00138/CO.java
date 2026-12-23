package net.badlion.a;
import mc.*;

public class CO extends zu<CR> {
   private final UD abD;
   private final aND Yv = new aND(0.0F, 10.0F);
   private boolean Yl = false;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public CO(UD var1, Jm var2) {
      this.abD = var1;
      this.bT("data-pack-file-tree-file");
      gN var3 = gP.yY;
      switch (var1.Wp()) {
         case MC_FUNCTION:
            var3 = gP.yZ;
            break;
         case JSON:
            var3 = gP.zc;
            break;
         case PNG:
            var3 = gP.za;
            break;
         case MCMETA:
            var3 = gP.zb;
      }

      CP var4 = new CP(this, var2);
      this.d(
         new zu[]{
            (zu)((Ae)new Ae(var3).bT("data-pack-file-tree-file-icon")).d(var4).p(var2.Ji(), var2.Ji()),
            ((Ah)new Ah(var1.getName()).bT("data-pack-file-tree-file-name")).e(var4).a(var2)
         }
      );
      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE, Kc.RENDER});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Yv.update();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         if (var3 == 0 && this.abD.Wp().isAllowEdit()) {
            ((kW)this.Hv).a(this.abD);
            return true;
         }

         if (var3 == 1) {
            ((kW)this.Hv).a(this.abD, var1, var2);
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else {
         this.Yl = this.H(var1, var2);
      }

      this.Yv.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.Yl ? gG.a.HAND : null;
   }

   private aCN e(Jm var1) {
      gM var2 = this.nv();
      aCN var4 = var1.getTextColor();
      if (this.abD.equals(((kW)this.Hv).qL())) {
         var4 = var2.oh();
      } else if (this.abD.Wq()) {
         var4 = new aCN(-16725194);
      }

      aCN var3;
      if (var2.oh() != null) {
         var3 = var4.c(var2.oh(), this.Yv.bHo());
      } else {
         var3 = var4;
      }

      return var3;
   }
}
