package net.badlion.a;
import mc.*;

class aMA extends aMy {
   private final aMl cQK;

   aMA(String var1, aMl var2) {
      super(var1);
      this.cQK = var2;
   }

   @Override
   protected boolean a(VN var1, String var2) {
      Object var3 = var1.get(var2);
      return this.cQK.matches(db.minecraft.Vp().x(var3));
   }

   @Override
   protected boolean b(VO var1, int var2) {
      Object var3 = var1.get(var2);
      return this.cQK.matches(db.minecraft.Vp().x(var3));
   }
}
