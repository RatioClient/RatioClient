package net.badlion.a;
import mc.*;


public class aPT extends aPQ implements Ws {
   private boolean TL = true;
   private Class<? extends yM> cWd;

   public aPT() {
   }

   public aPT(Class<? extends yM> var1) {
      this.cWd = var1;
   }

   public void bJx() {
      if (this.cWd != null) {
         Class var1 = this.cWd;
         if (this.cWd.equals(hm.class) && db.getInstance().fC().ayv()) {
            var1 = hS.class;
         }

         db.getInstance().fI().s(var1);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      nz var3 = db.getInstance().fI().r(nz.class);
      if (var3 == null || !var3.rr()) {
         if (var2 != 1) {
            super.a(var1, var2);
         }
      }
   }

   @Override
   public boolean d() {
      return this.TL;
   }

   @Override
   public boolean afZ() {
      return this.d();
   }

   @Override
   public void aG(boolean var1) {
      this.TL = var1;
   }

   @Override
   public Wk afJ() {
      return Wk.BADLION_OVERLAY;
   }

   @Override
   public boolean afU() {
      return false;
   }

   @Override
   public boolean afW() {
      return false;
   }

   @Override
   public String afX() {
      return null;
   }

   public void bJy() {
      if (this.cWd != null) {
         db.getInstance().fI().o(this.cWd);
      }
   }

   @Override
   public void m() {
      super.m();
      db.getInstance().fI().zV();
   }

   public void afV() {
      this.m();
   }
}
