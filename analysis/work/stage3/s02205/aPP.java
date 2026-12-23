package net.badlion.a;
import mc.*;

public class aPP implements Wo {
   private final awh cVZ;

   aPP(awh var1) {
      this.cVZ = var1;
   }

   @Override
   public Xl afA() {
      eu var1 = this.cVZ.i;
      return var1 == null ? null : new aQu(var1);
   }

   @Override
   public Xl afB() {
      eu var1 = this.cVZ.h;
      return var1 == null ? null : new aQu(var1);
   }

   @Override
   public void k(Xl var1) {
      if (var1 == null) {
         this.cVZ.b(null);
      } else {
         this.cVZ.b(((aQu)var1).bJH());
      }
   }

   @Override
   public String a(VH var1) {
      return this.cVZ.a(((aPp)var1).bJo());
   }

   @Override
   public boolean isOpen() {
      if (db.minecraft.US() != null) {
         return false;
      } else {
         Xv.a var1 = db.jG.dL(ave.A().t.al.i());
         return db.jG.k(var1) && (!ave.A().E() || ave.A().h.a.d().size() > 1);
      }
   }
}
