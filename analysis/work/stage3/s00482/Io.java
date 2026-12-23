package net.badlion.a;
import mc.*;

public class Io extends Ay<Io> {
   private net.badlion.clientcommon.util.co<Boolean> akS = null;
   private boolean selected = false;

   public Io(Vl var1) {
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item")});
   }

   public Io(Vl var1, String var2) {
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item" + var2)});
   }

   public Io(UX var1) {
      this.c(Kc.TICK);
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item")});
   }

   public Io(UX var1, String var2) {
      this.c(Kc.TICK);
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item" + var2)});
   }

   public Io(Vg var1) {
      this.c(Kc.TICK);
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item")});
   }

   public Io(Vg var1, String var2) {
      this.c(Kc.TICK);
      this.d(new zu[]{new zI(var1).bT("sba-profile-viewer-item" + var2)});
   }

   @Override
   public void a(IR var1) {
      this.Gn();
      gM var2 = this.nv();
      aCN var3;
      if (this.Yl) {
         var3 = var2.oh();
      } else {
         var3 = var2.getColor();
      }

      Ji var4 = var2.oe();
      if (var4 != null && var4.IA()) {
         gI.c(
            this.x,
            this.y,
            this.width,
            this.height,
            var4.IC() ? var4.IG() : 0.0F,
            var4.IE() ? var4.II() : 0.0F,
            var4.ID() ? var4.IH() : 0.0F,
            var4.IF() ? var4.IJ() : 0.0F,
            var3
         );
      } else {
         gI.a(this.x, this.y, this.width, this.height, var3);
      }

      this.a(var2.op(), var4);
   }

   public Io r(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.akS = var1;
      return this;
   }

   private void Gn() {
      boolean var1 = this.isSelected();
      if (var1 != this.selected) {
         this.selected = var1;
         if (this.selected) {
            this.bT("tab-active");
         } else {
            this.bU("tab-active");
         }
      }
   }

   private boolean isSelected() {
      return this.akS == null ? false : this.akS.get();
   }
}
