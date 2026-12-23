package net.badlion.a;
import mc.*;

class aMB extends aMy {
   private final aMj cQL;

   aMB(String var1, aMj var2) {
      super(var1);
      this.cQL = var2;
   }

   @Override
   protected boolean a(VN var1, String var2) {
      if (!var1.m(var2, 99)) {
         return false;
      } else {
         String var3 = db.minecraft.Vp().x(var1.get(var2));
         double var4 = Double.parseDouble(var3);
         return this.cQL.aa((int)var4);
      }
   }

   @Override
   protected boolean b(VO var1, int var2) {
      String var3 = db.minecraft.Vp().x(var1.get(var2));
      double var4 = Double.parseDouble(var3);
      return this.cQL.aa((int)var4);
   }
}
