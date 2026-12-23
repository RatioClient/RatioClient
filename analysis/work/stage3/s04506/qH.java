package net.badlion.a;
import mc.*;

public abstract class qH extends yM {
   private final long GK = System.currentTimeMillis();
   private boolean LE;

   protected qH() {
      this(true);
   }

   protected qH(boolean var1) {
      this.LE = var1;
   }

   @Override
   public void qr() {
      db.iW.dM(false);
      gI.a(0.0F, 0.0F, (float)db.minecraft.UH(), (float)db.minecraft.UI(), this.TW.HK());
      db.iW.dM(true);
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      if (var3 == 0 && this.LE && this.GK + 100L < System.currentTimeMillis() && !this.H(var1, var2) && !db.getInstance().fI().Ah()) {
         this.close();
         return true;
      } else {
         return super.p(var1, var2, var3);
      }
   }

   public qH ar(boolean var1) {
      this.LE = var1;
      return this;
   }
}
