package net.badlion.a;
import mc.*;

class aMz extends aMy {
   private final boolean cQJ;

   aMz(String var1, boolean var2) {
      super(var1);
      this.cQJ = var2;
   }

   @Override
   protected boolean a(VN var1, String var2) {
      return this.cQJ == var1.ej(var2);
   }

   @Override
   protected boolean b(VO var1, int var2) {
      return this.cQJ == (var2 >= 0 && var2 < var1.adA() && var1.get(var2) != null);
   }
}
